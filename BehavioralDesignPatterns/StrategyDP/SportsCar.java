package BehavioralDesignPatterns.StrategyDP;

public class SportsCar extends Vehicle {
    SportsCar(DriveStrategy ds) {
        super(ds);
    }
}
