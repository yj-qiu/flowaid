package com.flowaid.server.filesystem.infrastructure.util;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.function.Supplier;

/**
 * 资源锁管理器
 *
 * <p>负责为文件系统操作提供线程安全的锁机制，基于资源的 ID 进行加锁。
 *
 * <p><strong>核心特性：</strong>
 * <ul>
 *   <li>分段锁：使用 StripedLock 避免全局竞争，提高并发性能</li>
 *   <li>死锁避免：按 ID 排序后加锁，逆序释放锁</li>
 *   <li>读写分离：支持读锁（共享锁）和写锁（排他锁）</li>
 *   <li>混合锁：支持多个资源的混合读写锁请求</li>
 * </ul>
 *
 * <p><strong>使用示例：</strong>
 * <pre>
 * // 单资源读锁
 * resourceLockManager.sharedLock(resourceId, () -> {
 *     // 读取文件操作
 *     return file;
 * });
 *
 * // 单资源写锁
 * resourceLockManager.exclusiveLock(resourceId, () -> {
 *     // 写入文件操作
 * });
 *
 * // 多资源混合锁
 * Map&lt;Long, Boolean&gt; locks = new HashMap&lt;&gt;();
 * locks.put(fileId, true);        // 文件需要写锁
 * locks.put(parentId, true);       // 父目录需要写锁
 * resourceLockManager.multiLock(locks, () -> {
 *     // 删除文件操作
 * });
 * </pre>
 *
 * @see SimpleStripedLock
 */
@Component
public class ResourceLockManager {

    // 初始化 1024 个分段锁
    private final SimpleStripedLock striped = new SimpleStripedLock(1024);

    /**
     * 对单个资源加共享锁
     *
     * <p>读锁特点：
     * <ul>
     *   <li>多个线程可以同时持有同一个资源的读锁</li>
     *   <li>当有线程持有读锁时，不允许获取写锁</li>
     *   <li>适用于读取文件内容的场景</li>
     * </ul>
     *
     * @param id     资源的 ID（非空）
     * @param action 需要在锁内执行的操作
     * @param <T>    返回值的类型
     * @return action 的执行结果
     */
    public <T> T sharedLock(Long id, Supplier<T> action) {
        return executeLock(id, false, action);
    }

    /**
     * 对单个资源加共享锁，无返回值版本
     *
     * @param id     资源的 ID（非空）
     * @param action 需要在锁内执行的操作
     */
    public void sharedLock(Long id, Runnable action) {
        sharedLock(id, () -> {
            action.run();
            return null;
        });
    }

    /**
     * 对单个资源加排他锁
     *
     * <p>写锁特点：
     * <ul>
     *   <li>同时只有一个线程能持有写锁</li>
     *   <li>持有写锁时，不允许其他线程获取读锁或写锁</li>
     *   <li>适用于修改文件内容的场景</li>
     * </ul>
     *
     * @param id     资源的 ID（非空）
     * @param action 需要在锁内执行的操作
     * @param <T>    返回值的类型
     * @return action 的执行结果
     */
    public <T> T exclusiveLock(Long id, Supplier<T> action) {
        return executeLock(id, true, action);
    }

    /**
     * 对单个资源加排他锁，无返回值版本
     *
     * @param id     资源的 ID（非空）
     * @param action 需要在锁内执行的操作
     */
    public void exclusiveLock(Long id, Runnable action) {
        exclusiveLock(id, () -> {
            action.run();
            return null;
        });
    }

