/*
 * Acadexa – Smart University Management System (ACADEXA)
 * Result.java - Result model class with grade calculation
 * OOP Concept: Encapsulation - Private fields, public getters/setters
 *              Methods - Business logic for grade calculation
 */

package model;

import java.io.Serializable;

public class Result implements Serializable {
    
    private static final long serialVersionUID = 1L;

    // Private fields
    private String resultId;        // Unique result ID
    private String studentId;       // Student ID
    private String courseCode;      // Course code
    private String batch;           // Batch ID
    private String semester;        // Semester
    private double marks;           // Total marks obtained
    private double totalMarks;      // Total possible marks
    private String grade;           // Letter grade (A+, A, etc.)
    private double gradePoint;      // Grade point (4.00, 3.50, etc.)
    private String enteredBy;       // Teacher ID who entered marks

    /**
     * Default constructor.
     */
    public Result() {
        this.resultId = "";
        this.studentId = "";
        this.courseCode = "";
        this.batch = "";
        this.semester = "";
        this.marks = 0.0;
        this.totalMarks = 100.0;
        this.grade = "";
        this.gradePoint = 0.0;
        this.enteredBy = "";
    }

    /**
     * Parameterized constructor.
     */
    public Result(String resultId, String studentId, String courseCode,
                  String batch, String semester, double marks, 
                  double totalMarks, String enteredBy) {
        this.resultId = resultId;
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.batch = batch;
        this.semester = semester;
        this.marks = marks;
        this.totalMarks = totalMarks;
        this.enteredBy = enteredBy;
        calculateGrade(); // Auto-calculate grade when marks are set
    }

    /**
     * Method: Calculates letter grade and grade point based on marks.
     * Uses the standard grading system.
     */
    public void calculateGrade() {
        if (totalMarks <= 0) {
            this.grade = "F";
            this.gradePoint = 0.0;
            return;
        }

        double percentage = (marks / totalMarks) * 100;

        if (percentage >= 80) {
            this.grade = "A+";
            this.gradePoint = 4.00;
        } else if (percentage >= 75) {
            this.grade = "A";
            this.gradePoint = 3.75;
        } else if (percentage >= 70) {
            this.grade = "A-";
            this.gradePoint = 3.50;
        } else if (percentage >= 65) {
            this.grade = "B+";
            this.gradePoint = 3.25;
        } else if (percentage >= 60) {
            this.grade = "B";
            this.gradePoint = 3.00;
        } else if (percentage >= 55) {
            this.grade = "B-";
            this.gradePoint = 2.75;
        } else if (percentage >= 50) {
            this.grade = "C+";
            this.gradePoint = 2.50;
        } else if (percentage >= 45) {
            this.grade = "C";
            this.gradePoint = 2.25;
        } else if (percentage >= 40) {
            this.grade = "D";
            this.gradePoint = 2.00;
        } else {
            this.grade = "F";
            this.gradePoint = 0.00;
        }
    }

    // ============ Getters and Setters ============

    public String getResultId() {
        return resultId;
    }

    public void setResultId(String resultId) {
        this.resultId = resultId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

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

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
        calculateGrade(); // Recalculate grade when marks change
    }

    public double getTotalMarks() {
        return totalMarks;
    }

    public void setTotalMarks(double totalMarks) {
        this.totalMarks = totalMarks;
        calculateGrade(); // Recalculate grade when total changes
    }

    public String getGrade() {
        return grade;
    }

    public double getGradePoint() {
        return gradePoint;
    }

    public String getEnteredBy() {
        return enteredBy;
    }

    public void setEnteredBy(String enteredBy) {
        this.enteredBy = enteredBy;
    }

    @Override
    public String toString() {
        return studentId + " - " + courseCode + " - " + grade + " (" + gradePoint + ")";
    }
}
