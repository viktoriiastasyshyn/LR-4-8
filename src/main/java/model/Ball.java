package model;

public class Ball extends Toy {
    private double diameter;
    private String sportType;

    public Ball(String name, int ageGroup, double price, String size, int quality, double diameter, String sportType) {
        super(name, ageGroup, price, size, quality);
        this.diameter = diameter;
        this.sportType = sportType;
    }

    @Override
    public String toString() {
        return "М'яч [" + super.toString() + ", Діаметр: " + diameter + " см, Вид спорту: " + sportType + "]";
    }
}

