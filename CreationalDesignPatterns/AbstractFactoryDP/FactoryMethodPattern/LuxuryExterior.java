package CreationalDesignPatterns.AbstractFactoryDP.FactoryMethodPattern;

public class LuxuryExterior implements CarExterior {
    @Override
    public void decorate() {
        System.out.println("Decorated Luxury Exterior.");
    }
}
