package StructuralDesignPatterns.FlyweightDP;

public class NPC {
    private int x, y;
    private NPCType npctype;

    NPC(int x, int y, NPCType npctype) {
        // Extrinsic Properties
        this.x = x;
        this.y = y;
        this.npctype = npctype;
    }

    public void display() {
        npctype.display(x, y);
    }
}
