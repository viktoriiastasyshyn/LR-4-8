package main;

import command.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Головний клас програми (етап 1 — кістяк меню)
public class Main {
    private static Map<Integer, Command> commands = new HashMap<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GameRoom room = new GameRoom(1000, 20); // тестові дані
        initializeCommands(room);

        while (true) {
            printMenu();
            System.out.print("Оберіть пункт меню: ");
            int choice = scanner.nextInt();
            Command command = commands.get(choice);

            if (command != null) {
                command.execute();
            } else {
                System.out.println("Невірний вибір, спробуйте ще раз.");
            }
        }
    }

    private static void initializeCommands(GameRoom room) {
        commands.put(1, new AddToyCommand(room));
        commands.put(2, new RemoveToyCommand(room));
        commands.put(3, new EditToyCommand(room));
        commands.put(4, new SortToysCommand(room));
        commands.put(5, new FindByRangeCommand(room));
        commands.put(6, new ShowAllToysCommand(room));
        commands.put(7, new ShowTotalPriceCommand(room));
        commands.put(8, new HelpCommand());
        commands.put(9, new ShowBudgetCommand(room));
        commands.put(10, new SaveToFileCommand(room));
        commands.put(11, new ExitCommand());
    }

    private static void printMenu() {
        System.out.println("\nІГРОВА КІМНАТА");
        System.out.println("1. Додати іграшку");
        System.out.println("2. Видалити іграшку");
        System.out.println("3. Редагувати іграшку");
        System.out.println("4. Сортувати іграшки");
        System.out.println("5. Знайти іграшки у діапазоні");
        System.out.println("6. Показати всі іграшки");
        System.out.println("7. Показати загальну вартість іграшок");
        System.out.println("8. Довідка");
        System.out.println("9. Показати залишок бюджету");
        System.out.println("10. Зберегти у файл");
        System.out.println("11. Вихід");
    }
}
