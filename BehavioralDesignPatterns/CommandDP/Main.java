package BehavioralDesignPatterns.CommandDP;

public class Main {
    public static void main(String[] args) {
        SmartCarApp app = new SmartCarApp();

        app.setCommand(new StartCar());
        app.pressButton();

        app.setCommand(new StopCar());
        app.pressButton();
    }
}
