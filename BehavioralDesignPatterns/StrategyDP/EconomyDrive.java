package BehavioralDesignPatterns.StrategyDP;

public class EconomyDrive implements DriveStrategy {
    @Override
    public void drive() {
        System.out.println("Economy Drive Activated.");
    }
}
