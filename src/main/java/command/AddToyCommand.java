package command;

import main.GameRoom;

public class AddToyCommand implements Command {
    private GameRoom room;

    public AddToyCommand(GameRoom room) {
        this.room = room;
    }

    @Override
    public void execute() {
        System.out.println("Додавання нової іграшки - ще не реалізовано");
    }
}

