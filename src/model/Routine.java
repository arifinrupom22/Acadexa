/*
 * Acadexa – Smart University Management System (ACADEXA)
 * Routine.java - Routine/Class Schedule model class
 * OOP Concept: Encapsulation - Private fields, public getters/setters
 */

package model;

import java.io.Serializable;

public class Routine implements Serializable {
    
    private static final long serialVersionUID = 1L;

    // Private fields
    private String routineId;       // Unique routine entry ID
    private String department;      // Department code
    private String batch;           // Batch ID
    private String semester;        // Semester
    private String theorySection;   // Theory section
    private String labSection;      // Lab section
    private String courseCode;      // Course code
    private String teacherId;       // Teacher ID
    private String roomNo;          // Room number
    private String day;             // Day of week
    private String startTime;       // Start time (HH:MM)
    private String endTime;         // End time (HH:MM)

    /**
     * Default constructor.
     */
    public Routine() {
        this.routineId = "";
        this.department = "";
        this.batch = "";
        this.semester = "";
        this.theorySection = "";
        this.labSection = "";
        this.courseCode = "";
        this.teacherId = "";
        this.roomNo = "";
        this.day = "";
        this.startTime = "";
        this.endTime = "";
    }

    /**
     * Parameterized constructor.
     */
    public Routine(String routineId, String department, String batch, 
                   String semester, String theorySection, String labSection,
                   String courseCode, String teacherId, String roomNo,
                   String day, String startTime, String endTime) {
        this.routineId = routineId;
        this.department = department;
        this.batch = batch;
        this.semester = semester;
        this.theorySection = theorySection;
        this.labSection = labSection;
        this.courseCode = courseCode;
        this.teacherId = teacherId;
        this.roomNo = roomNo;
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    // ============ Getters and Setters ============

    public String getRoutineId() {
        return routineId;
    }

    public void setRoutineId(String routineId) {
        this.routineId = routineId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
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

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }

    public String getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    @Override
    public String toString() {
        return courseCode + " - " + day + " " + startTime + "-" + endTime;
    }
}
