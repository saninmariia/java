
import java.util.concurrent.ForkJoinPool;

public class lab8 {

    private static final int ARRAY_SIZE = 1_000_000;

    public static void main(String[] args) {

        int[] array =
                ArrayGenerator.generateArray(ARRAY_SIZE);

        try (ForkJoinPool pool = new ForkJoinPool()) {

            // Sequential calculation
            long start = System.nanoTime();

            long sequentialSum =
                    ArrayGenerator.calculateSequentialSum(array);

            long sequentialTime = System.nanoTime() - start;

            // Parallel calculation
            start = System.nanoTime();

            long parallelSum = pool.invoke(
                    new SumTask(array, 0, array.length));

            long parallelTime = System.nanoTime() - start;

            // Display results
            System.out.println("\n=== FORK JOIN ===");

            System.out.println("Array size: "
                    + array.length);

            System.out.println("Pool parallelism: "
                    + pool.getParallelism());

            System.out.println("\n=== SEQUENTIAL ===");

            System.out.println("Sequential sum: "
                    + sequentialSum);

            System.out.printf("Sequential time: %.3f ms%n",
                    sequentialTime / 1_000_000.0);

            System.out.println("\n=== PARALLEL ===");

            System.out.println("Parallel sum: "
                    + parallelSum);

            System.out.printf("Parallel time: %.3f ms%n",
                    parallelTime / 1_000_000.0);

            System.out.println("\n=== COMPARISON ===");

            System.out.println("Results are equal: "
                    + (sequentialSum == parallelSum));

            System.out.printf("Speedup: %.3fx%n",
                    (double) sequentialTime / parallelTime);
        }
    }
}
