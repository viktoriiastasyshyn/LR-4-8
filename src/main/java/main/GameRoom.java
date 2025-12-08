package main;

import model.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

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
        LoggerService.info("Створено GameRoom з бюджетом " + maxBudget + " та кількістю " + maxQuantity);
    }

    public boolean addToy(Toy toy) {
        if (toys.size() >= maxQuantity) {
            LoggerService.warning("Спроба додати іграшку, коли досягнуто максимум: " + maxQuantity);
            System.out.println("Досягнуто максимальної кількості іграшок: " + maxQuantity);
            return false;
        }
        if (currentSum + toy.getPrice() > maxBudget) {
            LoggerService.warning("Недостатньо бюджету для іграшки " + toy.getName());
            System.out.println("Недостатньо бюджету для додавання іграшки.");
            return false;
        }
        toys.add(toy);
        currentSum += toy.getPrice();
        LoggerService.info("Додано іграшку: " + toy.getName() + ", ціна: " + toy.getPrice());
        return true;
    }

    public boolean removeToy(String name) {
        Optional<Toy> found = toys.stream().filter(t -> t.getName().equalsIgnoreCase(name)).findFirst();
        if (found.isPresent()) {
            Toy t = found.get();
            toys.remove(t);
            currentSum -= t.getPrice();
            LoggerService.info("Видалено іграшку: " + name);
            return true;
        }
        LoggerService.warning("Спроба видалити неіснуючу іграшку: " + name);
        return false;
    }

    public void editToy(String name, Toy newToy) {
        for (int i = 0; i < toys.size(); i++) {
            if (toys.get(i).getName().equalsIgnoreCase(name)) {
                currentSum -= toys.get(i).getPrice();
                toys.set(i, newToy);
                currentSum += newToy.getPrice();
                LoggerService.info("Редаговано іграшку: " + name + " -> " + newToy.getName());
                return;
            }
        }
        LoggerService.warning("Іграшку для редагування не знайдено: " + name);
        System.out.println("Іграшку для редагування не знайдено.");
    }

    public void sortByParameter(String parameter) {
        switch (parameter.toLowerCase()) {
            case "name":
                toys.sort(Comparator.comparing(Toy::getName, String.CASE_INSENSITIVE_ORDER));
                break;
            case "price":
                toys.sort(Comparator.comparingDouble(Toy::getPrice));
                break;
            case "quality":
                toys.sort(Comparator.comparingInt(Toy::getQuality).reversed());
                break;
            default:
                LoggerService.warning("Невідомий параметр сортування: " + parameter);
                System.out.println("Невідомий параметр сортування: " + parameter);
                return;
        }
        LoggerService.info("Сортування виконано за параметром: " + parameter);
    }

    public void findByRange(double min, double max) {
        List<Toy> found = new ArrayList<>();
        for (Toy t : toys) {
            if (t.getPrice() >= min && t.getPrice() <= max) found.add(t);
        }
        if (found.isEmpty()) System.out.println("Іграшок у вказаному діапазоні не знайдено.");
        else {
            System.out.println("Знайдені іграшки:");
            found.forEach(System.out::println);
        }
        LoggerService.info("Пошук іграшок у діапазоні: " + min + " - " + max + " грн");
    }

    public double getTotalPrice() { return currentSum; }

    public double getRemainingBudget() { return maxBudget - currentSum; }

    public void printAllToys() {
        if (toys.isEmpty()) System.out.println("Іграшок поки немає.");
        else toys.forEach(System.out::println);
        LoggerService.info("Показано всі іграшки (" + toys.size() + " шт.)");
    }

    public List<Toy> getToys() { return toys; }

    public void clearAll() { toys.clear(); currentSum = 0; LoggerService.info("Очистка всіх іграшок"); }

    public void recalculateSum() { currentSum = toys.stream().mapToDouble(Toy::getPrice).sum(); }

    public Toy findByName(String name) {
        return toys.stream().filter(t -> t.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
}
