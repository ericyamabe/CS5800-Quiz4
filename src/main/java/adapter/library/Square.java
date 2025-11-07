package adapter.library;

public class Square {
    private double paymentAmount;
    private String locationID;

    public Square(double paymentAmount, String locationID) {
        this.paymentAmount = paymentAmount;
        this.locationID = locationID;
    }

    public String sendPayment() {
        return "Square paymet sent with amount: $ " + paymentAmount + " a location ID: " + locationID;
    }
}
