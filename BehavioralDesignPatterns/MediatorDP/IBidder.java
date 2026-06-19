package BehavioralDesignPatterns.MediatorDP;

public interface IBidder {
    public void setMediator(Mediator mediator);
    public void sendMessage(String message);
    public void receiveMessage(String message);
}
