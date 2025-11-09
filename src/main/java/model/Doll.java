package model;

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
}

