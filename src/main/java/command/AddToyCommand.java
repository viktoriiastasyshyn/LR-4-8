package command;

import main.GameRoom;
import main.LoggerService;
import model.*;
import java.util.Scanner;

public class AddToyCommand implements Command {
    private GameRoom room;

    public AddToyCommand(GameRoom room) {
        this.room = room;
    }

    @Override
    public void execute() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Оберіть тип іграшки: 1-Машинка, 2-Лялька, 3-М'яч, 4-Кубики");
            int t = readInt(sc);
            LoggerService.info("Вибрано тип іграшки: " + t);

            System.out.print("Назва: ");
            String name = sc.nextLine().trim();
            System.out.print("Вікова група (ціле число): ");
            int age = readInt(sc);
            System.out.print("Ціна (наприклад 199.99): ");
            double price = readDouble(sc);
            System.out.print("Розмір (наприклад small/medium/large): ");
            String size = sc.nextLine().trim();
            System.out.print("Якість (1-10): ");
            int quality = readInt(sc);

            Toy toy = null;
            switch (t) {
                case 1:
                    System.out.print("Тип машинки (наприклад металева): ");
                    String type = sc.nextLine().trim();
                    toy = new Car(name, age, price, size, quality, type);
                    break;
                case 2:
                    System.out.print("Матеріал ляльки (наприклад тканина/пластик): ");
                    String material = sc.nextLine().trim();
                    System.out.print("Кількість аксесуарів: ");
                    int acc = readInt(sc);
                    toy = new Doll(name, age, price, size, quality, material, acc);
                    break;
                case 3:
                    System.out.print("Діаметр (в см, наприклад 22.5): ");
                    double d = readDouble(sc);
                    System.out.print("Вид спорту (наприклад футбол): ");
                    String sport = sc.nextLine().trim();
                    toy = new Ball(name, age, price, size, quality, d, sport);
                    break;
                case 4:
                    System.out.print("Кількість кубиків: ");
                    int count = readInt(sc);
                    toy = new Cube(name, age, price, size, quality, count);
                    break;
                default:
                    System.out.println("Невірний тип.");
                    LoggerService.warning("Введено невірний тип іграшки: " + t);
                    return;
            }

            boolean added = room.addToy(toy);
            if (added) {
                System.out.println("Іграшку додано.");
                LoggerService.info("Іграшку успішно додано: " + toy.getName());
            }

        } catch (Exception e) {
            LoggerService.error("Помилка при додаванні іграшки", e);
            System.out.println("Сталася помилка при додаванні іграшки: " + e.getMessage());
        }
    }

    private int readInt(Scanner sc) {
        while (true) {
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (Exception e) {
                System.out.print("Введіть ціле число: ");
                LoggerService.warning("Невірний ввід числа");
            }
        }
    }

    private double readDouble(Scanner sc) {
        while (true) {
            try { return Double.parseDouble(sc.nextLine().trim()); }
            catch (Exception e) {
                System.out.print("Введіть число (наприклад 30.99): ");
                LoggerService.warning("Невірний ввід числа з плаваючою комою");
            }
        }
    }
}
