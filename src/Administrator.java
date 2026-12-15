// ================= INHERITANCE: Administrator extends User =================
class Administrator extends User {
    private double discountRate, taxRate;
    Administrator(int id, String n, String u, String p, double discount, double tax) {
        super(id, n, u, p, "Administrator"); discountRate = discount; taxRate = tax;
    }
    public void setDiscount(double d) { discountRate = d; }
    public void setTax(double t) { taxRate = t; }
    public double getDiscountRate() { return discountRate; }
    public double getTaxRate() { return taxRate; }
    // POLYMORPHISM (overriding): own version of performDuty()
    public String performDuty() { return "manages accounts, discount (" + discountRate + "%) and tax (" + taxRate + "%)"; }
}
