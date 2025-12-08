package command;

import main.GameRoom;
import main.LoggerService;
import java.util.Scanner;

public class FindByRangeCommand implements Command {
    private GameRoom room;

    public FindByRangeCommand(GameRoom room) { this.room = room; }

    @Override
    public void execute() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Мінімальна ціна: ");
        double min = readDouble(sc);
        System.out.print("Максимальна ціна: ");
        double max = readDouble(sc);

        room.findByRange(min, max);
        LoggerService.info("Пошук іграшок за ціною: " + min + " - " + max);
    }

    private double readDouble(Scanner sc) {
        while (true) {
            try { return Double.parseDouble(sc.nextLine().trim()); }
            catch (Exception e) { System.out.print("Введіть число: "); }
        }
    }
}
