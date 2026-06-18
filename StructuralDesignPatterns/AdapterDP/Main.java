package StructuralDesignPatterns.AdapterDP;

public class Main {
    public static void main(String[] args) {
        PaymentGateway adapter = new PaymentAdapter();
        adapter.pay(23.987);
    }
}
