package hospital;

// LSP: every diagnostic test provides valid cost and turnaround information.
public abstract class DiagnosticTest {
    public abstract double calculateCost();
    public abstract int getTurnaroundHours();
}
