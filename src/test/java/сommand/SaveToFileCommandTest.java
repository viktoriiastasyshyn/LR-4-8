package command;

import main.GameRoom;
import main.FileManager;
import model.Car;
import org.junit.jupiter.api.Test;
import testutils.TestUtils;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

public class SaveToFileCommandTest {

    @Test
    void testSaveToFile() {
        GameRoom room = new GameRoom(1000, 10);
        room.addToy(new Car("BMW", 3, 100, "small", 5, "метал"));

        String input = "test_gameroom.txt\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(TestUtils.teeOutputStream(out));

        SaveToFileCommand cmd = new SaveToFileCommand(room);
        cmd.execute();

        File f = new File("test_gameroom.txt");
        assertTrue(f.exists());

        f.delete();
    }
}

