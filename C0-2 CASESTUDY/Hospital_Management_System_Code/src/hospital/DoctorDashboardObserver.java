package hospital;

public class DoctorDashboardObserver implements ReportObserver {
    @Override
    public void update(String report) {
        System.out.println("[Doctor dashboard] New report: " + report);
    }
}
