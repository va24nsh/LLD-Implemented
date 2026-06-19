package BehavioralDesignPatterns.CommandDP;

public class StartCar implements ICommand  {
    @Override
    public void execute() {
        System.out.println("Starting the car");;
    }
}
