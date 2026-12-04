
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

public class LongestLine {

    // Count words in a line
    public static int countWords(String line) {

        if (line.isBlank()) {
            return 0;
        }

        return line.strip().split("\\s+").length;
    }

    // Find the line with the maximum number of words
    public static String findLongestLine(String filename)
            throws IOException {

        String longestLine = null;
        int maxWords = -1;

        try (BufferedReader reader = Files.newBufferedReader(
                Path.of(filename),
                StandardCharsets.UTF_8)) {

            String line;

            while ((line = reader.readLine()) != null) {

                int wordCount = countWords(line);

                if (wordCount > maxWords) {
                    maxWords = wordCount;
                    longestLine = line;
                }
            }
        }

        return longestLine;
    }

    // Display the result
    public static void run(String filename)
            throws IOException {

        String result = findLongestLine(filename);

        System.out.println("\n=== TASK 5.1 ===");

        if (result == null) {
            System.out.println("The file is empty.");
            return;
        }

        System.out.println("Line with maximum words:");
        System.out.println(result);

        System.out.println("Number of words: "
                + countWords(result));
    }
}
