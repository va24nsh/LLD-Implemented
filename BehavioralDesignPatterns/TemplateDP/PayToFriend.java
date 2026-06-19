package BehavioralDesignPatterns.TemplateDP;

public class PayToFriend extends Payment {
    @Override
    void creatOrder() {
        System.out.println("Creating order for friend");
    }

    @Override
    void calculateFee() {
        System.out.println("No fee for friends.");
    }

    @Override
    void debit() {
        System.out.println("Debitting from you.");
    }

    @Override
    void credit() {
        System.out.println("Crediting to friend.");
    }
}
