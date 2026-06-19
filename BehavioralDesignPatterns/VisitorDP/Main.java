package BehavioralDesignPatterns.VisitorDP;

public class Main {
    public static void main(String[] args) {
        IRoom room_single = new Single();
        IRoom room_deluxe = new Deluxe();

        IVisitor pricing = new Pricing();
        IVisitor booking = new Booking();

        room_single.accept(booking);
        room_single.accept(pricing);

        room_deluxe.accept(booking);
    }
}
