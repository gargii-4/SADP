
import java.io.*;

class LowerCaseInputStream extends FilterInputStream {

    protected LowerCaseInputStream(InputStream in) {
        super(in);
    }

    public int read() throws IOException {
        int c = super.read();

        if (c == -1)
            return -1;

        return Character.toLowerCase((char)c);
    }

    public int read(byte[] b, int offset, int length)
            throws IOException {

        int result = super.read(b, offset, length);

        for (int i = offset; i < offset + result; i++) {
            b[i] = (byte) Character.toLowerCase((char)b[i]);
        }

        return result;
    }
}

public class Main {
    public static void main(String[] args) throws IOException {

        String text = "HELLO JAVA PROGRAM";

        InputStream input = new ByteArrayInputStream(
            text.getBytes()
        );

        InputStream lower = new LowerCaseInputStream(input);

        int ch;

        while ((ch = lower.read()) != -1) {
            System.out.print((char) ch);
        }

        lower.close();
    }
}
