package hospital;

public class CashPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        validate(amount);
        System.out.println("Cash payment received: Rs. " + amount);
    }

    private void validate(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
    }
}
