package CreationalDesignPatterns.AbstractFactoryDP.FactoryMethodPattern;

public class EconomyExterior implements CarExterior {
    @Override
    public void decorate() {
        System.out.println("Decorating economic exterior");
    }
}
