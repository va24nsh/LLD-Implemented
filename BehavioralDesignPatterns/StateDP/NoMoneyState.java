package BehavioralDesignPatterns.StateDP;

public class NoMoneyState implements State {
    VendingMachine machine;

    NoMoneyState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertCoin() {
        System.out.println("Coin inserted");
        this.machine.setState(new MoneyCollectedState(this.machine));
    }

    @Override
    public void selectProduct() {
        System.out.println("Cannot select product. Machine in NoCoinState.");
    }

    @Override
    public void refund_or_cancel() {
        System.out.println("Currently in NoCoinState. Nothing to refund");
    }

    @Override
    public void dispense() {
        System.out.println("Currently in NoCoinState. Nothing to dispense.");
    }
}
