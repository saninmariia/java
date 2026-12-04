
import java.util.Random;

public class ArrayGenerator {

    // Generate an array of random integers
    public static int[] generateArray(int size) {

        Random random = new Random();

        int[] array = new int[size];

        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(101);
        }

        return array;
    }

    // Calculate the sum sequentially
    public static long calculateSequentialSum(int[] array) {

        long sum = 0;

        for (int number : array) {
            sum += number;
        }

        return sum;
    }
}
