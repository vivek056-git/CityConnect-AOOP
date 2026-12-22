package hospital;

public class InsurancePayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
        System.out.println("Insurance claim submitted: Rs. " + amount);
    }
}
