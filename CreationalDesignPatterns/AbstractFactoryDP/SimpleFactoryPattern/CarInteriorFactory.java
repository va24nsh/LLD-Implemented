package CreationalDesignPatterns.AbstractFactoryDP.SimpleFactoryPattern;

public class CarInteriorFactory {
    public CarInterior create(String option) {
        switch(option) {
            case "Luxury":
                return new LuxuryInterior();
            case "Economy":
                return new EconomyInterior();
            default: 
                throw new IllegalArgumentException();
        }
    }
}
