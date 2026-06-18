package CreationalDesignPatterns.AbstractFactoryDP.SimpleFactoryPattern;

public class LuxuryExterior implements CarExterior {
    @Override
    public void decorate() {
        System.out.println("Decorated for luxury.");
    }
}
