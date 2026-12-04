
package lab10;

import java.io.IOException;
import java.util.Scanner;

import java.util.logging.Level;
import java.util.logging.Logger;

public class ZooApplication {

    private static final String FILE_NAME =
            "zoo10.dat";

    private final Logger logger;

    private Zoo zoo;

    public ZooApplication(Logger logger) {

        this.logger = logger;

        this.zoo = createZoo();

        logger.info("Zoo application initialized.");
    }

    private Zoo createZoo() {

        logger.fine("Creating animal cages.");

        LionCage lions = new LionCage(3);

        lions.addAnimal(new Lion("Simba"));
        lions.addAnimal(new Lion("Nala"));

        BirdCage birds = new BirdCage(4);

        birds.addAnimal(new Eagle("Storm"));
        birds.addAnimal(new Eagle("Sky"));

        UngulateCage ungulates =
                new UngulateCage(5);

        ungulates.addAnimal(new Zebra("Marty"));

        ungulates.addAnimal(new Zebra("Zara"));

        ungulates.addAnimal(new Giraffe("Melman"));

        Zoo result = new Zoo();

        result.addCage(lions);
        result.addCage(birds);
        result.addCage(ungulates);

        logger.info("Zoo created with "
                + result.getCountOfAnimals()
                + " animals.");

        return result;
    }

    public void run(Scanner scanner) {

        logger.info("Zoo menu opened.");

        boolean running = true;

        while (running) {

            displayMenu();

            if (!scanner.hasNextLine()) {
                break;
            }

            String choice =
                    scanner.nextLine().trim();

            logger.fine("Zoo menu option: " + choice);

            try {

                switch (choice) {

                    case "1":

                        displayZoo();

                        logger.info(
                                "Zoo displayed.");
                        break;

                    case "2":

                        System.out.println(
                                Localization.format(
                                        "zoo.total",
                                        zoo.getCountOfAnimals()));

                        logger.info(
                                "Animal count requested.");
                        break;

                    case "3":

                        zoo.saveToFile(FILE_NAME);

                        System.out.println(
                                Localization.get(
                                        "zoo.saved"));

                        logger.info(
                                "Zoo saved to " + FILE_NAME);
                        break;

                    case "4":

                        zoo = Zoo.loadFromFile(FILE_NAME);

                        System.out.println(
                                Localization.get(
                                        "zoo.loaded"));

                        logger.info(
                                "Zoo loaded from " + FILE_NAME);
                        break;

                    case "5":

                        lab10.selectLanguage(
                                scanner, logger);
                        break;

                    case "0":

                        running = false;

                        logger.info(
                                "Zoo menu closed.");
                        break;

                    default:

                        System.out.println(
                                Localization.get(
                                        "menu.invalid"));

                        logger.warning(
                                "Invalid zoo menu option: "
                                + choice);
                }

            } catch (IOException |
                     ClassNotFoundException e) {

                System.out.println(
                        Localization.get("zoo.error"));

                logger.log(
                        Level.SEVERE,
                        "Zoo file operation failed.",
                        e);
            }
        }
    }

    private void displayZoo() {

        System.out.println("\n=== "
                + Localization.get("zoo.title")
                + " ===");

        for (Cage<?> cage : zoo.getCages()) {

            String cageName =
                    Localization.get(
                            "cage."
                            + cage.getClass()
                                  .getSimpleName());

            System.out.println("\n" + cageName);

            System.out.println(
                    Localization.format(
                            "zoo.occupancy",
                            cage.getOccupiedPlaces(),
                            cage.getCapacity()));

            for (Animal animal : cage.getAnimals()) {

                String animalType =
                        Localization.get(
                                "animal."
                                + animal.getClass()
                                        .getSimpleName());

                System.out.println(
                        " - " + animalType
                        + ": " + animal.getName());
            }
        }

        System.out.println(
                "\n" + Localization.format(
                        "zoo.total",
                        zoo.getCountOfAnimals()));
    }

    private void displayMenu() {

        System.out.println("\n=== "
                + Localization.get("zoo.title")
                + " ===");

        System.out.println("1. "
                + Localization.get("zoo.display"));

        System.out.println("2. "
                + Localization.get("zoo.count"));

        System.out.println("3. "
                + Localization.get("zoo.save"));

        System.out.println("4. "
                + Localization.get("zoo.load"));

        System.out.println("5. "
                + Localization.get("app.language"));

        System.out.println("0. "
                + Localization.get("menu.back"));

        System.out.print(
                Localization.get("menu.select") + " ");
    }
}
