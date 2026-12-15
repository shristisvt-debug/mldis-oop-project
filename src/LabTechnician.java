// ================= INHERITANCE: LabTechnician extends User =================
class LabTechnician extends User {
    private final String labSection, shift;
    LabTechnician(int id, String n, String u, String p, String labSection, String shift) {
        super(id, n, u, p, "Lab Technician"); this.labSection = labSection; this.shift = shift;
    }
    public String viewTestOrder(MedicalRecord r) { return r.getLabTest(); }
    public void enterTestResult(MedicalRecord r, String result) {
        r.enterTestResult(result);
        System.out.println(getName() + " entered result for " + r.getLabTest() + ": " + result);
    }
    // POLYMORPHISM (overriding): own version of performDuty()
    public String performDuty() { return "performs tests in " + labSection + " (" + shift + " shift) and enters results"; }
}
