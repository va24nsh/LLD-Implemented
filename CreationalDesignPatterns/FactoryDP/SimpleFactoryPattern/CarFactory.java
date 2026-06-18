package CreationalDesignPatterns.FactoryDP.SimpleFactoryPattern;

public class CarFactory {
    public static Car createCar(String option) {
        switch(option) {
            case "Economy":
                return new EconomyCar();
            case "Luxury":
                return new LuxuryCar();
            case "Sports":
                return new SportsCar();

            default:
                throw new IllegalArgumentException();
        }
    }
}
