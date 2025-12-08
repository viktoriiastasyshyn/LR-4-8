package command;

import main.GameRoom;
import main.LoggerService;
import java.util.Scanner;
import model.Toy;

public class EditToyCommand implements Command {
    private GameRoom room;

    public EditToyCommand(GameRoom room) { this.room = room; }

    @Override
    public void execute() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введіть назву іграшки для редагування: ");
        String name = sc.nextLine().trim();
        Toy existing = room.findByName(name);
        if (existing == null) {
            System.out.println("Іграшку не знайдено.");
            LoggerService.warning("Спроба редагувати неіснуючу іграшку: " + name);
            return;
        }

        System.out.println("Знайдено: " + existing);
        System.out.println("Ви можете змінити назву та ціну. Залиште поле пустим, щоб не змінювати.");
        System.out.print("Нова назва: ");
        String newName = sc.nextLine().trim();
        if (!newName.isEmpty()) existing.setName(newName);

        System.out.print("Нова ціна: ");
        String priceLine = sc.nextLine().trim();
        if (!priceLine.isEmpty()) {
            try {
                double p = Double.parseDouble(priceLine);
                existing.setPrice(p);
            } catch (NumberFormatException e) {
                System.out.println("Невірний формат ціни - залишено стару.");
                LoggerService.warning("Невірний формат ціни при редагуванні іграшки: " + name);
            }
        }

        System.out.println("Оновлено: " + existing);
        room.recalculateSum();
        LoggerService.info("Редаговано іграшку: " + existing.getName());
    }
}
