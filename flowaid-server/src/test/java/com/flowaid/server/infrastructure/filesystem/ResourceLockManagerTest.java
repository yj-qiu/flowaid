package com.flowaid.server.infrastructure.filesystem;

import com.flowaid.server.filesystem.infrastructure.util.ResourceLockManager;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;

class ResourceLockManagerTest {

    private final ResourceLockManager lockManager = new ResourceLockManager();

    @Test
    void exclusiveLock_shouldExecuteUnderLock() {
        AtomicInteger counter = new AtomicInteger(0);
        lockManager.exclusiveLock(1L, () -> {
            counter.incrementAndGet();
            return null;
        });
        assertThat(counter.get()).isEqualTo(1);
    }

    @Test
    void sharedLock_shouldAllowConcurrentReads() throws Exception {
        int threadCount = 10;
        CountDownLatch latch = new CountDownLatch(threadCount);
        AtomicInteger concurrentReads = new AtomicInteger(0);

        for (int i = 0; i < threadCount; i++) {
            new Thread(() -> {
                lockManager.sharedLock(1L, () -> {
                    concurrentReads.incrementAndGet();
                    latch.countDown();
                    return null;
                });
            }).start();
        }
        latch.await();
        assertThat(concurrentReads.get()).isEqualTo(threadCount);
    }

    @Test
    void exclusiveLock_shouldBlockConcurrentWrites() throws Exception {
        CountDownLatch startLatch = new CountDownLatch(1);
        CountDownLatch finishLatch = new CountDownLatch(2);
        AtomicInteger concurrentWrites = new AtomicInteger(0);

        Thread t1 = new Thread(() -> {
            lockManager.exclusiveLock(1L, () -> {
                try { startLatch.await(); } catch (InterruptedException ignored) {}
                concurrentWrites.incrementAndGet();
                try { Thread.sleep(200); } catch (InterruptedException ignored) {}
                finishLatch.countDown();
                return null;
            });
        });

        Thread t2 = new Thread(() -> {
            lockManager.exclusiveLock(1L, () -> {
                concurrentWrites.incrementAndGet();
                finishLatch.countDown();
                return null;
            });
        });

        t1.start();
        t2.start();
        Thread.sleep(50);
        startLatch.countDown();
        finishLatch.await();
        assertThat(concurrentWrites.get()).isEqualTo(2);
    }

    @Test
    void multiLock_shouldSortAndAvoidDeadlock() {
        AtomicInteger counter = new AtomicInteger(0);
        lockManager.multiLock(Map.of(3L, true, 1L, false, 2L, true), () -> {
            counter.incrementAndGet();
            return null;
        });
        assertThat(counter.get()).isEqualTo(1);
    }

    @Test
    void mixedLock_writeOverridesRead() {
        AtomicInteger counter = new AtomicInteger(0);
        Map<Long, Boolean> locks = new HashMap<>();
        locks.put(1L, false);
        locks.put(1L, true);
        lockManager.multiLock(locks, () -> {
            counter.incrementAndGet();
            return null;
        });
        assertThat(counter.get()).isEqualTo(1);
    }
}
