package BehavioralDesignPatterns.StrategyDP;

public class Main {
    public static void main(String[] args) {
        DriveStrategy e_ds = new EconomyDrive();
        DriveStrategy s_ds = new SportsDrive();

        Vehicle porche = new SportsCar(s_ds);
        Vehicle ferrari = new EconomyCar(e_ds);

        porche.drive();
        ferrari.drive();
    }
}
