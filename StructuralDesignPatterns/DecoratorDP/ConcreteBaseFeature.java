package StructuralDesignPatterns.DecoratorDP;

public class ConcreteBaseFeature implements BaseFeature {
    @Override
    public void getDescription() {
        System.out.println("This is the base feature 1.");
    }

    @Override
    public double getPrice() {
        System.out.println("Base feature 1 comes with a price of $99.99");
        return 99.99;
    }
}
