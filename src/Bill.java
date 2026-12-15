// ================= DEPENDENCY: Bill depends on MedicalRecord =================
class Bill {
    private final int billId;
    private final Patient patient;
    private final MedicalRecord record;
    private final double discount, tax;
    private double subtotal, total;
    Bill(int billId, Patient patient, MedicalRecord record, double discount, double tax) {
        this.billId = billId; this.patient = patient; this.record = record; this.discount = discount; this.tax = tax;
        calculateTotal();
    }
    public double calculateTotal() {
        subtotal = record.getTestCharge() + record.getMedicineCharge();
        total = subtotal * (1 - discount / 100) * (1 + tax / 100);
        return total;
    }
    // POLYMORPHISM (overloading): same method name, different parameters
    public void print() { print(false); }
    public void print(boolean duplicate) {
        System.out.println("---------- " + (duplicate ? "DUPLICATE " : "") + "BILL #" + billId + " ----------");
        System.out.println("Patient: " + patient.getName());
        System.out.printf("Tests: %.2f  Medicines: %.2f%n", record.getTestCharge(), record.getMedicineCharge());
        System.out.printf("Subtotal: %.2f  Discount: %.0f%%  Tax: %.0f%%%n", subtotal, discount, tax);
        System.out.printf("TOTAL PAYABLE: Rs. %.2f%n", total);
    }
}
