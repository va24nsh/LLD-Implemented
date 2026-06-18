package CreationalDesignPatterns.AbstractFactoryDP.SimpleFactoryPattern;

public class Main {
    public static void main(String[] args) {
        // Type cast to narrow the type from Object to a particular factory class
        CarInteriorFactory intFactory = (CarInteriorFactory)CarFactoryProducer.getFactory("Interior");
        CarExteriorFactory extFactory = (CarExteriorFactory)CarFactoryProducer.getFactory("Exterior");

        System.out.println("Creating an Economy exterior...");
        extFactory.create("Economy").decorate();
        System.out.println("Creating an Luxury interior...");
        intFactory.create("Luxury").design();
    }
}
