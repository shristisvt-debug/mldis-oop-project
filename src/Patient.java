import java.util.*;

// ================= COMPOSITION: Patient owns its MedicalRecords =================
class Patient {
    private final int patientId, age;
    private final String name, gender, contact;
    private final List<MedicalRecord> records = new ArrayList<>();
    Patient(int id, String name, int age, String gender, String contact) {
        patientId = id; this.name = name; this.age = age; this.gender = gender; this.contact = contact;
    }
    public void register() { System.out.println("Registered patient " + name + " (ID " + patientId + ", " + age + ", " + gender + ", " + contact + ")"); }
    public MedicalRecord createRecord() {                // record is created inside Patient
        MedicalRecord r = new MedicalRecord(patientId * 10 + records.size() + 1);
        records.add(r);
        return r;
    }
    public List<MedicalRecord> getRecords() { return Collections.unmodifiableList(records); }
    public String getName() { return name; }
}
