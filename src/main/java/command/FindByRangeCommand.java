package command;

import main.GameRoom;

public class FindByRangeCommand implements Command {
    private GameRoom room;

    public FindByRangeCommand(GameRoom room) {
        this.room = room;
    }

    @Override
    public void execute() {
        System.out.println("Пошук по діапазону - ще не реалізовано");
    }
}
