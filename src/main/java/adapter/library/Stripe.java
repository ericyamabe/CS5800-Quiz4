package adapter.library;

public class Stripe implements PaymentGateway {
    private String cardholderName;
    private String cardNumber;
    private String expirationDate;
    private double paymentAmount;

    public Stripe(double amount, String cardholderName, String cardNumber, String expirationDate) {
        this.paymentAmount = amount;
        this.cardholderName = cardholderName;
        this.cardNumber = cardNumber;
        this.expirationDate = expirationDate;
    }

    public String processPayment() {
        return "Processed payment through Strip using Cardholder Name: " + this.cardholderName
            + ", Card Number: " + this.cardNumber
            + ", Expiration Date: " + this.expirationDate
            + " in the amount of $" + paymentAmount;
    }
}
