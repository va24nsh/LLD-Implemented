package CreationalDesignPatterns.AbstractFactoryDP.FactoryMethodPattern;

public class EconomyCarFactory extends CarFactory {
    @Override
    CarExterior createExterior() {
        return new EconomyExterior();
    }

    @Override
    CarInterior createInterior() {
        return new EconomyInterior();
    }
}
