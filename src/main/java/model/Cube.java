package model;

public class Cube extends Toy {
    private int count;

    public Cube(String name, int ageGroup, double price, String size, int quality, int count) {
        super(name, ageGroup, price, size, quality);
        this.count = count;
    }

    @Override
    public String toString() {
        return "Кубики [" + super.toString() + ", Кількість: " + count + " шт.]";
    }
}

