package model;

public class Student extends Person {
    
    private static final long serialVersionUID = 1L;

    private String batch;           // Batch ID (e.g., CSE-23)
    private String semester;        // Current semester (e.g., 2-2)
    private String theorySection;   // Theory section (A, B, etc.)
    private String labSection;      // Lab section (A1, A2, etc.)
    private double cgpa;            // Cumulative Grade Point Average
    private String password;        // Login password
    
    /**
     * OOP Concept: Constructor - Default
     */
    public Student() {
        super(); // Calls Person default constructor
        this.batch = "";
        this.semester = "";
        this.theorySection = "";
        this.labSection = "";
        this.cgpa = 0.0;
        this.password = "student123"; // Default password
    }

    /**
     * OOP Concept: Constructor - Overloading
     */
    public Student(String id, String name, String department, String batch) {
        super(id, name, department); // Calls Person parameterized constructor
        this.batch = batch;
        this.semester = "1-1";
        this.theorySection = "A";
        this.labSection = "A1";
        this.cgpa = 0.0;
        this.password = "student123";
    }

    /**
     * Full parameterized constructor.
     * OOP Concept: Constructor - Overloading
     */
    public Student(String id, String name, String email, String phone, 
                   String department, String batch, String semester,
                   String theorySection, String labSection, double cgpa) {
        super(id, name, email, phone, department);
        this.batch = batch;
        this.semester = semester;
        this.theorySection = theorySection;
        this.labSection = labSection;
        this.cgpa = cgpa;
        this.password = "student123";
    }

    // ============ Overridden Methods (Polymorphism) ============

    /**
     * Polymorphism: Overriding abstract method from Person.
     * Each role returns a different value.
     */
    @Override
    public String getRole() {
        return "Student";
    }

    /**
     * Polymorphism: Overriding abstract method from Person.
     * Student dashboard shows student-specific options.
     */
    @Override
    public void showDashboard() {
        // Dashboard logic is handled in the UI layer
        System.out.println("Student Dashboard - " + getName());
    }

    // ============ Getters and Setters ============

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public String getTheorySection() {
        return theorySection;
    }

    public void setTheorySection(String theorySection) {
        this.theorySection = theorySection;
    }

    public String getLabSection() {
        return labSection;
    }

    public void setLabSection(String labSection) {
        this.labSection = labSection;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        if (cgpa >= 0.0 && cgpa <= 4.0) {
            this.cgpa = cgpa;
        }
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
