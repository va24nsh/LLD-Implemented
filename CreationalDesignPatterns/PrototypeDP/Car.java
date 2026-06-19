package CreationalDesignPatterns.PrototypeDP;

public class Car implements Prototype {
    private String color;
    private String model;
    private String config;

    Car(String color, String model, String config) {
        this.color = color;
        this.config = config;
        this.model = model;
    }


    @Override
    public Car clone() {
        return new Car(this.color, this.model, this.config);
    }

    public void describe() {
        System.out.println("Color: " + color + " model " + model + " config " + config);
    }
}
