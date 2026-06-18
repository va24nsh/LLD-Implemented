package StructuralDesignPatterns.CompositeDP;

import java.util.ArrayList;
import java.util.List;

public class Directory implements FileSystem {
    String name;
    List<FileSystem> fs;

    Directory(String name) {
        this.name = name;
        fs = new ArrayList<>();
    }

    public void addFile(FileSystem file) {
        fs.add(file);
    }

    public void removeFile(FileSystem file) {
        fs.remove(file);
    }

    @Override
    public void ls(int level) {
        for (int i = 1; i < level; i++) {
            System.out.print(" |- ");
        }
        System.out.println(name);

        for(FileSystem iter: fs) {
            iter.ls(level+1);
        }
    }
}
