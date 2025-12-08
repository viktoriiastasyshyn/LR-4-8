package command;

import main.GameRoom;
import main.FileManager;
import main.LoggerService;
import java.util.Scanner;

public class SaveToFileCommand implements Command {
    private GameRoom room;

    public SaveToFileCommand(GameRoom room) { this.room = room; }

    @Override
    public void execute() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ім'я файлу для збереження (наприклад gameroom.txt): ");
        String fname = sc.nextLine().trim();
        if (fname.isEmpty()) fname = "gameroom.txt";

        try {
            FileManager.saveToFile(room, fname);
            LoggerService.info("Збережено у файл: " + fname);
        } catch (Exception e) {
            LoggerService.error("Помилка при збереженні у файл: " + fname, e);
        }
    }
}
