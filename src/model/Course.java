/*
 * Acadexa – Smart University Management System (ACADEXA)
 * Course.java - Course model class
 * OOP Concept: Encapsulation - Private fields, public getters/setters
 */

package model;

import java.io.Serializable;

public class Course implements Serializable {
    
    private static final long serialVersionUID = 1L;

    // Private fields
    private String courseCode;       // Course code (e.g., CSE-2101)
    private String courseName;       // Course name
    private double credit;           // Credit hours
    private String courseType;       // Theory or Lab
    private String semester;         // Semester
    private String department;       // Department code
    private String assignedTeacher;  // Teacher ID

    /**
     * Default constructor.
     */
    public Course() {
        this.courseCode = "";
        this.courseName = "";
        this.credit = 0.0;
        this.courseType = "Theory";
        this.semester = "";
        this.department = "";
        this.assignedTeacher = "";
    }

    /**
     * Parameterized constructor.
     */
    public Course(String courseCode, String courseName, double credit,
                  String courseType, String semester, String department) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credit = credit;
        this.courseType = courseType;
        this.semester = semester;
        this.department = department;
        this.assignedTeacher = "";
    }

    // ============ Getters and Setters ============

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public double getCredit() {
        return credit;
    }

    public void setCredit(double credit) {
        if (credit >= 0.5 && credit <= 4.0) {
            this.credit = credit;
        }
    }

    public String getCourseType() {
        return courseType;
    }

    public void setCourseType(String courseType) {
        this.courseType = courseType;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getAssignedTeacher() {
        return assignedTeacher;
    }

    public void setAssignedTeacher(String assignedTeacher) {
        this.assignedTeacher = assignedTeacher;
    }

    @Override
    public String toString() {
        return courseCode + " - " + courseName;
    }
}
