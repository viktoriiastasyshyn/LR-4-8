package command;

import main.GameRoom;

public class ShowAllToysCommand implements Command {
    private GameRoom room;

    public ShowAllToysCommand(GameRoom room) {
        this.room = room;
    }

    @Override
    public void execute() {
        room.printAllToys();
    }
}
