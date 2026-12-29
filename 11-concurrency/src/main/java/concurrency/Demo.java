package concurrency;

import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ForkJoinPool;
import java.util.stream.IntStream;

public class Demo {

    public static void main(String[] args) throws Exception {
        System.out.println("--- Threads ---");
        System.out.println("runInThread: " + Threads.runInThread("isci-1"));
        System.out.println("virtualThreads(10000): " + Threads.virtualThreads(10_000));

        System.out.println("--- Counters (beklenen 800000) ---");
        System.out.println("unsafeCount: " + Counters.unsafeCount(8, 100_000));
        System.out.println("syncCount: " + Counters.syncCount(8, 100_000));
        System.out.println("atomicCount: " + Counters.atomicCount(8, 100_000));
        System.out.println("lockCount: " + Counters.lockCount(8, 100_000));

        System.out.println("--- Pools ---");
        List<Integer> numbers = IntStream.rangeClosed(1, 1000).boxed().toList();
        System.out.println("sumWithPool: " + Pools.sumWithPool(numbers, 4));
        List<Callable<String>> tasks = List.of(() -> "a", () -> "b", () -> "c");
        System.out.println("runAll: " + Pools.runAll(tasks));
        System.out.println("withTimeout(hızlı): " + Pools.withTimeout(() -> "bitti", 500));
        System.out.println("withTimeout(yavaş): " + Pools.withTimeout(() -> {
            Thread.sleep(5_000);
            return "bitti";
        }, 100));

        System.out.println("--- Shared ---");
        List<String> texts = List.of("java go java", "go rust", "java");
        System.out.println("parallelWordCount: " + new TreeMap<>(Shared.parallelWordCount(texts)));
        System.out.println("producerConsumer: " + Shared.producerConsumer(10));
        System.out.println("combine: " + Shared.combine(() -> "Merhaba", () -> "Java"));

        System.out.println("--- Cores ---");
        System.out.println("parallelSum: " + Cores.parallelSum(1_000_000));
        int[] array = IntStream.rangeClosed(1, 100_000).toArray();
        System.out.println("SumTask: " + ForkJoinPool.commonPool().invoke(new SumTask(array)));
        System.out.println("compareCores(1000): " + Cores.compareCores(1_000));
        System.out.println("compareCores(3000000): " + Cores.compareCores(3_000_000));
    }
}
