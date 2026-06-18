package CreationalDesignPatterns.AbstractFactoryDP.FactoryMethodPattern;

public interface CarFactory {

    CarInterior createInterior();
    CarExterior createExterior();

    public void produceVehicle() {
        CarInterior interior = createInterior();
        CarExterior exterior = createExterior();
    }
}