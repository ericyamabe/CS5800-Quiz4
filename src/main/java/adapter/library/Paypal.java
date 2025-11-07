package adapter.library;

public class Paypal {
    private double paymentAmount;
    private String userEmail;

    public Paypal(double amount, String userEmail) {
        this.paymentAmount = amount;
        this.userEmail = userEmail;
    }

    public String sendPayment() {
        return "Processed payment through Paypal with email: " + userEmail + " in the amount of $" + paymentAmount;
    }
}
