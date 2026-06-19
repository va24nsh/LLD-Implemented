package StructuralDesignPatterns.BridgeDP;

public abstract class Living {
    BreathingProcess bp;
    public Living(BreathingProcess bp) {
        this.bp = bp;
    }
    abstract void breatheP();
}
