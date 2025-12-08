package model;
import java.util.Locale;

public class Doll extends Toy {
    private String material;
    private int accessoriesCount;

    public Doll(String name, int ageGroup, double price, String size, int quality, String material, int accessoriesCount) {
        super(name, ageGroup, price, size, quality);
        this.material = material;
        this.accessoriesCount = accessoriesCount;
    }

    @Override
    public String toString() {
        return "Лялька [" + super.toString() + ", Матеріал: " + material + ", Аксесуарів: " + accessoriesCount + "]";
    }

    @Override
    public String toDataString() {
        return String.format(Locale.US, "Doll|%s;%d;%.2f;%s;%d;%s;%d",
                getName(), getAgeGroup(), getPrice(), getSize(), getQuality(),
                material.replace(";", " "), accessoriesCount);
    }

    @Override
    public String getType() { return "Doll"; }
}
