package CreationalDesignPatterns.FactoryDP.FactoryMethodPattern;

public class Main {
    public static void main(String[] args) {
        CarFactory car_factory = new EconomyCarFactory();
        car_factory.orderCar();
        
        CarFactory lux_factory = new LuxuryCarFactory();
        lux_factory.orderCar();
        
        CarFactory sport_factory = new SportsCarFactory();
        sport_factory.orderCar();
        sport_factory.orderCar();
    }
}
