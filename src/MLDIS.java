public class MLDIS {
    public static void main(String[] args) {
        // ---- OBJECT CREATION: objects of the subclasses of User ----
        Administrator admin = new Administrator(1, "Anita Roy", "anita", "admin123", 10, 5);
        Doctor doctor = new Doctor(2, "Dr. A. Mukherjee", "arun", "doc123", "General Medicine", 101);
        LabTechnician tech = new LabTechnician(3, "Sumit Paul", "sumit", "lab123", "Pathology", "Morning");
        Pharmacist pharmacist = new Pharmacist(4, "Ritu Das", "ritu", "ph123", 2);
        pharmacist.addStock("Paracetamol 500mg", 120);
        pharmacist.addStock("Amoxicillin 250mg", 60);

        // ---- ENCAPSULATION: password is private, it is checked only through login() ----
        System.out.println("== Login ==");
        System.out.println(doctor.getName() + " login: " + (doctor.login("arun", "doc123") ? "success" : "failed"));
        System.out.println(tech.getName() + " login with wrong password: " + (tech.login("sumit", "xyz") ? "success" : "failed"));

        System.out.println("\n== performDuty() on every User (polymorphism) ==");
        // ---- POLYMORPHISM (overriding) + INHERITANCE: User references hold the subclass objects ----
        User[] staff = { admin, doctor, tech, pharmacist };
        for (User u : staff)
            System.out.println(u.getRole() + ": " + u.performDuty());

        // ---- COMPOSITION: the MedicalRecord is created inside the Patient ----
        System.out.println("\n== Registration ==");
        Patient patient = new Patient(501, "Rahul Sen", 34, "Male", "9830012345");
        patient.register();
        MedicalRecord record = patient.createRecord();

        // ---- INTERACTION: Doctor -> MedicalRecord ----
        System.out.println("\n== Doctor ==");
        doctor.recordDiagnosis(record, "Viral fever", "Rest and plenty of fluids");
        doctor.prescribeTest(record, "Routine Blood", 350);
        doctor.prescribeMedicine(record, "Paracetamol 500mg", 20, 2.5);
        doctor.prescribeMedicine(record, "Amoxicillin 250mg", 15, 8.0);
        System.out.println(doctor.viewRecord(record));

        // ---- INTERACTION: LabTechnician -> MedicalRecord ----
        System.out.println("\n== Laboratory ==");
        tech.enterTestResult(record, "Hb 13.5 g/dl, WBC normal");

        // ---- INTERACTION: Pharmacist -> MedicalRecord ----
        System.out.println("\n== Pharmacy ==");
        pharmacist.issueMedicines(record);

        // ---- DEPENDENCY: Bill uses the MedicalRecord; POLYMORPHISM (overloading) of print() ----
        System.out.println("\n== Billing ==");
        Bill bill = new Bill(1001, patient, record, admin.getDiscountRate(), admin.getTaxRate());
        bill.print();
        System.out.println();
        bill.print(true);
        System.out.println("\nRecords of " + patient.getName() + ": " + patient.getRecords().size());
    }
}
