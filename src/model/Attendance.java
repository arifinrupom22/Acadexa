/*
 * Acadexa – Smart University Management System (ACADEXA)
 * Attendance.java - Attendance model class
 * OOP Concept: Encapsulation - Private fields, public getters/setters
 */

package model;

import java.io.Serializable;
import java.time.LocalDate;

public class Attendance implements Serializable {
    
    private static final long serialVersionUID = 1L;

    // Private fields
    private String attendanceId;    // Unique attendance record ID
    private String studentId;       // Student ID
    private String courseCode;      // Course code
    private String batch;           // Batch ID
    private LocalDate date;         // Date of class
    private String status;          // Present or Absent
    private String takenBy;         // Teacher ID who took attendance

    /**
     * Default constructor.
     */
    public Attendance() {
        this.attendanceId = "";
        this.studentId = "";
        this.courseCode = "";
        this.batch = "";
        this.date = LocalDate.now();
        this.status = "Absent";
        this.takenBy = "";
    }

    /**
     * Parameterized constructor.
     */
    public Attendance(String attendanceId, String studentId, String courseCode,
                      String batch, LocalDate date, String status, String takenBy) {
        this.attendanceId = attendanceId;
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.batch = batch;
        this.date = date;
        this.status = status;
        this.takenBy = takenBy;
    }

    // ============ Getters and Setters ============

    public String getAttendanceId() {
        return attendanceId;
    }

    public void setAttendanceId(String attendanceId) {
        this.attendanceId = attendanceId;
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

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTakenBy() {
        return takenBy;
    }

    public void setTakenBy(String takenBy) {
        this.takenBy = takenBy;
    }

    @Override
    public String toString() {
        return studentId + " - " + courseCode + " - " + date + " - " + status;
    }
}
