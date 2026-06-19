package StructuralDesignPatterns.FlyweightDP;

public class Female implements NPCType {
    private final String name;
    private final int age;

    public Female(String name, int age) {
        // Intrinsic Properties of Female
        this.name = name;
        this.age = age;
        System.out.println("Creating a female npc " + name + " " + age  + " years old");
    }

    @Override
    public void display(int x, int y) {
        System.out.println("Standing at (" + x + ", " + y + ")");
    }
}
