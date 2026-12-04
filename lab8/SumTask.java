
import java.util.concurrent.RecursiveTask;

public class SumTask extends RecursiveTask<Long> {

    private static final long serialVersionUID = 1L;

    private static final int THRESHOLD = 20;

    private final int[] array;
    private final int start;
    private final int end;

    public SumTask(int[] array, int start, int end) {
        this.array = array;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Long compute() {

        int length = end - start;

        // Base case
        if (length < THRESHOLD) {

            long sum = 0;

            for (int i = start; i < end; i++) {
                sum += array[i];
            }

            return sum;
        }

        // Divide the task into two parts
        int middle = start + length / 2;

        SumTask leftTask =
                new SumTask(array, start, middle);

        SumTask rightTask =
                new SumTask(array, middle, end);

        // Execute the left task asynchronously
        leftTask.fork();

        // Calculate the right task directly
        long rightResult = rightTask.compute();

        // Wait for the left task
        long leftResult = leftTask.join();

        // Combine both results
        return leftResult + rightResult;
    }
}
