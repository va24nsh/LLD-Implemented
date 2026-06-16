package StructuralDesignPatterns.DecoratorDP;

public class Main {
    public static void main(String[] args) {
        // Simple base feature
        BaseFeature bf = new ConcreteBaseFeature();
        System.out.println("Price for simple base feature: " + bf.getPrice());
        
        // Base feature with enhancement 1
        BaseFeature e1_bf = new Enhancement1(new ConcreteBaseFeature());
        System.out.println("Price for simple base feature with enhancement 1: " + e1_bf.getPrice());
        
        // Base feature with enhancement 2
        BaseFeature e2_bf = new Enhancement2(new ConcreteBaseFeature());
        System.out.println("Price for simple base feature with enhancement 2: " + e2_bf.getPrice());
        
        // Base feature with enhancements 2 over enhancement 1
        BaseFeature e2_e1_bf = new Enhancement2(new Enhancement1(bf));
        System.out.println("Price for simple base feature with enhancement 2 over enhancement 1: " + e2_e1_bf.getPrice());
    }
}
