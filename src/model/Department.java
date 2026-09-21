/*
 * Acadexa – Smart University Management System (ACADEXA)
 * Department.java - Department model class
 * OOP Concept: Encapsulation - Private fields, public getters/setters
 */

package model;

import java.io.Serializable;

public class Department implements Serializable {
    
    private static final long serialVersionUID = 1L;

    // Private fields
    private String departmentId;   // Unique department ID
    private String departmentName; // Department full name
    private String departmentCode; // Short code (CSE, EEE, etc.)
    private String departmentHead; // Department head name

    /**
     * Default constructor.
     */
    public Department() {
        this.departmentId = "";
        this.departmentName = "";
        this.departmentCode = "";
        this.departmentHead = "";
    }

    /**
     * Parameterized constructor.
     * OOP Concept: Constructor - Parameterized
     */
    public Department(String departmentId, String departmentName, 
                      String departmentCode, String departmentHead) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
        this.departmentHead = departmentHead;
    }

    // ============ Getters and Setters ============

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }

    public String getDepartmentHead() {
        return departmentHead;
    }

    public void setDepartmentHead(String departmentHead) {
        this.departmentHead = departmentHead;
    }

    @Override
    public String toString() {
        return departmentCode + " - " + departmentName;
    }
}
