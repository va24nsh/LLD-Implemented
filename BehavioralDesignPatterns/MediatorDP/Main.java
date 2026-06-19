package BehavioralDesignPatterns.MediatorDP;

public class Main {
    public static void main(String[] args) {
        Mediator auction = new Auction();

        IBidder bidder1 = new Bidder("Bidder 1");
        bidder1.setMediator(auction);
        IBidder bidder2 = new Bidder("Bidder 2");
        bidder2.setMediator(auction);
        IBidder bidder3 = new Bidder("Bidder 3");
        bidder3.setMediator(auction);

        bidder1.sendMessage("Hello people I am bidder 1.");
        bidder2.sendMessage("Okay Bidder 1 shut up and show me what you got.");
        bidder1.sendMessage("I am BATMAN!");
        bidder2.sendMessage("...");
    }
}
