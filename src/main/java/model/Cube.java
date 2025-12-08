package model;
import java.util.Locale;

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

    @Override
    public String toDataString() {
        return String.format(Locale.US, "Cube|%s;%d;%.2f;%s;%d;%d",
                getName(), getAgeGroup(), getPrice(), getSize(), getQuality(), count);
    }

    @Override
    public String getType() { return "Cube"; }
}

