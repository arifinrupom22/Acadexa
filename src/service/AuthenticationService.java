/*
 * Acadexa – Smart University Management System (ACADEXA)
 * AuthenticationService.java - Handles user login authentication
 * 
 * OOP Concepts:
 * - Exception Handling: throw, custom exception
 * - Call by Value: Password string comparison (primitive-like behavior)
 * - Object Reference: Returning person objects
 */

package service;

import exception.InvalidLoginException;
import model.Admin;
import model.Person;
import model.Student;
import model.Teacher;
import storage.FileManager;

public class AuthenticationService {

    private static final String STUDENT_FILE = "Student.dat";
    private static final String TEACHER_FILE = "Teacher.dat";

    /**
     * Authenticates a user based on their ID, password, and role.
     * 
     * OOP Concept: Exception Handling - throws InvalidLoginException
     * 
     * @param userId   The user's ID
     * @param password The user's password
     * @param role     The selected role (Student, Teacher, Admin)
     * @return Person object if authentication succeeds
     * @throws InvalidLoginException if credentials are invalid
     */
    public Person authenticate(String userId, String password, String role) 
            throws InvalidLoginException {
        
        // Validate input parameters (Call by Value)
        // userId and password are passed by value - changes won't affect caller
        if (userId == null || password == null || role == null) {
            throw new InvalidLoginException("User ID and Password cannot be empty.");
        }

        String trimmedId = userId.trim();  // Changing trimmedId doesn't affect original userId
        String trimmedPass = password.trim();
        
        if (trimmedId.isEmpty() || trimmedPass.isEmpty()) {
            throw new InvalidLoginException("User ID and Password cannot be empty.");
        }

        // Authenticate based on role
        if (role.equals("Admin")) {
            return authenticateAdmin(trimmedId, trimmedPass);
        } else if (role.equals("Teacher")) {
            return authenticateTeacher(trimmedId, trimmedPass);
        } else if (role.equals("Student")) {
            return authenticateStudent(trimmedId, trimmedPass);
        } else {
            throw new InvalidLoginException("Invalid role selected. Please select a valid role.");
        }
    }

    /**
     * Authenticates admin login.
     * Uses hardcoded admin credentials for demonstration.
     */
    private Person authenticateAdmin(String userId, String password) 
            throws InvalidLoginException {
        // Admin credentials check
        if (userId.equals("admin") && password.equals("admin123")) {
            Admin admin = new Admin("ADM-001", "System Administrator", 
                                    "admin@acadexa.edu", "01700000000");
            return admin;
        }
        throw new InvalidLoginException("Invalid Admin credentials. Please try again.");
    }

    /**
     * Authenticates teacher login against stored teacher data.
     */
    private Person authenticateTeacher(String userId, String password) 
            throws InvalidLoginException {
        // Load teachers from file
        java.util.List<Teacher> teachers = FileManager.loadFromFile(TEACHER_FILE);
        
        for (Teacher teacher : teachers) {
            if (teacher.getId().equals(userId)) {
                if (teacher.getPassword().equals(password)) {
                    return teacher;
                }
                throw new InvalidLoginException("Incorrect password for Teacher ID: " + userId);
            }
        }
        
        throw new InvalidLoginException("Teacher ID not found: " + userId);
    }

    /**
     * Authenticates student login against stored student data.
     */
    private Person authenticateStudent(String userId, String password) 
            throws InvalidLoginException {
        // Load students from file
        java.util.List<Student> students = FileManager.loadFromFile(STUDENT_FILE);
        
        for (Student student : students) {
            if (student.getId().equals(userId)) {
                if (student.getPassword().equals(password)) {
                    return student;
                }
                throw new InvalidLoginException("Incorrect password for Student ID: " + userId);
            }
        }
        
        throw new InvalidLoginException("Student ID not found: " + userId);
    }
}
