package StructuralDesignPatterns.FlyweightDP;

public class Male implements NPCType {
    private final String name;
    private final int age;

    Male(String name, int age) {
        // Intrinsic Properties of Male
        this.name = name;
        this.age = age;
        System.out.println("Creating a male npc: " + name + " " + age + " years old");
    }
    
    @Override
    public void display(int x, int y) {
        System.out.println("Standing at (" + x + ", " + y + ")");
    }
}
