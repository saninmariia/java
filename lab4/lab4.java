
import java.io.IOException;
import java.util.Scanner;

public class lab4 {

    private static final String FILE_NAME = "zoo.dat";

    public static void main(String[] args) {

        Zoo zoo = createZoo();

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
                            zoo.displayZoo();
                            break;

                        case "2":
                            System.out.println(
                                    "Total animals: "
                                    + zoo.getCountOfAnimals());
                            break;

                        case "3":
                            zoo.saveToFile(FILE_NAME);
                            System.out.println(
                                    "Zoo saved successfully.");
                            break;

                        case "4":
                            zoo = Zoo.loadFromFile(FILE_NAME);
                            System.out.println(
                                    "Zoo loaded successfully.");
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

                } catch (IOException | ClassNotFoundException e) {

                    System.out.println(
                            "File error: " + e.getMessage());
                }
            }
        }
    }

    // Create initial zoo dataset
    private static Zoo createZoo() {

        Zoo zoo = new Zoo();

        LionCage lions = new LionCage(3);
        lions.addAnimal(new Lion("Simba"));
        lions.addAnimal(new Lion("Nala"));

        BirdCage birds = new BirdCage(4);
        birds.addAnimal(new Eagle("Storm"));
        birds.addAnimal(new Eagle("Sky"));

        UngulateCage ungulates = new UngulateCage(5);
        ungulates.addAnimal(new Zebra("Marty"));
        ungulates.addAnimal(new Zebra("Zara"));
        ungulates.addAnimal(new Giraffe("Melman"));

        zoo.addCage(lions);
        zoo.addCage(birds);
        zoo.addCage(ungulates);

        return zoo;
    }

    // Display console menu
    private static void displayMenu() {

        System.out.println("\n=== ZOO MANAGEMENT ===");
        System.out.println("1. Display zoo");
        System.out.println("2. Count animals");
        System.out.println("3. Save zoo to file");
        System.out.println("4. Load zoo from file");
        System.out.println("0. Exit");

        System.out.print("Select an option: ");
    }
}
