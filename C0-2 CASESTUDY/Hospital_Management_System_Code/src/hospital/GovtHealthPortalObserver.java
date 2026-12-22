package hospital;

public class GovtHealthPortalObserver implements ReportObserver {
    @Override
    public void update(String report) {
        System.out.println("[Health portal] Report notification sent.");
    }
}
