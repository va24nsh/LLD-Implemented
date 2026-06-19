package BehavioralDesignPatterns.MementoDP;

public class EditorMemento {
    private String content;

    EditorMemento(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }
}
