package main;

import model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ToyTest {

    @Test
    void testCarToString() {
        Car c = new Car("BMW", 3, 100, "small", 5, "метал");
        assertTrue(c.toString().contains("Машинка"));
    }

    @Test
    void testDollToData() {
        Doll d = new Doll("Барбі", 5, 150, "medium", 7, "пластик", 3);
        assertTrue(d.toDataString().startsWith("Doll|"));
    }

    @Test
    void testBallProperties() {
        Ball b = new Ball("Nike", 10, 200, "medium", 7, 20, "футбольний");
        assertEquals("футбольний", b.getTypeOfSport());
    }
}
