package CreationalDesignPatterns.FactoryDP.FactoryMethodPattern;

public class SportsCar implements Car {
    @Override
    public void drive() {
        System.out.println("Driving a Sports car");
    }
}
