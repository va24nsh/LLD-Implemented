package BehavioralDesignPatterns.TemplateDP;

public class Main {
    public static void main(String[] args) {
        Payment friendPayment = new PayToFriend();
        friendPayment.transferMoney();

        Payment merchPayment = new PayToMerchant();
        merchPayment.transferMoney();
    }
}
