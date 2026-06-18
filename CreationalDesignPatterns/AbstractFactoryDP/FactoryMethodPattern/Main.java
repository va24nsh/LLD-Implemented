package CreationalDesignPatterns.AbstractFactoryDP.FactoryMethodPattern;

public class Main {
    public static void main(String[] args) {
        CarFactory eco_car_factory = CarFactoryProducer.getFactory("Economy");
        CarFactory lux_car_factory = CarFactoryProducer.getFactory("Luxury");

        System.out.println("Building economy...");
        eco_car_factory.produceVehicle();
        System.out.println("Building luxxury...");
        lux_car_factory.produceVehicle();
    }
}
