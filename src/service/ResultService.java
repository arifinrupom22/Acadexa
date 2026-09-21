/*
 * Acadexa – Smart University Management System (ACADEXA)
 * ResultService.java - Business logic for result management
 * OOP Concepts: ArrayList, Exception Handling, File Handling, Methods
 */

package service;

import exception.InvalidInputException;
import model.Course;
import model.Result;
import storage.FileManager;
import util.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ResultService {

    private static final String FILE_NAME = "Result.dat";
    private List<Result> results;

    public ResultService() {
        this.results = new ArrayList<>(FileManager.loadFromFile(FILE_NAME));
    }

    public List<Result> getAllResults() {
        return new ArrayList<>(results);
    }

    public void addResult(Result result) throws InvalidInputException {
        if (Validator.isEmpty(result.getStudentId())) {
            throw new InvalidInputException("Student ID is required.");
        }
        if (Validator.isEmpty(result.getCourseCode())) {
            throw new InvalidInputException("Course code is required.");
        }
        if (result.getMarks() < 0 || result.getMarks() > result.getTotalMarks()) {
            throw new InvalidInputException("Marks must be between 0 and " + result.getTotalMarks());
        }

        // Check if result already exists for this student and course
        for (Result r : results) {
            if (r.getStudentId().equals(result.getStudentId()) && 
                r.getCourseCode().equalsIgnoreCase(result.getCourseCode()) &&
                r.getSemester().equals(result.getSemester())) {
                throw new InvalidInputException("Result already exists for this student and course.");
            }
        }

        result.calculateGrade();
        results.add(result);
        saveData();
    }

    public void updateMarks(String resultId, double marks, double totalMarks) 
            throws InvalidInputException {
        for (Result r : results) {
            if (r.getResultId().equals(resultId)) {
                r.setMarks(marks);
                r.setTotalMarks(totalMarks);
                r.calculateGrade();
                saveData();
                return;
            }
        }
        throw new InvalidInputException("Result not found.");
    }

    public List<Result> getResultsByStudent(String studentId) {
        return results.stream()
            .filter(r -> r.getStudentId().equals(studentId))
            .collect(Collectors.toList());
    }

    public List<Result> getResultsByCourse(String courseCode) {
        return results.stream()
            .filter(r -> r.getCourseCode().equalsIgnoreCase(courseCode))
            .collect(Collectors.toList());
    }

    public List<Result> getResultsBySemester(String semester) {
        return results.stream()
            .filter(r -> r.getSemester().equals(semester))
            .collect(Collectors.toList());
    }

    /**
     * Calculates GPA for a student in a specific semester.
     * GPA = Sum of (gradePoint * credit) / Sum of credits
     */
    public double calculateGPA(String studentId, String semester) {
        List<Result> semesterResults = results.stream()
            .filter(r -> r.getStudentId().equals(studentId))
            .filter(r -> r.getSemester().equals(semester))
            .collect(Collectors.toList());

        if (semesterResults.isEmpty()) {
            return 0.0;
        }

        double totalGradePoints = 0.0;
        int totalCredits = 0;

        for (Result r : semesterResults) {
            // Get course credit from CourseService
            List<Course> courses = FileManager.loadFromFile("Course.dat");
            for (Course c : courses) {
                if (c.getCourseCode().equalsIgnoreCase(r.getCourseCode())) {
                    totalGradePoints += r.getGradePoint() * c.getCredit();
                    totalCredits += c.getCredit();
                    break;
                }
            }
        }

        if (totalCredits == 0) return 0.0;
        return Math.round((totalGradePoints / totalCredits) * 100.0) / 100.0;
    }

    /**
     * Calculates CGPA across all semesters for a student.
     */
    public double calculateCGPA(String studentId) {
        List<Result> studentResults = getResultsByStudent(studentId);
        if (studentResults.isEmpty()) return 0.0;

        // Get unique semesters
        List<String> semesters = studentResults.stream()
            .map(Result::getSemester)
            .distinct()
            .collect(Collectors.toList());

        if (semesters.isEmpty()) return 0.0;

        double totalGPA = 0.0;
        for (String sem : semesters) {
            totalGPA += calculateGPA(studentId, sem);
        }

        return Math.round((totalGPA / semesters.size()) * 100.0) / 100.0;
    }

    public int getResultCount() {
        return results.size();
    }

    private void saveData() {
        FileManager.saveToFile(results, FILE_NAME);
    }
}
