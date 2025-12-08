package main;

import model.*;
import java.io.*;

public class FileManager {

    public static void saveToFile(GameRoom room, String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Toy t : room.getToys()) {
                bw.write(t.toDataString());
                bw.newLine();
            }
            System.out.println("Збережено у файл: " + filename);
            LoggerService.info("Збережено GameRoom у файл: " + filename);
        } catch (IOException e) {
            LoggerService.error("Помилка запису у файл: " + filename, e);
            System.out.println("Помилка запису: " + e.getMessage());
        }
    }

    public static GameRoom loadFromFile(String filename) {
        GameRoom room = new GameRoom(1000, 1000);
        File f = new File(filename);
        if (!f.exists()) {
            LoggerService.warning("Файл не знайдено: " + filename);
            System.out.println("Файл не знайдено: " + filename);
            return room;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                Toy t = parseToyLine(line);
                if (t != null) room.addToy(t);
            }
            System.out.println("Завантаження завершено.");
            LoggerService.info("Завантажено GameRoom з файлу: " + filename);
        } catch (IOException e) {
            LoggerService.error("Помилка читання файлу: " + filename, e);
            System.out.println("Помилка читання: " + e.getMessage());
        }
        return room;
    }

    private static Toy parseToyLine(String line) {
        try {
            String[] parts = line.split("\\|", 2);
            if (parts.length < 2) return null;
            String type = parts[0];
            String data = parts[1];
            String[] f = data.split(";");
            switch (type) {
                case "Car":
                    return new Car(f[0], Integer.parseInt(f[1]), Double.parseDouble(f[2]), f[3], Integer.parseInt(f[4]), f[5]);
                case "Doll":
                    return new Doll(f[0], Integer.parseInt(f[1]), Double.parseDouble(f[2]), f[3], Integer.parseInt(f[4]), f[5], Integer.parseInt(f[6]));
                case "Ball":
                    return new Ball(f[0], Integer.parseInt(f[1]), Double.parseDouble(f[2]), f[3], Integer.parseInt(f[4]), Double.parseDouble(f[5]), f[6]);
                case "Cube":
                    return new Cube(f[0], Integer.parseInt(f[1]), Double.parseDouble(f[2]), f[3], Integer.parseInt(f[4]), Integer.parseInt(f[5]));
                default:
                    LoggerService.warning("Невідомий тип іграшки у файлі: " + type);
                    return null;
            }
        } catch (Exception e) {
            LoggerService.error("Не вдалося прочитати рядок: " + line, e);
            System.out.println("Не вдалося правильно прочитати строку з файлу: " + line);
            return null;
        }
    }
}
