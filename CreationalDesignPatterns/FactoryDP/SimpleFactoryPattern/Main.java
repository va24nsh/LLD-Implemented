package CreationalDesignPatterns.FactoryDP.SimpleFactoryPattern;

public class Main {
    public static void main(String[] args) {
        System.out.println("Making a new Economy car");
        Car eco1 = CarFactory.createCar("Economy");
        eco1.drive();
        
        System.out.println("Making a new Luxury car");
        Car lux1 = CarFactory.createCar("Luxury");
        lux1.drive();
        
        System.out.println("Making two new Sports car");
        Car sport1 = CarFactory.createCar("Sports");
        Car sport2 = CarFactory.createCar("Sports");
        sport1.drive();
        sport2.drive();
    }
}
