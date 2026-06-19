package BehavioralDesignPatterns.CommandDP;

public class SmartCarApp {
    ICommand command;

    public void setCommand(ICommand command) {
        this.command = command;
    }

    public void pressButton() {
        command.execute();
    }
}
