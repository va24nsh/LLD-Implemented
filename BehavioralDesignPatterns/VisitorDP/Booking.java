package BehavioralDesignPatterns.VisitorDP;

public class Booking implements IVisitor {
    @Override
    public void visit(IRoom room) {
        System.out.println(room.getName() + " Visited the booking operation.");
    }
}
