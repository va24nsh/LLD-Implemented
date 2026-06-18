package CreationalDesignPatterns.AbstractFactoryDP.SimpleFactoryPattern;

public class EconomyExterior implements CarExterior {
    @Override
    public void decorate() {
        System.out.println("Decorated for economy.");
    }
}
