package command;

import org.junit.jupiter.api.Test;
import testutils.TestUtils;

import java.io.ByteArrayOutputStream;

import static org.junit.jupiter.api.Assertions.*;

public class HelpCommandTest {

    @Test
    void testHelpOutput() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(TestUtils.teeOutputStream(out));

        new HelpCommand().execute();

        assertTrue(out.toString().contains("Довідка:"));
        assertTrue(out.toString().contains("додавати, видаляти, редагувати"));
    }
}
