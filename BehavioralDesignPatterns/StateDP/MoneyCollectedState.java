package BehavioralDesignPatterns.StateDP;

public class MoneyCollectedState implements State {
    VendingMachine machine;

    MoneyCollectedState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertCoin() {
        System.out.println("Coin Already inserted. Currently in MoneyCollected state.");
    }

    @Override
    public void selectProduct() {
        System.out.println("Product Selected. Moving to next phase.");
        this.machine.setState(new ProductSelectedState(this.machine));
    }

    @Override
    public void refund_or_cancel() {
        System.out.println("Processing refund/cancel. Reseting the state");
        this.machine.setState(new NoMoneyState(this.machine));
    }

    @Override
    public void dispense() {
        System.out.println("Currently in MoneyCollectedState. No product is selected to dispense.");
    }
}
