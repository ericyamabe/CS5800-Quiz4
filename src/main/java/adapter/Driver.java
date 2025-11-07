package adapter;

import adapter.library.*;

public class Driver {
    public static void main(String[] args) {
        double amount = 50.00;
        String userEmail = "someone@gmail.com";
        String cardholderName = "Someone McPerson";
        String cardNumber = "1234567890";
        String expirationDate = "12/29";
        String locationID = "ABCD123";

        Paypal paypal = new Paypal(amount, userEmail);
        PaymentGateway paypalAdapter = new PaypalAdapter(paypal);
        printGatewayResponse(paypalAdapter);

        PaymentGateway stripe = new Stripe(amount, cardholderName, cardNumber, expirationDate);
        printGatewayResponse(stripe);

        Square square = new Square(amount, locationID);
        PaymentGateway SquareAdapter = new SquareAdapter(square);
        printGatewayResponse(SquareAdapter);

    }

    public static void printGatewayResponse(PaymentGateway paymentGateway) {
        String response = paymentGateway.processPayment();
        System.out.println(response);
    }
}
