package BehavioralDesignPatterns.MediatorDP;

public class Bidder implements IBidder {
    Mediator mediator;
    String name;

    Bidder(String name) {
        this.name = name;
    }
    
    @Override
    public void setMediator(Mediator mediator) {
        this.mediator = mediator;
        mediator.addBidder(this);
    }

    @Override
    public void sendMessage(String message) {
        mediator.sendMessage("Bidder : " + message, this);
    }

    @Override
    public void receiveMessage(String message) {
        System.out.println(name + " received: " + message);
    }
}
