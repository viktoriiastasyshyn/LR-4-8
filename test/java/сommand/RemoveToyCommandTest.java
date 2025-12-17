package command;

import main.GameRoom;
import model.Car;
import org.junit.jupiter.api.Test;
import testutils.TestUtils;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

public class RemoveToyCommandTest {

    @Test
    void testRemoveToy() {
        GameRoom room = new GameRoom(1000, 10);
        room.addToy(new Car("BMW", 3, 100, "small", 5, "метал"));

        String input = "BMW\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(TestUtils.teeOutputStream(out));

        RemoveToyCommand cmd = new RemoveToyCommand(room);
        cmd.execute();

        assertTrue(out.toString().contains("Іграшку видалено."));
        assertEquals(0, room.getToys().size());
    }
}
