package BehavioralDesignPatterns.TemplateDP;

public abstract class Payment {
    abstract void creatOrder();
    abstract void calculateFee();
    abstract void debit();
    abstract void credit();

    final void transferMoney() {
        creatOrder();
        calculateFee();
        debit();
        credit();
    }
}
