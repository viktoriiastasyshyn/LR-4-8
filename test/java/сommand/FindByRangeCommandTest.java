package command;

import main.GameRoom;
import model.Car;
import org.junit.jupiter.api.Test;
import testutils.TestUtils;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

public class FindByRangeCommandTest {

    @Test
    void testFindByRange() {
        GameRoom room = new GameRoom(1000, 10);
        room.addToy(new Car("BMW", 3, 100, "small", 5, "метал"));
        room.addToy(new Car("Ауді", 3, 300, "small", 5, "метал"));

        String input = "50\n150\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(TestUtils.teeOutputStream(out));

        FindByRangeCommand cmd = new FindByRangeCommand(room);
        cmd.execute();

        assertTrue(out.toString().contains("BMW"));
        assertFalse(out.toString().contains("Ауді"));
    }
}
