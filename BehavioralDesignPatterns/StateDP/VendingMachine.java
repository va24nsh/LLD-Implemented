package BehavioralDesignPatterns.StateDP;

public class VendingMachine {
    State state;
    
    VendingMachine() {
        this.state = new NoMoneyState(this);
    }

    public State getState() {
        return this.state;
    }

    public void setState(State state) {
        this.state = state;
    }

    public void insertCoin() {
        this.state.insertCoin();
    }

    public void selectProduct() {
        this.state.selectProduct();
    }

    public void refund_or_cancel() {
        this.state.refund_or_cancel();
    }

    public void dispense() {
        this.state.dispense();
    }
}
