package hospital;

public class BloodLab implements SampleCollectable, ReportGeneratable {
    @Override
    public void collectSample() {
        System.out.println("Blood sample collected.");
    }

    @Override
    public String generateReport() {
        return "Blood test report generated.";
    }
}
