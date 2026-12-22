package hospital;

public class PatientSmsObserver implements ReportObserver {
    @Override
    public void update(String report) {
        System.out.println("[SMS to patient] " + report);
    }
}
