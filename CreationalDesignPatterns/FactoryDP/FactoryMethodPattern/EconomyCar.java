package CreationalDesignPatterns.FactoryDP.FactoryMethodPattern;

public class EconomyCar implements Car {
    @Override
    public void drive() {
        System.out.println("Driving an Economy car");
    }
}
