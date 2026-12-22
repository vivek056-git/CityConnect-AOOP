package hospital;

import java.time.LocalDate;

public class HospitalManagementDemo {
    public static void main(String[] args) {
        PatientRepository repository = new InMemoryPatientRepository();
        DiagnosticService diagnosticService = new DiagnosticFactory();

        HospitalController hospital = new HospitalController(
                repository,
                diagnosticService,
                new BillingService(),
                new AppointmentScheduler(),
                new NotificationService()
        );

        // SRP: registration, appointment, billing and notification are separate responsibilities.
        Patient patient = new Patient("P101", "Rahul");
        hospital.registerPatient(patient);
        hospital.bookAppointment(patient.getPatientId(), LocalDate.now().plusDays(1));

        // OCP + Strategy: select a payment implementation without changing BillingService.
        hospital.orderDiagnosticTest("BLOOD", new InsurancePayment());

        // ISP: each lab implements only the capabilities it needs.
        BloodLab bloodLab = new BloodLab();
        bloodLab.collectSample();
        String report = bloodLab.generateReport();

        // Observer: all registered observers are notified when the report is published.
        LabReportPublisher publisher = new LabReportPublisher();
        publisher.addObserver(new PatientSmsObserver());
        publisher.addObserver(new DoctorDashboardObserver());
        publisher.addObserver(new GovtHealthPortalObserver());
        publisher.publish(report);

        // LSP: either diagnostic subtype can be used through DiagnosticTest.
        DiagnosticTest mri = new MriScan();
        System.out.println("MRI cost: Rs. " + mri.calculateCost());
        System.out.println("MRI turnaround: " + mri.getTurnaroundHours() + " hours");
    }
}
