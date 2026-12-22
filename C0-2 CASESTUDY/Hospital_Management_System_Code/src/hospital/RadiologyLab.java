package hospital;

public class RadiologyLab implements ScanPerformable, ReportGeneratable {
    @Override
    public void performScan() {
        System.out.println("Radiology scan performed.");
    }

    @Override
    public String generateReport() {
        return "Radiology scan report generated.";
    }
}
