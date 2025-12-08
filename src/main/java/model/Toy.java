package model;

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

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getAgeGroup() { return ageGroup; }
    public String getSize() { return size; }
    public int getQuality() { return quality; }

    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return String.format("Назва: %s, Ціна: %.2f грн, Вік: %d+, Розмір: %s, Якість: %d",
                name, price, ageGroup, size, quality);
    }

    public abstract String toDataString();
    public abstract String getType();
}
