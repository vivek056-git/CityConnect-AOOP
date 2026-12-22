package hospital;

// Strategy interface: every payment method follows the same contract.
public interface PaymentMethod {
    void pay(double amount);
}
