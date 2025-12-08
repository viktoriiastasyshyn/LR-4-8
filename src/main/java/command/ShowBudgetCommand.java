package command;

import main.GameRoom;
import main.LoggerService;

public class ShowBudgetCommand implements Command {
    private GameRoom room;

    public ShowBudgetCommand(GameRoom room) { this.room = room; }

    @Override
    public void execute() {
        double remaining = room.getRemainingBudget();
        System.out.println("Залишок бюджету: " + remaining);
        LoggerService.info("Показаний залишок бюджету: " + remaining);
    }
}
