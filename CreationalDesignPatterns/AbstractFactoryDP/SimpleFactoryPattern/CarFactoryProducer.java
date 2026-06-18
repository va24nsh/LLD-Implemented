package CreationalDesignPatterns.AbstractFactoryDP.SimpleFactoryPattern;

public class CarFactoryProducer {
    // Every class's super class is 'Object'
    // Un-safe in production use a generic or different methods to create differnt factories
    public static Object getFactory(String option) {
        switch(option) {
            case "Interior":
                return new CarInteriorFactory();
            case "Exterior":
                return new CarExteriorFactory();
            default:
                throw new IllegalArgumentException();
        }
    }
}