    /**
     * 对多个资源加混合锁
     *
     * <p><strong>锁请求格式：</strong>
     * <ul>
     *   <li>Map 的 Key：资源的 ID</li>
     *   <li>Map 的 Value：true = 写锁，false = 读锁</li>
     * </ul>
     *
     * <p><strong>内部处理流程：</strong>
     * <ol>
     *   <li><strong>去重合并</strong>：同 ID 的请求，写锁覆盖读锁（true || false = true）</li>
     *   <li><strong>排序</strong>：按 ID 升序排序，避免死锁</li>
     *   <li><strong>顺序加锁</strong>：按排序后的顺序获取锁</li>
     *   <li><strong>执行操作</strong>：在所有锁内执行 action</li>
     *   <li><strong>逆序释放</strong>：按相反顺序释放锁</li>
     * </ol>
     *
     * <p><strong>典型使用场景：</strong>
     * <ul>
     *   <li>删除文件：需要文件写锁 + 父目录写锁</li>
     *   <li>移动文件：需要原文件写锁 + 新文件写锁 + 两个父目录写锁</li>
     *   <li>创建文件：需要父目录写锁</li>
     * </ul>
     *
     * @param locks  锁请求映射表，Key=资源ID，Value=true(写锁)/false(读锁)
     * @param action 需要在锁内执行的操作
     * @param <T>    返回值的类型
     * @return action 的执行结果
     */
    public <T> T multiLock(Map<Long, Boolean> locks, Supplier<T> action) {
        if (locks == null || locks.isEmpty()) {
            return action.get();
        }

        // Step 1: 合并去重，同 ID 的请求，写锁覆盖读锁
        Map<Long, Boolean> merged = mergeLockRequests(locks);

        // Step 2: 按 ID 升序排序，避免死锁
        List<Long> sortedIds = merged.keySet().stream()
                .sorted()
                .toList();

        // Step 3: 按排序后的顺序收集 Lock 对象
        List<Lock> locksToAcquire = new ArrayList<>();
        for (Long id : sortedIds) {
            ReadWriteLock rwLock = striped.get(id);
            boolean isWrite = merged.get(id);
            locksToAcquire.add(isWrite ? rwLock.writeLock() : rwLock.readLock());
        }

        // Step 4: 顺序加锁
        try {
            for (Lock lock : locksToAcquire) {
                lock.lock();
            }
            // Step 5: 执行核心业务逻辑
            return action.get();
        } finally {
            // Step 6: 逆序释放锁（避免死锁）
            for (int i = locksToAcquire.size() - 1; i >= 0; i--) {
                locksToAcquire.get(i).unlock();
            }
        }
    }

    /**
     * 对多个资源加混合锁，无返回值版本
     *
     * @param locks  锁请求映射表，Key=资源ID，Value=true(写锁)/false(读锁)
     * @param action 需要在锁内执行的操作
     */
    public void multiLock(Map<Long, Boolean> locks, Runnable action) {
        multiLock(locks, () -> {
            action.run();
            return null;
        });
    }

    /**
     * 执行单个资源的加锁操作
     *
     * @param id     资源 ID
     * @param isWrite true = 写锁，false = 读锁
     * @param action 业务逻辑
     * @param <T>    返回值类型
     * @return 业务逻辑的执行结果
     */
    private <T> T executeLock(Long id, boolean isWrite, Supplier<T> action) {
        ReadWriteLock rwLock = striped.get(id);
        Lock lock = isWrite ? rwLock.writeLock() : rwLock.readLock();

        lock.lock();
        try {
            return action.get();
        } finally {
            lock.unlock();
        }
    }

    /**
     * 合并锁请求，实现写锁覆盖读锁的逻辑
     *
     * <p>合并规则：
     * <ul>
     *   <li>同一个 ID 如果既有读锁请求又有写锁请求，最终取写锁</li>
     *   <li>使用 {@code (oldVal || newVal)} 实现：true OR 任意值 = true</li>
     * </ul>
     *
     * @param locks 原始锁请求映射
     * @return 合并后的锁请求映射
     */
    private Map<Long, Boolean> mergeLockRequests(Map<Long, Boolean> locks) {
        Map<Long, Boolean> merged = new HashMap<>();
        for (Map.Entry<Long, Boolean> entry : locks.entrySet()) {
            merged.merge(entry.getKey(), entry.getValue(), (oldVal, newVal) -> oldVal || newVal);
        }
        return merged;
    }
}
