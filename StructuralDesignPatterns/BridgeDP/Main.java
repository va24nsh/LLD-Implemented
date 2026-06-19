package StructuralDesignPatterns.BridgeDP;

public class Main {
    public static void main(String[] args) {
        BreathingProcess water = new Water();
        Living fish = new Fish(water);

        fish.breatheP();
    }
}
