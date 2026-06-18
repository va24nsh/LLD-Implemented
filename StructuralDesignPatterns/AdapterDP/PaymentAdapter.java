package StructuralDesignPatterns.AdapterDP;

public class PaymentAdapter implements PaymentGateway {
    PaymentProvider provider;

    PaymentAdapter() {
        this.provider = new PaymentProvider();
    }
    
    @Override
    public void pay(double amount) {
        int number = (int)amount;
        int decimal = (int)((amount - number) * 100);
        provider.initiatePaymentRequest(number, decimal);
    }
}
