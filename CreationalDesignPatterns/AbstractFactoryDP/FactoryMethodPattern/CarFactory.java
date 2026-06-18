package CreationalDesignPatterns.AbstractFactoryDP.FactoryMethodPattern;

public abstract class CarFactory {

    abstract CarInterior createInterior();
    abstract CarExterior createExterior();

    public void produceVehicle() {
        CarInterior interior = createInterior();
        CarExterior exterior = createExterior();

        interior.design();
        exterior.decorate();
    }
}