package main;

import model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class GameRoomTest {

    @Test
    void testAddToySuccess() {
        GameRoom room = new GameRoom(1000, 5);
        Toy toy = new Car("BMW", 3, 100, "small", 5, "метал");

        assertTrue(room.addToy(toy));
        assertEquals(1, room.getToys().size());
        assertEquals(100, room.getTotalPrice());
    }

    @Test
    void testAddToyExceedsBudget() {
        GameRoom room = new GameRoom(50, 5);
        Toy toy = new Car("Форд", 3, 100, "large", 5, "метал");

        assertFalse(room.addToy(toy));
        assertEquals(0, room.getToys().size());
    }

    @Test
    void testAddToyExceedsQuantity() {
        GameRoom room = new GameRoom(5000, 1);
        room.addToy(new Doll("A", 2, 100, "small", 4, "пластик", 2));

        assertFalse(room.addToy(new Doll("B", 2, 100, "small", 4, "пластик", 2)));
    }

    @Test
    void testRemoveToy() {
        GameRoom room = new GameRoom(1000, 5);
        Toy t = new Ball("Nike", 10, 200, "medium", 7, 22.5, "футбольний");
        room.addToy(t);

        assertTrue(room.removeToy("Nike"));
        assertEquals(0, room.getToys().size());
    }

    @Test
    void testSortByPrice() {
        GameRoom room = new GameRoom(2000, 5);

        room.addToy(new Car("B", 3, 300, "s", 7, "метал"));
        room.addToy(new Car("A", 3, 100, "s", 7, "метал"));

        room.sortByParameter("price");

        assertEquals("A", room.getToys().get(0).getName());
    }

    @Test
    void testFindByName() {
        GameRoom room = new GameRoom(1000, 5);
        Toy t = new Doll("Барбі", 5, 150, "small", 9, "пластик", 3);

        room.addToy(t);
        assertNotNull(room.findByName("Барбі"));
        assertNull(room.findByName("Немає"));
    }

    @Test
    void testRecalculateSum() {
        GameRoom room = new GameRoom(1000, 5);

        room.addToy(new Car("A", 3, 100, "small", 7, "метал"));
        room.addToy(new Car("B", 3, 200, "small", 7, "метал"));

        room.recalculateSum();

        assertEquals(300, room.getTotalPrice());
    }
}

