package CreationalDesignPatterns.PrototypeDP;

public class Main {
    public static void main(String[] args) {
        Car my_car = new Car("Blue", "Mine", "This is the config");
        Car your_car = my_car.clone();
        my_car.describe();
        your_car.describe();
    }
}
