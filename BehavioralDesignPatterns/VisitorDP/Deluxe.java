package BehavioralDesignPatterns.VisitorDP;

public class Deluxe implements IRoom {
    public final String name = "Deluxe ROOM.";

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void accept(IVisitor visitor) {
        visitor.visit(this);
    }
}
