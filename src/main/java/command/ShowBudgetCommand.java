package command;

import main.GameRoom;

public class ShowBudgetCommand implements Command {
    private GameRoom room;

    public ShowBudgetCommand(GameRoom room) {
        this.room = room;
    }

    @Override
    public void execute() {
        System.out.printf("Залишок бюджету: %.2f\n", room.getRemainingBudget());
    }
}
