package command;

import main.GameRoom;
import model.*;
import org.junit.jupiter.api.Test;
import testutils.TestUtils;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

public class AddToyCommandTest {

    @Test
    void testAddCar() {
        String input = "1\nBMW\n3\n100\nsmall\n5\nметал\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(TestUtils.teeOutputStream(out));

        GameRoom room = new GameRoom(1000, 10);
        AddToyCommand cmd = new AddToyCommand(room);
        cmd.execute();

        assertEquals(1, room.getToys().size());
        assertTrue(out.toString().contains("Іграшку додано."));
    }
}



