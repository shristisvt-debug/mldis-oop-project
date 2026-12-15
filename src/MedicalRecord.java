import java.util.*;

// ================= ENCAPSULATION: charges and details changed only through methods =================
class MedicalRecord {
    private final int recordId;
    private String diagnosis = "-", treatment = "-", labTest = "-", testResult = "-";
    private double testCharge;
    private final Map<String, Integer> medicines = new LinkedHashMap<>();
    private double medicineCharge;
    MedicalRecord(int recordId) { this.recordId = recordId; }
    public void update(String diagnosis, String treatment) { this.diagnosis = diagnosis; this.treatment = treatment; }
    public void setTest(String test, double charge) { labTest = test; testCharge = charge; }
    public void enterTestResult(String result) { testResult = result; }
    public void addMedicine(String med, int qty, double price) { medicines.put(med, qty); medicineCharge += qty * price; }
    public String getLabTest() { return labTest; }
    public Map<String, Integer> getMedicines() { return medicines; }
    public double getTestCharge() { return testCharge; }
    public double getMedicineCharge() { return medicineCharge; }
    public String getSummary() {
        return "Record #" + recordId + " | Diagnosis: " + diagnosis + " | Treatment: " + treatment
             + " | Test: " + labTest + " | Medicines: " + medicines;
    }
}
