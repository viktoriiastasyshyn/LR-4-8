package command;

import main.GameRoom;

public class SortToysCommand implements Command {
    private GameRoom room;

    public SortToysCommand(GameRoom room) {
        this.room = room;
    }

    @Override
    public void execute() {
        System.out.println("Сортування - ще не реалізовано");
    }
}
