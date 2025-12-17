package command;

import main.GameRoom;
import model.Car;
import org.junit.jupiter.api.Test;
import testutils.TestUtils;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

public class ShowBudgetCommandTest {

    @Test
    void testShowBudget() {
        GameRoom room = new GameRoom(500, 10);
        room.addToy(new Car("BMW", 3, 100, "small", 5, "метал"));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(TestUtils.teeOutputStream(out));

        new ShowBudgetCommand(room).execute();

        String output = out.toString().replace(',', '.');
        assertTrue(output.contains("Залишок бюджету: 400.00"));
    }
}
