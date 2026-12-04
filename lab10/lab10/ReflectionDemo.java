
package lab10;

import java.lang.reflect.Field;
import java.util.Scanner;

public class ReflectionDemo {

    public static void changeString(
            String original,
            String replacement)
            throws ReflectiveOperationException {

        Field valueField =
                String.class.getDeclaredField("value");

        valueField.setAccessible(true);

        // Java 8 representation
        if (valueField.getType() == char[].class) {

            valueField.set(
                    original,
                    replacement.toCharArray());

        // Java 9+ representation
        } else if (valueField.getType() == byte[].class) {

            Field coderField =
                    String.class.getDeclaredField("coder");

            coderField.setAccessible(true);

            byte[] newValue =
                    ((byte[]) valueField.get(replacement))
                            .clone();

            byte newCoder =
                    coderField.getByte(replacement);

            valueField.set(original, newValue);

            coderField.setByte(original, newCoder);

            Field hashIsZeroField =
                    String.class.getDeclaredField(
                            "hashIsZero");

            hashIsZeroField.setAccessible(true);

            hashIsZeroField.setBoolean(original, false);

        } else {

            throw new IllegalStateException(
                    "Unsupported String representation.");
        }

        // Reset cached hash code
        Field hashField =
                String.class.getDeclaredField("hash");

        hashField.setAccessible(true);

        hashField.setInt(original, 0);
    }

    public static void run(Scanner scanner)
            throws ReflectiveOperationException {

        System.out.println(
                "\n=== TASK 10.1: REFLECTION ===");

        Field valueField =
                String.class.getDeclaredField("value");

        System.out.println("Java version: "
                + System.getProperty("java.version"));

        System.out.println("String.value type: "
                + valueField.getType().getTypeName());

        // String literal
        String literal = "ReflectionLiteral10";

        String backup =
                new String(literal.toCharArray());

        String alias = literal;

        System.out.println("\n--- String literal ---");

        System.out.println("Before: " + literal);

        int identityBefore =
                System.identityHashCode(literal);

        try {

            changeString(literal, "Modified literal");

            System.out.println("After: " + literal);

            System.out.println("Alias: " + alias);

            System.out.println("Same reference: "
                    + (literal == alias));

            System.out.println("Same identity hash: "
                    + (identityBefore ==
                    System.identityHashCode(literal)));

        } finally {

            changeString(literal, backup);
        }

        System.out.println("Restored: " + literal);

        // Keyboard input
        System.out.println("\n--- Keyboard input ---");

        System.out.print("Enter original string: ");

        String input =
                new String(scanner.nextLine().toCharArray());

        System.out.print("Enter replacement string: ");

        String replacement = scanner.nextLine();

        alias = input;

        identityBefore =
                System.identityHashCode(input);

        System.out.println("Before: " + input);

        changeString(input, replacement);

        System.out.println("After: " + input);

        System.out.println("Alias: " + alias);

        System.out.println("Same reference: "
                + (input == alias));

        System.out.println("Same identity hash: "
                + (identityBefore ==
                System.identityHashCode(input)));

        System.out.println("Content equals replacement: "
                + input.equals(replacement));
    }
}
