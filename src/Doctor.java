// ================= INHERITANCE: Doctor extends User =================
class Doctor extends User {
    private final String specialization;
    private final int roomNo;
    Doctor(int id, String n, String u, String p, String specialization, int roomNo) {
        super(id, n, u, p, "Doctor"); this.specialization = specialization; this.roomNo = roomNo;
    }
    public String viewRecord(MedicalRecord r) { return r.getSummary(); }
    public void recordDiagnosis(MedicalRecord r, String diagnosis, String treatment) {
        r.update(diagnosis, treatment);
        System.out.println(getName() + " recorded diagnosis: " + diagnosis);
    }
    public void prescribeTest(MedicalRecord r, String test, double charge) {
        r.setTest(test, charge);
        System.out.println(getName() + " prescribed test: " + test);
    }
    public void prescribeMedicine(MedicalRecord r, String med, int qty, double price) {
        r.addMedicine(med, qty, price);
        System.out.println(getName() + " prescribed " + qty + " x " + med);
    }
    // POLYMORPHISM (overriding): own version of performDuty()
    public String performDuty() { return "examines patients (" + specialization + ", room " + roomNo + ") and prescribes"; }
}
