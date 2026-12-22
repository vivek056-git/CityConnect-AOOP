package hospital;

import java.time.LocalDate;

// High-level controller depends on abstractions (DIP), not concrete lab/payment classes.
public class HospitalController {
    private final PatientRepository patientRepository;
    private final DiagnosticService diagnosticService;
    private final BillingService billingService;
    private final AppointmentScheduler appointmentScheduler;
    private final NotificationService notificationService;

    public HospitalController(PatientRepository patientRepository,
                              DiagnosticService diagnosticService,
                              BillingService billingService,
                              AppointmentScheduler appointmentScheduler,
                              NotificationService notificationService) {
        this.patientRepository = patientRepository;
        this.diagnosticService = diagnosticService;
        this.billingService = billingService;
        this.appointmentScheduler = appointmentScheduler;
        this.notificationService = notificationService;
    }

    public void registerPatient(Patient patient) {
        patientRepository.save(patient);
        notificationService.send("Patient registered: " + patient.getName());
    }

    public void bookAppointment(String patientId, LocalDate date) {
        if (patientRepository.findById(patientId).isEmpty()) {
            throw new IllegalArgumentException("Patient is not registered.");
        }
        appointmentScheduler.schedule(patientId, date);
    }

    public void orderDiagnosticTest(String testType, PaymentMethod paymentMethod) {
        DiagnosticTest test = diagnosticService.createTest(testType);
        System.out.println("Test cost: Rs. " + test.calculateCost());
        System.out.println("Expected turnaround: " + test.getTurnaroundHours() + " hours");
        billingService.settleBill(test.calculateCost(), paymentMethod);
    }
}
