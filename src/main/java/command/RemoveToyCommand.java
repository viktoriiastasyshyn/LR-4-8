package command;

import main.GameRoom;

public class RemoveToyCommand implements Command {
    private GameRoom room;

    public RemoveToyCommand(GameRoom room) {
        this.room = room;
    }

    @Override
    public void execute() {
        System.out.println("Видалення іграшки - ще не реалізовано");
    }
}


