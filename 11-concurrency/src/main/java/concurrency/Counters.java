package concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Counters {

    public static int unsafeCount(int threads, int perThread) throws InterruptedException {
        int[] count = { 0 };
        runAll(threads, perThread, () -> count[0]++);

        return count[0];
    }

    public static int syncCount(int threads, int perThread) throws InterruptedException {
        int[] count = { 0 };
        Object monitor = new Object();

        runAll(threads, perThread, () -> {
            synchronized (monitor) {
                count[0]++;
            }
        });

        return count[0];
    }

    public static int atomicCount(int threads, int perThread) throws InterruptedException {
        AtomicInteger count = new AtomicInteger();
        runAll(threads, perThread, count::incrementAndGet);
        return count.get();
    }

    public static int lockCount(int threads, int perThread) throws InterruptedException {
        int[] count = { 0 };
        Lock lock = new ReentrantLock();

        runAll(threads, perThread, () -> {
            lock.lock();
            try {
                count[0]++;
            } finally {
                lock.unlock();
            }
        });

        return count[0];
    }

    private static void runAll(int threads, int perThread, Runnable action) throws InterruptedException {
        List<Thread> started = new ArrayList<>();

        for (int i = 0; i < threads; i++) {
            started.add(Thread.ofPlatform().start(() -> {
                for (int j = 0; j < perThread; j++) {
                    action.run();
                }
            }));
        }
        
        for (Thread thread : started) {
            thread.join();
        }
    }
}
