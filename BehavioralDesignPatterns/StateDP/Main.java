package BehavioralDesignPatterns.StateDP;

public class Main {
    public static void main(String[] args) {
        VendingMachine machine = new VendingMachine();

        machine.insertCoin();
        machine.insertCoin();

        machine.selectProduct();
        
        machine.refund_or_cancel();

        machine.insertCoin();

        machine.selectProduct();
        machine.selectProduct();

        machine.dispense();

        machine.refund_or_cancel();
    }
}
