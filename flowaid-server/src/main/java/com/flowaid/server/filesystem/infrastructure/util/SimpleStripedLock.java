package com.flowaid.server.filesystem.infrastructure.util;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * Guava Striped Lock 的一种简单实现
 */
public class SimpleStripedLock {
    // 锁的条纹数量（槽位），通常设为 64 或 1024，取决于并发量
    private final ReadWriteLock[] locks;
    private final int mask;

    public SimpleStripedLock(int stripes) {
        // 保证 stripes 是 2 的幂（为了位运算优化，类似 HashMap）
        int n = 1;
        while (n < stripes) n <<= 1;
        this.locks = new ReentrantReadWriteLock[n];
        for (int i = 0; i < n; i++) {
            locks[i] = new ReentrantReadWriteLock();
        }
        this.mask = n - 1;
    }

    /**
     * 根据 ID 获取对应的锁
     */
    public ReadWriteLock get(Object key) {
        int hash = key.hashCode();
        // 扰动算法，减少哈希碰撞
        hash ^= (hash >>> 16);
        return locks[hash & mask];
    }
}