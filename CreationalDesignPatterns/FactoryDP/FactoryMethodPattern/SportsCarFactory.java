package CreationalDesignPatterns.FactoryDP.FactoryMethodPattern;

public class SportsCarFactory extends CarFactory {
    @Override
    protected Car createCar() {
        System.out.println("Creating sports car");
        return new SportsCar();
    }
}
