package CreationalDesignPatterns.FactoryDP.FactoryMethodPattern;

public abstract class CarFactory {
    public Car orderCar() {
        Car car = createCar();

        System.out.println("Ordering your car...");

        return car;
    }
    protected abstract Car createCar();
}