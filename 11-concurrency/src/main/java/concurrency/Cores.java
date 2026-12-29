package concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.LongStream;

public class Cores {

    private static final int CHUNK = 1_000;

    public static long parallelSum(long n) {
        return LongStream.rangeClosed(1, n).parallel().sum();
    }

    public static String compareCores(int n) throws InterruptedException {
        int cores = Runtime.getRuntime().availableProcessors();

        long start = System.nanoTime();
        int single = countPrimes(n, 1);
        long singleMillis = (System.nanoTime() - start) / 1_000_000;

        start = System.nanoTime();
        int multi = countPrimes(n, cores);
        long multiMillis = (System.nanoTime() - start) / 1_000_000;

        return "1 thread: %d asal, %d ms | %d thread: %d asal, %d ms"
                .formatted(single, singleMillis, cores, multi, multiMillis);
    }

    private static int countPrimes(int n, int threads) throws InterruptedException {
        AtomicInteger next = new AtomicInteger(2);
        AtomicInteger total = new AtomicInteger();
        List<Thread> started = new ArrayList<>();

        for (int i = 0; i < threads; i++) {
            started.add(Thread.ofPlatform().start(() -> {
                int count = 0;
                int from;
                while ((from = next.getAndAdd(CHUNK)) <= n) {
                    int to = Math.min(from + CHUNK - 1, n);
                    for (int number = from; number <= to; number++) {
                        if (isPrime(number)) {
                            count++;
                        }
                    }
                }
                total.addAndGet(count);
            }));
        }

        for (Thread thread : started) {
            thread.join();
        }

        return total.get();
    }

    private static boolean isPrime(int number) {
        for (int i = 2; (long) i * i <= number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        
        return true;
    }
}
