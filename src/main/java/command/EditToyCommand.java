package command;

import main.GameRoom;

public class EditToyCommand implements Command {
    private GameRoom room;

    public EditToyCommand(GameRoom room) {
        this.room = room;
    }

    @Override
    public void execute() {
        System.out.println("Редагування іграшки - ще не реалізовано");
    }
}
