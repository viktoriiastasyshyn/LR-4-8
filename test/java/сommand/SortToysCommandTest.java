package command;

import main.GameRoom;
import model.Car;
import org.junit.jupiter.api.Test;
import testutils.TestUtils;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

public class SortToysCommandTest {

    @Test
    void testSortByName() {
        GameRoom room = new GameRoom(1000, 10);
        room.addToy(new Car("B", 3, 100, "small", 5, "метал"));
        room.addToy(new Car("A", 3, 200, "small", 5, "метал"));

        String input = "1\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(TestUtils.teeOutputStream(out));

        SortToysCommand cmd = new SortToysCommand(room);
        cmd.execute();

        assertEquals("A", room.getToys().get(0).getName());
    }
}
