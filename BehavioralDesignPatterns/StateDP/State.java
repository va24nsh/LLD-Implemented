package BehavioralDesignPatterns.StateDP;

public interface State {
    public void insertCoin();
    public void selectProduct();
    public void refund_or_cancel();
    public void dispense();
}
