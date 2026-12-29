package concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class Threads {

    public static String runInThread(String name) throws InterruptedException {
        AtomicReference<String> result = new AtomicReference<>();
        Thread thread = Thread.ofPlatform()
                .name(name)
                .start(() -> result.set(Thread.currentThread().getName()));
        thread.join();

        return result.get();
    }

    public static int virtualThreads(int n) throws InterruptedException {
        AtomicInteger finished = new AtomicInteger();
        List<Thread> threads = new ArrayList<>();
        
        for (int i = 0; i < n; i++) {
            threads.add(Thread.startVirtualThread(finished::incrementAndGet));
        }

        for (Thread thread : threads) {
            thread.join();
        }
        
        return finished.get();
    }
}
