package CreationalDesignPatterns.FactoryDP.FactoryMethodPattern;

public class LuxuryCarFactory extends CarFactory {
    @Override
    protected Car createCar() {
        System.out.println("Creating luxury car");
        return new LuxuryCar();
    }
}
