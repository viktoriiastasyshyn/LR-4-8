package command;

import main.GameRoom;
import model.Car;
import org.junit.jupiter.api.Test;
import testutils.TestUtils;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

public class EditToyCommandTest {

    @Test
    void testEditCarToy() {
        GameRoom room = new GameRoom(1000, 10);
        room.addToy(new Car("BMW", 3, 100, "small", 5, "метал"));

        String input = "BMW\nBMW-X\n200\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(TestUtils.teeOutputStream(out));

        EditToyCommand cmd = new EditToyCommand(room);
        cmd.execute();

        assertEquals("BMW-X", room.getToys().get(0).getName());
        assertEquals(200, room.getToys().get(0).getPrice());
        assertTrue(out.toString().contains("Оновлено:"));
    }
}

