package hospital;

import java.util.ArrayList;
import java.util.List;

// Observer subject: notifies listeners when a report is published.
public class LabReportPublisher {
    private final List<ReportObserver> observers = new ArrayList<>();

    public void addObserver(ReportObserver observer) {
        if (observer == null) throw new IllegalArgumentException("Observer cannot be null.");
        observers.add(observer);
    }

    public void publish(String report) {
        System.out.println("Publishing lab report...");
        for (ReportObserver observer : observers) {
            observer.update(report);
        }
    }
}
