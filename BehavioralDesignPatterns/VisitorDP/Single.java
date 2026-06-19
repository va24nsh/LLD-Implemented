package BehavioralDesignPatterns.VisitorDP;

public class Single implements IRoom {
    private final String name = "Single ROOM";
    
    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void accept(IVisitor visitor) {
        visitor.visit(this);
    }
}
