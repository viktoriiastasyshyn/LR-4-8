package command;

import main.GameRoom;

public class ShowTotalPriceCommand implements Command {
    private GameRoom room;

    public ShowTotalPriceCommand(GameRoom room) {
        this.room = room;
    }

    @Override
    public void execute() {
        System.out.printf("Загальна вартість: %.2f\n", room.getTotalPrice());
    }
}
