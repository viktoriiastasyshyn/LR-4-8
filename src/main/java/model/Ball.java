package model;
import java.util.Locale;

public class Ball extends Toy {
    private double diameter;
    private String sportType;

    public Ball(String name, int ageGroup, double price, String size, int quality, double diameter, String sportType) {
        super(name, ageGroup, price, size, quality);
        this.diameter = diameter;
        this.sportType = sportType;
    }

    public String getTypeOfSport() {
        return sportType;
    }

    @Override
    public String toString() {
        return "М'яч [" + super.toString() + ", Діаметр: " + diameter + " см, Вид спорту: " + sportType + "]";
    }

    @Override
    public String toDataString() {
        return String.format(Locale.US, "Ball|%s;%d;%.2f;%s;%d;%.2f;%s",
                getName(), getAgeGroup(), getPrice(), getSize(), getQuality(),
                diameter, sportType.replace(";", " "));
    }

    @Override
    public String getType() { return "Ball"; }
}
