package hospital;

public class BillingService {
    public void settleBill(double amount, PaymentMethod method) {
        if (method == null) throw new IllegalArgumentException("Payment method is required.");
        method.pay(amount);
    }
}
