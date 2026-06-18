package CreationalDesignPatterns.FactoryDP.FactoryMethodPattern;

public class EconomyCarFactory extends CarFactory {
    @Override
    protected Car createCar() {
        System.out.println("Creating econ car");
        return new EconomyCar();
    }
}
