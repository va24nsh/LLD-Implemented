package BehavioralDesignPatterns.CommandDP;

public class StopCar implements ICommand {
    @Override
    public void execute() {
        System.out.println("Stopping the car");
    }
}
