/*
 * Acadexa – Smart University Management System (ACADEXA)
 * AttendanceService.java - Business logic for attendance management
 * OOP Concepts: ArrayList, Exception Handling, File Handling
 */

package service;

import exception.InvalidInputException;
import model.Attendance;
import storage.FileManager;
import util.Validator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AttendanceService {

    private static final String FILE_NAME = "Attendance.dat";
    private List<Attendance> attendanceRecords;

    public AttendanceService() {
        this.attendanceRecords = new ArrayList<>(FileManager.loadFromFile(FILE_NAME));
    }

    public List<Attendance> getAllRecords() {
        return new ArrayList<>(attendanceRecords);
    }

    public void addRecord(Attendance attendance) throws InvalidInputException {
        if (Validator.isEmpty(attendance.getStudentId())) {
            throw new InvalidInputException("Student ID is required.");
        }
        if (Validator.isEmpty(attendance.getCourseCode())) {
            throw new InvalidInputException("Course code is required.");
        }

        attendanceRecords.add(attendance);
        saveData();
    }

    public void markAttendance(String studentId, String courseCode, String batch,
                                LocalDate date, String status, String takenBy) 
            throws InvalidInputException {
        // Check if attendance already marked for this student/course/date
        for (Attendance a : attendanceRecords) {
            if (a.getStudentId().equals(studentId) && 
                a.getCourseCode().equalsIgnoreCase(courseCode) &&
                a.getDate().equals(date)) {
                a.setStatus(status);
                saveData();
                return;
            }
        }

        String id = "ATT-" + System.currentTimeMillis();
        Attendance attendance = new Attendance(id, studentId, courseCode, batch, 
                                                date, status, takenBy);
        attendanceRecords.add(attendance);
        saveData();
    }

    public void updateAttendance(String attendanceId, String status) 
            throws InvalidInputException {
        for (Attendance a : attendanceRecords) {
            if (a.getAttendanceId().equals(attendanceId)) {
                a.setStatus(status);
                saveData();
                return;
            }
        }
        throw new InvalidInputException("Attendance record not found.");
    }

    public List<Attendance> getAttendanceByStudent(String studentId) {
        return attendanceRecords.stream()
            .filter(a -> a.getStudentId().equals(studentId))
            .collect(Collectors.toList());
    }

    public List<Attendance> getAttendanceByCourse(String courseCode) {
        return attendanceRecords.stream()
            .filter(a -> a.getCourseCode().equalsIgnoreCase(courseCode))
            .collect(Collectors.toList());
    }

    public List<Attendance> getAttendanceByDate(LocalDate date) {
        return attendanceRecords.stream()
            .filter(a -> a.getDate().equals(date))
            .collect(Collectors.toList());
    }

    /**
     * Calculates attendance percentage for a student in a specific course.
     * 
     * @param studentId The student ID
     * @param courseCode The course code
     * @return Attendance percentage (0-100)
     */
    public double getAttendancePercentage(String studentId, String courseCode) {
        List<Attendance> courseAttendance = attendanceRecords.stream()
            .filter(a -> a.getStudentId().equals(studentId))
            .filter(a -> a.getCourseCode().equalsIgnoreCase(courseCode))
            .collect(Collectors.toList());

        if (courseAttendance.isEmpty()) {
            return 0.0;
        }

        long presentCount = courseAttendance.stream()
            .filter(a -> a.getStatus().equals("Present"))
            .count();

        return (presentCount * 100.0) / courseAttendance.size();
    }

    /**
     * Gets attendance status text based on percentage.
     * 
     * @param percentage The attendance percentage
     * @return Status description
     */
    public String getAttendanceStatus(double percentage) {
        if (percentage >= 90) return "Excellent";
        if (percentage >= 80) return "Good";
        if (percentage >= 75) return "Warning";
        return "Short Attendance";
    }

    /**
     * Gets the total count of classes held for a course.
     */
    public int getTotalClasses(String courseCode) {
        return (int) attendanceRecords.stream()
            .filter(a -> a.getCourseCode().equalsIgnoreCase(courseCode))
            .map(Attendance::getDate)
            .distinct()
            .count();
    }

    public int getTotalRecords() {
        return attendanceRecords.size();
    }

    private void saveData() {
        FileManager.saveToFile(attendanceRecords, FILE_NAME);
    }
}
