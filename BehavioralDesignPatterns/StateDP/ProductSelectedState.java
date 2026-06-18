package BehavioralDesignPatterns.StateDP;

public class ProductSelectedState implements State {
    VendingMachine machine;

    ProductSelectedState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void insertCoin() {
        System.out.println("Coin Already inserted. Currently in product selection state.");
    }

    @Override
    public void selectProduct() {
        System.out.println("Cannot select product. Machine in ProductSelected State.");
    }

    @Override
    public void refund_or_cancel() {
        System.out.println("Processing refund/cancel. Reverting to NoCoinState.");
        this.machine.setState(new NoMoneyState(this.machine));
    }

    @Override
    public void dispense() {
        System.out.println("Dispensing selected product. Moving back to NoCoinState. Please collect your things and leave.");
        this.machine.setState(new NoMoneyState(this.machine));
    }
}
