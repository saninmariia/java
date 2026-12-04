
package lab10;

import java.io.IOException;
import java.util.Scanner;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.logging.Level;
import java.util.logging.Logger;

public class lab10 {

    public static void main(String[] args) {
        System.setOut(new PrintStream(
                System.out, true, StandardCharsets.UTF_8));

        System.setErr(new PrintStream(
                System.err, true, StandardCharsets.UTF_8));
                
        try (Scanner scanner =
                     new Scanner(System.in)) {

            Logger logger =
                    LoggingConfig.initialize();

            logger.info("Lab10 started.");

            ZooApplication zooApplication =
                    new ZooApplication(logger);

            boolean running = true;

            while (running) {

                displayMenu();

                if (!scanner.hasNextLine()) {
                    break;
                }

                String choice =
                        scanner.nextLine().trim();

                logger.fine(
                        "Main menu option: " + choice);

                switch (choice) {

                    case "1":

                        logger.info(
                                "Reflection demonstration started.");

                        try {

                            ReflectionDemo.run(scanner);

                            logger.info(
                                    "Reflection demonstration completed.");

                        } catch (ReflectiveOperationException |
                                 RuntimeException e) {

                            System.out.println(
                                    Localization.get(
                                            "reflection.error"));

                            logger.log(
                                    Level.SEVERE,
                                    "Reflection failed.",
                                    e);
                        }

                        break;

                    case "2":

                        zooApplication.run(scanner);
                        break;

                    case "3":

                        LoggingConfig.demonstrateLevels();

                        System.out.println(
                                Localization.get(
                                        "logging.done"));

                        System.out.println(
                                Localization.get(
                                        "logging.file"));
                        break;

                    case "4":

                        selectLanguage(scanner, logger);
                        break;

                    case "0":

                        running = false;
                        break;

                    default:

                        System.out.println(
                                Localization.get(
                                        "menu.invalid"));

                        logger.warning(
                                "Invalid main menu option: "
                                + choice);
                }
            }

            logger.info("Lab10 finished.");

            System.out.println(
                    Localization.get("app.finished"));

        } catch (IOException e) {

            System.err.println(
                    "Logging initialization failed: "
                    + e.getMessage());

        } finally {

            LoggingConfig.close();
        }
    }

    public static void selectLanguage(
            Scanner scanner,
            Logger logger) {

        System.out.println("\n=== "
                + Localization.get("language.title")
                + " ===");

        System.out.println("1. English");

        System.out.println("2. Українська");

        System.out.println("0. "
                + Localization.get("menu.back"));

        System.out.print(
                Localization.get("menu.select") + " ");

        if (!scanner.hasNextLine()) {
            return;
        }

        String choice =
                scanner.nextLine().trim();

        switch (choice) {

            case "1":

                Localization.setLanguage("en");
                break;

            case "2":

                Localization.setLanguage("uk");
                break;

            case "0":

                return;

            default:

                System.out.println(
                        Localization.get("menu.invalid"));

                logger.warning(
                        "Invalid language option.");

                return;
        }

        logger.info("Language changed to: "
                + Localization.getLocale()
                              .toLanguageTag());

        System.out.println(
                Localization.get("language.changed"));
    }

    private static void displayMenu() {

        System.out.println("\n=== "
                + Localization.get("app.title")
                + " ===");

        System.out.println("1. "
                + Localization.get("app.reflection"));

        System.out.println("2. "
                + Localization.get("app.zoo"));

        System.out.println("3. "
                + Localization.get("app.logging"));

        System.out.println("4. "
                + Localization.get("app.language"));

        System.out.println("0. "
                + Localization.get("app.exit"));

        System.out.print(
                Localization.get("menu.select") + " ");
    }
}
