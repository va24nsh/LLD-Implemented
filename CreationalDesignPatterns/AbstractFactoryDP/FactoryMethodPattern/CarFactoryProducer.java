package CreationalDesignPatterns.AbstractFactoryDP.FactoryMethodPattern;

public class CarFactoryProducer {
    public static CarFactory getFactory(String option) {
        switch(option) {
            case "Economy":
                return new EconomyCarFactory();
            case "Luxury":
                return new LuxuryCarFactory();
            default:
                throw new IllegalArgumentException();
        }
    } 
}
