package hospital;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class AppointmentScheduler {
    private final Map<String, LocalDate> appointments = new HashMap<>();

    public void schedule(String patientId, LocalDate date) {
        if (patientId == null || patientId.isBlank() || date == null) {
            throw new IllegalArgumentException("Patient ID and appointment date are required.");
        }
        appointments.put(patientId, date);
        System.out.println("Appointment scheduled for " + patientId + " on " + date);
    }
}
