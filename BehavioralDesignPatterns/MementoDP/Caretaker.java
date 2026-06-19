package BehavioralDesignPatterns.MementoDP;

import java.util.Stack;

public class Caretaker {
    private Stack<EditorMemento> mementos = new Stack<>();

    public void save(EditorMemento memento) {
        mementos.add(memento);
    }

    public EditorMemento undo() {
        return mementos.pop();
    }
}
