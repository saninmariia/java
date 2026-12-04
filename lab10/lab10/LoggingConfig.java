
package lab10;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import java.util.logging.ConsoleHandler;
import java.util.logging.FileHandler;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class LoggingConfig {

    private static final Logger LOGGER =
            Logger.getLogger("Lab10");

    public static Logger initialize()
            throws IOException {

        LOGGER.setUseParentHandlers(false);

        close();

        LOGGER.setLevel(Level.FINE);

        FileHandler fileHandler =
                new FileHandler("lab10.log", true);

        fileHandler.setLevel(Level.FINE);

        fileHandler.setEncoding(
                StandardCharsets.UTF_8.name());

        fileHandler.setFormatter(
                new SimpleFormatter());

        LOGGER.addHandler(fileHandler);

        ConsoleHandler consoleHandler =
                new ConsoleHandler();

        consoleHandler.setLevel(Level.WARNING);

        consoleHandler.setEncoding(
                StandardCharsets.UTF_8.name());

        consoleHandler.setFormatter(
                new SimpleFormatter());

        LOGGER.addHandler(consoleHandler);

        LOGGER.info("Logging initialized.");

        return LOGGER;
    }

    public static void demonstrateLevels() {

        LOGGER.severe("SEVERE demonstration");

        LOGGER.warning("WARNING demonstration");

        LOGGER.info("INFO demonstration");

        LOGGER.config("CONFIG demonstration");

        LOGGER.fine("FINE demonstration");

        LOGGER.finer("FINER demonstration");

        LOGGER.finest("FINEST demonstration");

        for (Handler handler : LOGGER.getHandlers()) {

            handler.flush();
        }
    }

    public static void close() {

        for (Handler handler : LOGGER.getHandlers()) {

            handler.flush();

            handler.close();

            LOGGER.removeHandler(handler);
        }
    }
}
