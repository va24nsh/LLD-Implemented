package StructuralDesignPatterns.BridgeDP;

public class Fish extends Living {
    public Fish(BreathingProcess bp) {
        super(bp);
    }

    @Override
    public void breatheP() {
        bp.breathe();
    }
}
