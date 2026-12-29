package concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Pools {

    public static int sumWithPool(List<Integer> nums, int parts) throws Exception {
        try (ExecutorService pool = Executors.newFixedThreadPool(parts)) {
            List<Future<Integer>> futures = new ArrayList<>();

            for (int i = 0; i < parts; i++) {
                int from = (int) ((long) nums.size() * i / parts);
                int to = (int) ((long) nums.size() * (i + 1) / parts);
                List<Integer> part = nums.subList(from, to);
                Callable<Integer> task = () -> part.stream().mapToInt(Integer::intValue).sum();
                futures.add(pool.submit(task));
            }

            int total = 0;
            for (Future<Integer> future : futures) {
                total += future.get();
            }

            return total;
        }
    }

    public static List<String> runAll(List<Callable<String>> tasks) throws Exception {
        try (ExecutorService pool = Executors.newVirtualThreadPerTaskExecutor()) {
            List<String> results = new ArrayList<>();

            for (Future<String> future : pool.invokeAll(tasks)) {
                results.add(future.get());
            }
            
            return results;
        }
    }

    public static Optional<String> withTimeout(Callable<String> task, long millis) throws Exception {
        try (ExecutorService pool = Executors.newVirtualThreadPerTaskExecutor()) {
            Future<String> future = pool.submit(task);
            try {
                return Optional.ofNullable(future.get(millis, TimeUnit.MILLISECONDS));
            } catch (TimeoutException e) {
                future.cancel(true);
                return Optional.empty();
            }
        }
    }
}
