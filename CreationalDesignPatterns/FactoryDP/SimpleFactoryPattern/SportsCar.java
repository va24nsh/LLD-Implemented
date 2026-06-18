package CreationalDesignPatterns.FactoryDP.SimpleFactoryPattern;

public class SportsCar implements Car {
    @Override
    public void drive() {
        System.out.println("Driving a sports Car...");
    }
}
