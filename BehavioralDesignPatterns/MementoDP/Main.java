package BehavioralDesignPatterns.MementoDP;

public class Main {
    public static void main(String[] args) {
        Editor editor = new Editor();
        Caretaker caretaker = new Caretaker();

        editor.write("Vansh is learning System Design.");
        caretaker.save(editor.save());
        
        editor.write("Vansh is learning LLD.");
        caretaker.save(editor.save());
        
        editor.write("Vansh is learning Behavioral Design Patterns.");
        
        System.out.println(editor.getContent());
        
        editor.restore(caretaker.undo());
        
        System.out.println(editor.getContent());
        
        editor.write("Vansh is learning Memento Design Pattern.");
        System.out.println(editor.getContent());
    }
}
