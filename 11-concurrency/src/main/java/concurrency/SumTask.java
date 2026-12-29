package concurrency;

import java.util.concurrent.RecursiveTask;

public class SumTask extends RecursiveTask<Long> {

    private static final int THRESHOLD = 1_000;

    private final int[] numbers;
    private final int from;
    private final int to;

    public SumTask(int[] numbers) {
        this(numbers, 0, numbers.length);
    }

    private SumTask(int[] numbers, int from, int to) {
        this.numbers = numbers;
        this.from = from;
        this.to = to;
    }

    @Override
    protected Long compute() {
        if (to - from <= THRESHOLD) {
            long sum = 0;

            for (int i = from; i < to; i++) {
                sum += numbers[i];
            }

            return sum;
        }

        int middle = (from + to) >>> 1;
        
        SumTask left = new SumTask(numbers, from, middle);
        SumTask right = new SumTask(numbers, middle, to);

        left.fork();

        return right.compute() + left.join();
    }
}
