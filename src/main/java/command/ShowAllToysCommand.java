package command;

import main.GameRoom;
import main.LoggerService;

public class ShowAllToysCommand implements Command {
    private GameRoom room;

    public ShowAllToysCommand(GameRoom room) { this.room = room; }

    @Override
    public void execute() {
        if (room.getToys().isEmpty()) {
            System.out.println("Іграшок немає.");
            LoggerService.info("Спроба показати всі іграшки: список порожній");
        } else {
            room.getToys().forEach(System.out::println);
            LoggerService.info("Показано всі іграшки (" + room.getToys().size() + " шт.)");
        }
    }
}
