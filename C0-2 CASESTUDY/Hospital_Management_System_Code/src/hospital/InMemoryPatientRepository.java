package hospital;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryPatientRepository implements PatientRepository {
    private final Map<String, Patient> patients = new HashMap<>();

    @Override
    public void save(Patient patient) {
        patients.put(patient.getPatientId(), patient);
    }

    @Override
    public Optional<Patient> findById(String patientId) {
        return Optional.ofNullable(patients.get(patientId));
    }
}
