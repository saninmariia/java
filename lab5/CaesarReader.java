
import java.io.FilterReader;
import java.io.Reader;
import java.io.IOException;

public class CaesarReader extends FilterReader {

    private final int key;

    public CaesarReader(Reader reader, char key) {
        super(reader);
        this.key = key;
    }

    // Decrypt a single character
    public char decrypt(char character) {
        return (char) (character - key);
    }

    @Override
    public int read() throws IOException {

        int character = in.read();

        if (character == -1) {
            return -1;
        }

        return decrypt((char) character);
    }

    @Override
    public int read(char[] buffer, int offset, int length)
            throws IOException {

        int count = in.read(buffer, offset, length);

        if (count == -1) {
            return -1;
        }

        for (int i = offset; i < offset + count; i++) {
            buffer[i] = decrypt(buffer[i]);
        }

        return count;
    }
}
