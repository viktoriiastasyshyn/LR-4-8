package command;

import main.GameRoom;
import model.Car;
import org.junit.jupiter.api.Test;
import testutils.TestUtils;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

public class ShowTotalPriceCommandTest {

    @Test
    void testShowTotalPrice() {
        GameRoom room = new GameRoom(1000, 10);
        room.addToy(new Car("BMW", 3, 100, "small", 5, "метал"));
        room.addToy(new Car("Audi", 3, 200, "small", 5, "метал"));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(TestUtils.teeOutputStream(out));

        new ShowTotalPriceCommand(room).execute();

        String output = out.toString().replace(',', '.');
        assertTrue(output.contains("Загальна вартість: 300.00"));
    }
}
