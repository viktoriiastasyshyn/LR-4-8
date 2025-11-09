package main;

public class FileManager {
    public static void saveToFile(GameRoom room, String filename) {
        System.out.println("Збереження у файл " + filename + " (ще не реалізовано)");
    }

    public static GameRoom loadFromFile(String filename) {
        System.out.println("Завантаження з файлу " + filename + " (ще не реалізовано)");
        return new GameRoom(1000, 20);
    }
}

