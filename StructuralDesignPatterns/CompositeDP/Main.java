package StructuralDesignPatterns.CompositeDP;

public class Main {
    public static void main(String[] args) {
        Directory dir_1 = new Directory("Dir 1");
        Directory dir_2 = new Directory("Dir 2");
        Directory dir_3 = new Directory("Dir 3");
        File file_1 = new File("File 1");
        File file_2 = new File("File 2");
        File file_3 = new File("File 3");
        File file_4 = new File("File 4");
        File file_5 = new File("File 5");
        File file_6 = new File("File 6");
        File file_7 = new File("File 7");

        dir_1.addFile(file_1);
        dir_1.addFile(file_2);
        dir_1.addFile(dir_2);
        dir_2.addFile(file_3);
        dir_2.addFile(file_4);
        dir_2.addFile(file_5);
        dir_2.addFile(dir_3);
        dir_3.addFile(file_6);
        dir_1.addFile(file_7);

        dir_1.ls(1);
    }
}
