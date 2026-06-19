package StructuralDesignPatterns.BridgeDP;

public class Water implements BreathingProcess {
    @Override
    public void breathe() {
        System.out.println("Breathing through GILLS.");
    }
}
