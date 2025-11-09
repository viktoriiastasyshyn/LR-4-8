package model;

public class Car extends Toy {
    private String type;

    public Car(String name, int ageGroup, double price, String size, int quality, String type) {
        super(name, ageGroup, price, size, quality);
        this.type = type;
    }

    @Override
    public String toString() {
        return "Машинка [" + super.toString() + ", Тип: " + type + "]";
    }
}
