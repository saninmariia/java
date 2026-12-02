import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class lab1 {
    public static String[] loadWords() throws IOException {
    return Files.readAllLines(Path.of("lab1words.txt"))
                .toArray(new String[0]);
}
    public static String[] findShorterWords(String[] words) {
        int totalLength = 0;
        double averageLength;
        for (int i = 0; i < words.length; i++) {
            totalLength += words[i].length();
        }
        averageLength = (double) totalLength / words.length;
        int count = 0;
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() < averageLength) {
                count++;
            }
        }
        String[] result = new String[count];
        int index = 0;
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() < averageLength) {
                result[index] = words[i];
                index++;
            }
        }
        return result;
    }
    public static String[] findLongerWords(String[] words) {
        int totalLength = 0;
        double averageLength;
        for (int i = 0; i < words.length; i++) {
            totalLength += words[i].length();
        }
        averageLength = (double) totalLength / words.length;
        int count = 0;
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > averageLength) {
                count++;
            }
        }
        String[] result = new String[count];
        int index = 0;
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > averageLength) {
                result[index] = words[i];
                index++;
            }
        }
        return result;
    }
    public static void main(String[] args) throws IOException{
            String[] words = loadWords();
            String[] shorter = findShorterWords(words);
            String[] longer = findLongerWords(words);

            System.out.println("Shorter words: " + Arrays.toString(shorter));
            System.out.println("Longer words: " + Arrays.toString(longer));

    }
}