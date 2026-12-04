
import java.util.Scanner;

public class lab9 {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            boolean running = true;

            while (running) {

                displayMenu();

                if (!scanner.hasNextLine()) {
                    break;
                }

                String choice =
                        scanner.nextLine().trim();

                try {

                    switch (choice) {

                        case "1":

                            BankTest.run();
                            break;

                        case "2":

                            ProducerConsumer.run();
                            break;

                        case "3":

                            BankTest.run();

                            ProducerConsumer.run();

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

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                    System.out.println(
                            "Operation interrupted.");

                    running = false;
                }
            }
        }
    }

    private static void displayMenu() {

        System.out.println(
                "\n=== CONCURRENCY ===");

        System.out.println(
                "1. Bank transfer test");

        System.out.println(
                "2. Producer-consumer test");

        System.out.println(
                "3. Run all tasks");

        System.out.println(
                "0. Exit");

        System.out.print(
                "Select an option: ");
    }
}
