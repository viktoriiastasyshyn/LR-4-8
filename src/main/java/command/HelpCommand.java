package command;

import main.LoggerService;

public class HelpCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Довідка:");
        System.out.println("Програма керує іграшками в ігровій кімнаті.");
        System.out.println("Пункти меню дозволяють додавати, видаляти, редагувати, сортувати,");
        System.out.println("шукати іграшки за діапазоном цін, зберігати/завантажувати у файл.");
        LoggerService.info("Виведено допомогу (help)");
    }
}
