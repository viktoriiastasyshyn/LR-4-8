package command;

import main.GameRoom;
import model.Car;
import org.junit.jupiter.api.Test;
import testutils.TestUtils;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

public class ShowAllToysCommandTest {

    @Test
    void testShowAllToys() {
        GameRoom room = new GameRoom(1000, 10);
        room.addToy(new Car("BMW", 3, 100, "small", 5, "метал"));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(TestUtils.teeOutputStream(out));

        new ShowAllToysCommand(room).execute();

        assertTrue(out.toString().contains("Машинка ["));
        assertTrue(out.toString().contains("BMW"));
    }
}
