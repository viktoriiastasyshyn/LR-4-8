package main;

import model.*;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

public class FileManagerTest {

    @Test
    void testSaveAndLoadFile() {
        String filename = "test_gameroom.txt";

        GameRoom room = new GameRoom(1000, 10);
        room.addToy(new Car("BMW", 3, 100, "small", 5, "метал"));
        room.addToy(new Ball("Nike", 10, 200, "medium", 7, 22.5, "футбол"));

        FileManager.saveToFile(room, filename);

        File f = new File(filename);
        assertTrue(f.exists());

        GameRoom loaded = FileManager.loadFromFile(filename);

        assertEquals(2, loaded.getToys().size());
        assertEquals(300, loaded.getTotalPrice());

        f.delete();
    }
}
