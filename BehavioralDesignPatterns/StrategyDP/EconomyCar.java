package BehavioralDesignPatterns.StrategyDP;

public class EconomyCar extends Vehicle {
    EconomyCar(DriveStrategy ds) {
        super(ds);
    }
}
