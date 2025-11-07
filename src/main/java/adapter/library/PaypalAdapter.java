package adapter.library;

public class PaypalAdapter implements PaymentGateway {
    private Paypal paypal;

    public PaypalAdapter(Paypal paypal) {
        this.paypal = paypal;
    }

    public String processPayment() {
        return this.paypal.sendPayment();
    }
}
