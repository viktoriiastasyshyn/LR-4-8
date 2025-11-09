package model;

// Базовий клас для всіх іграшок
public abstract class Toy {
    private String name;
    private int ageGroup;
    private double price;
    private String size;
    private int quality;

    public Toy(String name, int ageGroup, double price, String size, int quality) {
        this.name = name;
        this.ageGroup = ageGroup;
        this.price = price;
        this.size = size;
        this.quality = quality;
    }

    // Використовуються в GameRoom
    public String getName() { return name; }
    public double getPrice() { return price; }

    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return String.format("Назва: %s, Ціна: %.2f грн, Вік: %d+, Розмір: %s, Якість: %d",
                name, price, ageGroup, size, quality);
    }
}
