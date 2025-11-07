package adapter.library;

public class SquareAdapter implements PaymentGateway {
    private Square square;

    public SquareAdapter(Square square) {
        this.square = square;
    }

    public String processPayment() {
        return this.square.sendPayment();
    }
}
