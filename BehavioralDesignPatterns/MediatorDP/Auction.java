package BehavioralDesignPatterns.MediatorDP;

import java.util.ArrayList;
import java.util.List;

public class Auction implements Mediator {
    private List<IBidder> bidders = new ArrayList<>();

    @Override
    public void addBidder(IBidder bidder) {
        bidders.add(bidder);
    }

    @Override
    public void sendMessage(String message, IBidder sender) {
        for(IBidder bidder: bidders) {
            if(bidder != sender) {
                bidder.receiveMessage(message);
            }
        }
    }
}
