package model;

public class Admin extends Person {
    
    private static final long serialVersionUID = 1L;

    private String password;

    /**
     * Default constructor.
     */
    public Admin() {
        super();
        this.password = "admin123";
        this.role = "Admin";
    }

    /**
     * Parameterized constructor.
     */
    public Admin(String id, String name, String email, String phone) {
        super(id, name, email, phone, "Administration");
        this.password = "admin123";
        this.role = "Admin";
    }

    /**
     * Returns "Admin" as the role.
     */
    @Override
    public String getRole() {
        return "Admin";
    }

    /**
     * Polymorphism: Overriding abstract method from Person.
     * Admin dashboard shows all management options.
     */
    @Override
    public void showDashboard() {
        System.out.println("Admin Dashboard - " + getName());
    }

    // ============ Getters and Setters ============

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
