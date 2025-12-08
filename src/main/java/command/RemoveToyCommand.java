package command;

import main.GameRoom;
import main.LoggerService;
import java.util.Scanner;

public class RemoveToyCommand implements Command {
    private GameRoom room;

    public RemoveToyCommand(GameRoom room) { this.room = room; }

    @Override
    public void execute() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введіть назву іграшки для видалення: ");
        String name = sc.nextLine().trim();
        boolean removed = room.removeToy(name);
        if (removed) {
            System.out.println("Іграшку видалено.");
            LoggerService.info("Видалено іграшку: " + name);
        } else {
            System.out.println("Іграшку не знайдено.");
            LoggerService.warning("Спроба видалити неіснуючу іграшку: " + name);
        }
    }
}




