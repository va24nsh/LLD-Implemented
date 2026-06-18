package CreationalDesignPatterns.AbstractFactoryDP.SimpleFactoryPattern;

public class CarFactoryProducer {
    // Every class's super class is 'Object'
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
