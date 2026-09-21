
package model;

import java.io.Serializable;

public abstract class Person implements Serializable {
    
    // Serialization ID for file handling
    private static final long serialVersionUID = 1L;

    //We used Encapsulation
    private String id;          // (Student ID or Teacher ID)
    private String name;        // Full name
    private String email;       // Email address
    private String phone;       // Phone number
    private String department;  // Department name

    //We used Inheritance
    protected String role;      // Role identifier (student/teacher/admin)
    
     /* Default constructor.
     * OOP Concept: Constructor - Default constructor
     */
    public Person() {
        this.id = "";
        this.name = "";
        this.email = "";
        this.phone = "";
        this.department = "";
        this.role = "";
    }

    /**
     * OOP Concept: Constructor - Parameterized constructor
     */
    public Person(String id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.email = "";
        this.phone = "";
        this.role = "";
    }

    /**
     * OOP Concept: Constructor - Constructor overloading
     */
    public Person(String id, String name, String email, String phone, String department) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.role = "";
    }

    // ============ Abstract Methods (Abstraction) ============
    
    /**
     * Abstract method - returns the role of the person.
     * Implemented differently by each subclass (Polymorphism).
     * 
     * @return String representing the role
     */
    public abstract String getRole();

    /**
     * Abstract method - shows the dashboard for the person.
     * Implemented differently by each subclass (Polymorphism).
     */
    public abstract void showDashboard();

    // ============ Getters and Setters (Encapsulation) ============

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    /**
     * Returns a formatted string representation of the person.
     * OOP Concept: Polymorphism - Method overriding (overrides Object.toString())
     */
    @Override
    public String toString() {
        return name + " (" + id + ")";
    }
}
