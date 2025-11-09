package command;

public class HelpCommand implements Command {
    @Override
    public void execute() {
        System.out.println("Довідка:");
        System.out.println("Програма керує іграшками в ігровій кімнаті. Оберіть пункт меню.");
    }
}
