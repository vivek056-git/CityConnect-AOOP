package hospital;

import java.util.Optional;

public interface PatientRepository {
    void save(Patient patient);
    Optional<Patient> findById(String patientId);
}
