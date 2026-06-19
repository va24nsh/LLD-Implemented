package StructuralDesignPatterns.FlyweightDP;

public class Main {

    public static void main(String[] args) {
        // Make a male and a female
        NPCType male = NPCFactory.getNPC("Vansh");
        NPCType female = NPCFactory.getNPC("Vanshika");
        
        NPC first = new NPC(0, 1, female);
        NPC second = new NPC(0, 2, female);
        NPC third = new NPC(1, 1, male);
        NPC fourth = new NPC(2, 1, male);


        first.display();
        second.display();
        third.display();
        fourth.display();
    }

}
