package command;

import main.GameRoom;
import main.LoggerService;
import java.util.Scanner;

public class SortToysCommand implements Command {
    private GameRoom room;

    public SortToysCommand(GameRoom room) { this.room = room; }

    @Override
    public void execute() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Сортувати за: 1-Назвою, 2-Ціною, 3-Якістю");
        int c = readInt(sc);
        switch (c) {
            case 1:
                room.sortByParameter("name");
                LoggerService.info("Сортування за назвою");
                break;
            case 2:
                room.sortByParameter("price");
                LoggerService.info("Сортування за ціною");
                break;
            case 3:
                room.sortByParameter("quality");
                LoggerService.info("Сортування за якістю");
                break;
            default:
                System.out.println("Невірний вибір");
                LoggerService.warning("Спроба сортування з невірним параметром: " + c);
                return;
        }
        System.out.println("Сортування виконано.");
    }

    private int readInt(Scanner sc) {
        while (true) {
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (Exception e) { System.out.print("Введіть число: "); }
        }
    }
}
