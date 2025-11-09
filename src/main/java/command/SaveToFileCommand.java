package command;

import main.GameRoom;
import main.FileManager;

public class SaveToFileCommand implements Command {
    private GameRoom room;

    public SaveToFileCommand(GameRoom room) {
        this.room = room;
    }

    @Override
    public void execute() {
        FileManager.saveToFile(room, "gameroom.txt");
    }
}
