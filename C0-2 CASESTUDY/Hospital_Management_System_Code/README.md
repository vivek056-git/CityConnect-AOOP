# Hospital Management System – Case Study 5

A small Java console demonstration of the Hospital Management System design from Case Study 5.

## Requirements
- Java JDK 17 or later
- Terminal / Command Prompt

## Compile
Run these commands from the project folder:

```bash
javac -d out src/hospital/*.java
```

## Run

```bash
java -cp out hospital.HospitalManagementDemo
```

## Concepts demonstrated
- **SRP:** Patient repository, appointment scheduling, notifications and billing have separate responsibilities.
- **OCP:** BillingService works with the PaymentMethod interface. New payment implementations can be added without changing BillingService.
- **LSP:** BloodTest and MriScan are usable through the DiagnosticTest base type and provide valid cost and turnaround values.
- **ISP:** BloodLab implements sample collection and report generation; RadiologyLab implements scan performance and report generation.
- **DIP:** HospitalController depends on PatientRepository and DiagnosticService abstractions.
- **Strategy Pattern:** CashPayment, CardPayment and InsurancePayment are interchangeable payment strategies.
- **Factory Pattern:** DiagnosticFactory creates the requested diagnostic test.
- **Observer Pattern:** LabReportPublisher notifies the patient, doctor dashboard and health portal observers.

## Project structure

```text
Hospital_Management_System_Code/
├── README.md
└── src/
    └── hospital/
        ├── HospitalManagementDemo.java
        ├── HospitalController.java
        ├── Patient.java
        ├── PatientRepository.java
        ├── InMemoryPatientRepository.java
        ├── AppointmentScheduler.java
        ├── NotificationService.java
        ├── PaymentMethod.java
        ├── CashPayment.java
        ├── CardPayment.java
        ├── InsurancePayment.java
        ├── BillingService.java
        ├── SampleCollectable.java
        ├── ScanPerformable.java
        ├── ReportGeneratable.java
        ├── BloodLab.java
        ├── RadiologyLab.java
        ├── DiagnosticTest.java
        ├── BloodTest.java
        ├── MriScan.java
        ├── DiagnosticService.java
        ├── DiagnosticFactory.java
        ├── ReportObserver.java
        ├── PatientSmsObserver.java
        ├── DoctorDashboardObserver.java
        ├── GovtHealthPortalObserver.java
        └── LabReportPublisher.java
```

**Note:** This is an educational console prototype based on the supplied case-study notes. It uses in-memory data and simulated payment / notification messages; it is not a production hospital or payment system.
