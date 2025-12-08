package model;
import java.util.Locale;

public class Car extends Toy {
    private String type;

    public Car(String name, int ageGroup, double price, String size, int quality, String type) {
        super(name, ageGroup, price, size, quality);
        this.type = type;
    }

    public String getCarType() { return type; }

    @Override
    public String toString() {
        return "Машинка [" + super.toString() + ", Тип: " + type + "]";
    }

    @Override
    public String toDataString() {
        return String.format(Locale.US, "Car|%s;%d;%.2f;%s;%d;%s",
                getName(), getAgeGroup(), getPrice(), getSize(), getQuality(),
                type.replace(";", " "));
    }

    @Override
    public String getType() { return "Car"; }
}
