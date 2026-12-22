package hospital;

// Factory: centralizes diagnostic-test creation.
public class DiagnosticFactory implements DiagnosticService {
    @Override
    public DiagnosticTest createTest(String testType) {
        if (testType == null) throw new IllegalArgumentException("Test type is required.");

        switch (testType.toUpperCase()) {
            case "BLOOD":
                return new BloodTest();
            case "MRI":
                return new MriScan();
            default:
                throw new IllegalArgumentException("Unknown diagnostic test: " + testType);
        }
    }
}
