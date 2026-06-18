package CreationalDesignPatterns.FactoryDP.FactoryMethodPattern;

public class Main {
    public static void main(String[] args) {
        CarFactory car_factory = new EconomyCarFactory();
        car_factory.orderCar().drive();
        
        CarFactory lux_factory = new LuxuryCarFactory();
        lux_factory.orderCar().drive();
        
        CarFactory sport_factory = new SportsCarFactory();
        sport_factory.orderCar().drive();
        sport_factory.orderCar().drive();
    }
}
