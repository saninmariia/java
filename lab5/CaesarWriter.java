
import java.io.FilterWriter;
import java.io.Writer;
import java.io.IOException;

public class CaesarWriter extends FilterWriter {

    private final int key;

    public CaesarWriter(Writer writer, char key) {
        super(writer);
        this.key = key;
    }

    // Encrypt a single character
    public char encrypt(char character) {
        return (char) (character + key);
    }

    @Override
    public void write(int character)
            throws IOException {

        out.write(encrypt((char) character));
    }

    @Override
    public void write(char[] buffer, int offset, int length)
            throws IOException {

        for (int i = offset; i < offset + length; i++) {
            write(buffer[i]);
        }
    }

    @Override
    public void write(String text, int offset, int length)
            throws IOException {

        for (int i = offset; i < offset + length; i++) {
            write(text.charAt(i));
        }
    }
}
