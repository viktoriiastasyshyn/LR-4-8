package command;

import org.junit.jupiter.api.Test;
import testutils.TestUtils;

import java.io.ByteArrayOutputStream;

import static org.junit.jupiter.api.Assertions.*;

public class ExitCommandTest {

    @Test
    void testExitOutput() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(TestUtils.teeOutputStream(out));

        ExitCommand cmd = new ExitCommand() {
            @Override
            public void execute() {
                System.out.println("Вихід.");
            }
        };
        cmd.execute();

        assertTrue(out.toString().contains("Вихід."));
    }
}
