package StructuralDesignPatterns.CompositeDP;

public class File implements FileSystem {
    String name;

    File(String name) {
        this.name = name;
    }

    @Override
    public void ls(int level) {
        for(int i = 1; i < level; i++) {
            System.out.print(" |- ");
        }
        System.out.print(name);
        System.out.println();
    }
}
