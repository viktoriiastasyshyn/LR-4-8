package main;

import model.Toy;
import java.util.ArrayList;

// Клас керує колекцією іграшок, бюджетом і кількістю
public class GameRoom {
    private ArrayList<Toy> toys;
    private double maxBudget;
    private int maxQuantity;
    private double currentSum;

    public GameRoom(double maxBudget, int maxQuantity) {
        this.toys = new ArrayList<>();
        this.maxBudget = maxBudget;
        this.maxQuantity = maxQuantity;
        this.currentSum = 0;
    }

    public void addToy(Toy toy) {
        System.out.println("addToy() ще не реалізовано");
    }

    public void removeToy(String name) {
        System.out.println("removeToy() ще не реалізовано");
    }

    public void editToy(String name, Toy newToy) {
        System.out.println("editToy() ще не реалізовано");
    }

    public void sortByParameter(String parameter) {
        System.out.println("sortByParameter() ще не реалізовано");
    }

    public void findByRange(double min, double max) {
        System.out.println("findByRange() ще не реалізовано");
    }

    public double getTotalPrice() {
        return currentSum;
    }

    public double getRemainingBudget() {
        return maxBudget - currentSum;
    }

    public void printAllToys() {
        if (toys.isEmpty()) {
            System.out.println("Іграшок поки немає.");
        } else {
            for (Toy toy : toys) {
                System.out.println(toy);
            }
        }
    }
}

