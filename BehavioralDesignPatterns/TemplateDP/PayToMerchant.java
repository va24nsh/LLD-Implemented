package BehavioralDesignPatterns.TemplateDP;

public class PayToMerchant extends Payment {
    @Override
    void creatOrder() {
        System.out.println("Creating official order.");
    }

    @Override
    void calculateFee() {
        System.out.println("Fee applicable and added.");
    }

    @Override
    void debit() {
        System.out.println("Debitting from you.");
    }

    @Override
    void credit() {
        System.out.println("Crediting to merhcant.");
    }
}
