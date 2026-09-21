package model;

public class Teacher extends Person {
    
    private static final long serialVersionUID = 1L;

    private String designation;    // Designation (Professor, Lecturer, etc.)
    private double salary;         // Monthly salary
    private String password;       // Login password

    /**
     * Default constructor.
     */
    public Teacher() {
        super();
        this.designation = "Lecturer";
        this.salary = 0.0;
        this.password = "teacher123";
    }

    /**
     * OOP Concept: Constructor - Overloading
     */
    public Teacher(String id, String name, String department) {
        super(id, name, department);
        this.designation = "Lecturer";
        this.salary = 0.0;
        this.password = "teacher123";
    }

    /**
     * Full parameterized constructor.
     * OOP Concept: Constructor - Overloading
     */
    public Teacher(String id, String name, String email, String phone, 
                   String department, String designation, double salary) {
        super(id, name, email, phone, department);
        this.designation = designation;
        this.salary = salary;
        this.password = "teacher123";
    }

    // ============ Overridden Methods (Polymorphism) ============

    /**
     * Polymorphism: Overriding abstract method from Person.
     */
    @Override
    public String getRole() {
        return "Teacher";
    }

    /**
     * Polymorphism: Overriding abstract method from Person.
     */
    @Override
    public void showDashboard() {
        System.out.println("Teacher Dashboard - " + getName());
    }

    // ============ Getters and Setters ============

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        }
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
