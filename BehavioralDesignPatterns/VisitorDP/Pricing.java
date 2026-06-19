package BehavioralDesignPatterns.VisitorDP;

public class Pricing implements IVisitor {
    @Override
    public void visit(IRoom room) {
        System.out.println(room.getName() + " Visited the pricing operation.");
    }
}
