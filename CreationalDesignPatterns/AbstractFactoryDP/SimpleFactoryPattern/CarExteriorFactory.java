package CreationalDesignPatterns.AbstractFactoryDP.SimpleFactoryPattern;

public class CarExteriorFactory {
    public CarExterior create(String option) {
        switch(option) {
            case "Luxury":
                return new LuxuryExterior();
            case "Economy":
                return new EconomyExterior();
            default:
                throw new IllegalArgumentException();
        }
    }
}
