
package lab10;

import java.util.Locale;
import java.util.ResourceBundle;
import java.text.MessageFormat;

public class Localization {

    private static final String BASE_NAME =
            "resources.location.messages";

    private static Locale locale = Locale.ENGLISH;

    private static ResourceBundle bundle =
            ResourceBundle.getBundle(
                    BASE_NAME, locale);

    public static void setLanguage(String language) {

        locale = Locale.forLanguageTag(language);

        bundle = ResourceBundle.getBundle(
                BASE_NAME, locale);
    }

    public static String get(String key) {

        return bundle.getString(key);
    }

    public static String format(
            String key,
            Object... arguments) {

        MessageFormat formatter =
                new MessageFormat(
                        bundle.getString(key),
                        locale);

        return formatter.format(arguments);
    }

    public static Locale getLocale() {

        return locale;
    }
}
