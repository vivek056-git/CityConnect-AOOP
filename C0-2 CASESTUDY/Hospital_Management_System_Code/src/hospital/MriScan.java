package hospital;

public class MriScan extends DiagnosticTest {
    @Override
    public double calculateCost() { return 4500.0; }

    @Override
    public int getTurnaroundHours() { return 24; }
}
