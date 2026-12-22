package hospital;

public class BloodTest extends DiagnosticTest {
    @Override
    public double calculateCost() { return 500.0; }

    @Override
    public int getTurnaroundHours() { return 6; }
}
