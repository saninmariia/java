
import java.io.IOException;
import java.util.Scanner;

public class lab5 {

    private static final String INPUT_FILE = "input.txt";
    private static final String ENCRYPTED_FILE = "encrypted.dat";
    private static final String DECRYPTED_FILE = "decrypted.txt";

    private static final String DEFAULT_URL =
            "https://example.com";

    private static final char DEFAULT_KEY = 'K';

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            boolean running = true;

            while (running) {

                displayMenu();

                if (!scanner.hasNextLine()) {
                    break;
                }

                String choice = scanner.nextLine().trim();

                try {

                    switch (choice) {

                        case "1":
                            LongestLine.run(INPUT_FILE);
                            break;

                        case "2":
                            CaesarCipher.run(
                                    INPUT_FILE,
                                    ENCRYPTED_FILE,
                                    DECRYPTED_FILE,
                                    DEFAULT_KEY);
                            break;

                        case "3":
                            HtmlTagCounter.run(DEFAULT_URL);
                            break;

                        case "4":
                            LongestLine.run(INPUT_FILE);

                            CaesarCipher.run(
                                    INPUT_FILE,
                                    ENCRYPTED_FILE,
                                    DECRYPTED_FILE,
                                    DEFAULT_KEY);

                            HtmlTagCounter.run(DEFAULT_URL);
                            break;

                        case "0":
                            running = false;
                            System.out.println(
                                    "Program finished.");
                            break;

                        default:
                            System.out.println(
                                    "Invalid menu option.");
                    }

                } catch (IOException e) {

                    System.out.println(
                            "I/O error: " + e.getMessage());

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                    System.out.println(
                            "Operation interrupted.");

                    running = false;
                }
            }
        }
    }

    // Display console menu
    private static void displayMenu() {

        System.out.println("\n=== I/O STREAMS ===");

        System.out.println(
                "1. Find line with maximum words");

        System.out.println(
                "2. Caesar encryption and decryption");

        System.out.println(
                "3. Count HTML tags");

        System.out.println(
                "4. Run all tasks");

        System.out.println("0. Exit");

        System.out.print("Select an option: ");
    }
}
