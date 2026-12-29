package concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

public class Shared {

    public static Map<String, Integer> parallelWordCount(List<String> texts) throws InterruptedException {
        Map<String, Integer> counts = new ConcurrentHashMap<>();
        List<Thread> threads = new ArrayList<>();

        for (String text : texts) {
            threads.add(Thread.startVirtualThread(() -> {
                for (String word : text.split("\\s+")) {
                    counts.merge(word, 1, Integer::sum);
                }
            }));
        }

        for (Thread thread : threads) {
            thread.join();
        }
        
        return counts;
    }

    public static List<Integer> producerConsumer(int n) throws InterruptedException {
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);
        List<Integer> consumed = new ArrayList<>();

        Thread producer = Thread.startVirtualThread(() -> {
            try {
                for (int i = 1; i <= n; i++) {
                    queue.put(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        Thread consumer = Thread.startVirtualThread(() -> {
            try {
                for (int i = 0; i < n; i++) {
                    consumed.add(queue.take());
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.join();
        consumer.join();
        return consumed;
    }

    public static String combine(Supplier<String> a, Supplier<String> b) {
        return CompletableFuture.supplyAsync(a)
                .thenCombine(CompletableFuture.supplyAsync(b), (first, second) -> first + " " + second)
                .join();
    }
}
