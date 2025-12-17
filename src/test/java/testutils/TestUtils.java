package testutils;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;

public class TestUtils {
    public static PrintStream teeOutputStream(ByteArrayOutputStream baos) {
        PrintStream console = System.out;
        return new PrintStream(new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                console.write(b);
                baos.write(b);
            }
        }, true);
    }
}
