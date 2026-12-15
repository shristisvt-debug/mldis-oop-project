// ================= ABSTRACTION: abstract base class =================
abstract class User {
    // ENCAPSULATION: all data members are private
    private final int userId;
    private final String name;
    private final String username;
    private String password;
    private final String role;

    User(int userId, String name, String username, String password, String role) {
        this.userId = userId; this.name = name; this.username = username;
        this.password = password; this.role = role;
    }
    public boolean login(String u, String p) { return username.equals(u) && password.equals(p); }
    public void logout() { System.out.println(name + " logged out"); }
    // ABSTRACTION: abstract method, every subclass gives its own body
    public abstract String performDuty();
    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getRole() { return role; }
}
