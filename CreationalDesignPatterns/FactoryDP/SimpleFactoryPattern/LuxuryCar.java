package CreationalDesignPatterns.FactoryDP.SimpleFactoryPattern;

public class LuxuryCar implements Car {
    @Override
    public void drive() {
        System.out.println("Driving a Luxury Car...");
    }
}
