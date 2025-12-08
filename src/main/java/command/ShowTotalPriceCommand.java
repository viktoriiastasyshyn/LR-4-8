package command;

import main.GameRoom;
import main.LoggerService;

public class ShowTotalPriceCommand implements Command {
    private GameRoom room;

    public ShowTotalPriceCommand(GameRoom room) { this.room = room; }

    @Override
    public void execute() {
        double total = room.getTotalPrice();
        System.out.println("Загальна вартість всіх іграшок: " + total);
        LoggerService.info("Показана загальна вартість: " + total);
    }
}
