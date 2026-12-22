package hospital;

public class CardPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
        System.out.println("Card payment processed: Rs. " + amount);
    }
}
