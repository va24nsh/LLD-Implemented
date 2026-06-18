package CreationalDesignPatterns.FactoryDP.SimpleFactoryPattern;

public class EconomyCar implements Car {
    @Override
    public void drive() {
        System.out.println("Driving an Economy Car...");
    }
}
