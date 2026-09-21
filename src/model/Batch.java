/*
 * Acadexa – Smart University Management System (ACADEXA)
 * Batch.java - Batch model class
 * OOP Concept: Encapsulation - Private fields, public getters/setters
 */

package model;

import java.io.Serializable;

public class Batch implements Serializable {
    
    private static final long serialVersionUID = 1L;

    // Private fields
    private String batchId;          // Batch ID (e.g., CSE-23)
    private String department;       // Department code
    private String semester;         // Current semester (e.g., 2-2)
    private String theorySection;    // Theory section (A, B)
    private String labSection;       // Lab section (L1, L2)
    private int totalStudents;       // Number of students
    private String cc1Id;            // Batch Course Coordinator 1 ID
    private String cc2Id;            // Batch Course Coordinator 2 ID

    /**
     * Default constructor.
     */
    public Batch() {
        this.batchId = "";
        this.department = "";
        this.semester = "";
        this.theorySection = "";
        this.labSection = "";
        this.totalStudents = 0;
        this.cc1Id = "";
        this.cc2Id = "";
    }

    /**
     * Parameterized constructor.
     */
    public Batch(String batchId, String department, String semester,
                 String theorySection, String labSection) {
        this.batchId = batchId;
        this.department = department;
        this.semester = semester;
        this.theorySection = theorySection;
        this.labSection = labSection;
        this.totalStudents = 0;
        this.cc1Id = "";
        this.cc2Id = "";
    }

    // ============ Getters and Setters ============

    public String getBatchId() {
        return batchId;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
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

    public int getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(int totalStudents) {
        this.totalStudents = totalStudents;
    }

    public String getCc1Id() {
        return cc1Id;
    }

    public void setCc1Id(String cc1Id) {
        this.cc1Id = cc1Id;
    }

    public String getCc2Id() {
        return cc2Id;
    }

    public void setCc2Id(String cc2Id) {
        this.cc2Id = cc2Id;
    }

    @Override
    public String toString() {
        return batchId + " (" + department + ")";
    }
}
