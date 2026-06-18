package CreationalDesignPatterns.AbstractFactoryDP.FactoryMethodPattern;

public class LuxuryCarFactory extends CarFactory {
    @Override
    CarExterior createExterior() {
        return new LuxuryExterior();
    }

    @Override
    CarInterior createInterior() {
        return new LuxuryInterior();
    }
}
