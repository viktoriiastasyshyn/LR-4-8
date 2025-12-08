package command;

import main.LoggerService;

public class ExitCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Вихід з програми...");
        LoggerService.info("Програма завершена користувачем.");
        System.exit(0);
    }
}
