package BehavioralDesignPatterns.MediatorDP;

public interface Mediator {
    public void sendMessage(String message, IBidder bidder);
    public void addBidder(IBidder bidder);
}
