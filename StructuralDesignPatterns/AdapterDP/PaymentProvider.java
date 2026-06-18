package StructuralDesignPatterns.AdapterDP;

public class PaymentProvider {
    public void initiatePaymentRequest(int number, int decimal) {
        System.out.println("Amount paid " + number + "." + decimal);
    }
}
