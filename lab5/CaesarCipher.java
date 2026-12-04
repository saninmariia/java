
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

public class CaesarCipher {

    // Encrypt the contents of a file
    public static void encryptFile(
            String inputFile,
            String outputFile,
            char key) throws IOException {

        try (
            Reader reader = Files.newBufferedReader(
                    Path.of(inputFile),
                    StandardCharsets.UTF_8);

            DataOutputStream dataOutput =
                    new DataOutputStream(
                            new BufferedOutputStream(
                                    new FileOutputStream(outputFile)));

            CaesarWriter writer = new CaesarWriter(
                    new Writer() {

                        @Override
                        public void write(
                                char[] buffer,
                                int offset,
                                int length)
                                throws IOException {

                            for (int i = offset;
                                 i < offset + length; i++) {

                                dataOutput.writeChar(buffer[i]);
                            }
                        }

                        @Override
                        public void flush()
                                throws IOException {
                            dataOutput.flush();
                        }

                        @Override
                        public void close()
                                throws IOException {
                            dataOutput.flush();
                        }

                    }, key)
        ) {

            int character;

            while ((character = reader.read()) != -1) {
                writer.write(character);
            }
        }
    }

    // Decrypt the contents of a file
    public static void decryptFile(
            String inputFile,
            String outputFile,
            char key) throws IOException {

        try (
            DataInputStream dataInput =
                    new DataInputStream(
                            new BufferedInputStream(
                                    new FileInputStream(inputFile)));

            CaesarReader reader = new CaesarReader(
                    new Reader() {

                        @Override
                        public int read(
                                char[] buffer,
                                int offset,
                                int length)
                                throws IOException {

                            int count = 0;

                            while (count < length) {

                                try {
                                    buffer[offset + count] =
                                            dataInput.readChar();

                                    count++;

                                } catch (EOFException e) {
                                    break;
                                }
                            }

                            if (count == 0 && length > 0) {
                                return -1;
                            }

                            return count;
                        }

                        @Override
                        public void close() {
                            // Closed by try-with-resources
                        }

                    }, key);

            Writer writer = Files.newBufferedWriter(
                    Path.of(outputFile),
                    StandardCharsets.UTF_8)
        ) {

            int character;

            while ((character = reader.read()) != -1) {
                writer.write(character);
            }
        }
    }

    // Run encryption and decryption
    public static void run(
            String inputFile,
            String encryptedFile,
            String decryptedFile,
            char key) throws IOException {

        System.out.println("\n=== TASK 5.2 ===");

        System.out.println("Encryption key: " + key);
        System.out.println("Key code: " + (int) key);

        encryptFile(inputFile, encryptedFile, key);

        System.out.println("File encrypted successfully.");
        System.out.println("Encrypted file: " + encryptedFile);

        decryptFile(encryptedFile, decryptedFile, key);

        System.out.println("File decrypted successfully.");
        System.out.println("Decrypted file: " + decryptedFile);

        String original = Files.readString(
                Path.of(inputFile),
                StandardCharsets.UTF_8);

        String restored = Files.readString(
                Path.of(decryptedFile),
                StandardCharsets.UTF_8);

        System.out.println("\nOriginal text:");
        System.out.println(original);

        System.out.println("\nDecrypted text:");
        System.out.println(restored);

        System.out.println("\nTexts are equal: "
                + original.equals(restored));
    }
}
