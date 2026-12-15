import java.util.*;

// ================= INHERITANCE: Pharmacist extends User =================
class Pharmacist extends User {
    private final int counterNo;
    private final Map<String, Integer> stock = new LinkedHashMap<>();
    Pharmacist(int id, String n, String u, String p, int counterNo) {
        super(id, n, u, p, "Pharmacist"); this.counterNo = counterNo;
    }
    public void addStock(String med, int qty) { stock.merge(med, qty, Integer::sum); }
    public int checkStock(String med) { return stock.getOrDefault(med, 0); }
    public void issueMedicines(MedicalRecord r) {
        for (Map.Entry<String, Integer> e : r.getMedicines().entrySet()) {
            if (checkStock(e.getKey()) >= e.getValue()) {
                stock.put(e.getKey(), checkStock(e.getKey()) - e.getValue());
                System.out.println("Issued " + e.getValue() + " x " + e.getKey() + " (stock left: " + checkStock(e.getKey()) + ")");
            } else
                System.out.println("Insufficient stock for " + e.getKey());
        }
    }
    // POLYMORPHISM (overriding): own version of performDuty()
    public String performDuty() { return "issues prescribed medicines at counter " + counterNo; }
}
