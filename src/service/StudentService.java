/*
 * Acadexa – Smart University Management System (ACADEXA)
 * StudentService.java - Business logic for student management
 * 
 * OOP Concepts:
 * - ArrayList Collections: Managing students in ArrayList
 * - Exception Handling: Custom exceptions for validation
 * - File Handling: Serialization for data persistence
 * - Call by Reference: Methods accepting and modifying Student objects
 */

package service;

import exception.DuplicateStudentException;
import exception.InvalidInputException;
import model.Student;
import storage.FileManager;
import util.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StudentService {

    private static final String FILE_NAME = "Student.dat";
    private List<Student> students;

    /**
     * Constructor - loads existing student data from file.
     */
    public StudentService() {
        this.students = new ArrayList<>(FileManager.loadFromFile(FILE_NAME));
    }

    /**
     * Returns the list of all students.
     * @return ArrayList of Student objects
     */
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    /**
     * Adds a new student after validation.
     * 
     * OOP Concept: Exception Handling - throw DuplicateStudentException
     * OOP Concept: File Handling - Save after modification
     * 
     * @param student The student to add
     * @throws DuplicateStudentException if student ID already exists
     * @throws InvalidInputException if input validation fails
     */
    public void addStudent(Student student) 
            throws DuplicateStudentException, InvalidInputException {
        
        // Validate required fields
        if (Validator.isEmpty(student.getId())) {
            throw new InvalidInputException("Student ID is required.");
        }
        if (Validator.isEmpty(student.getName())) {
            throw new InvalidInputException("Student name is required.");
        }
        if (Validator.isEmpty(student.getDepartment())) {
            throw new InvalidInputException("Department is required.");
        }

        // Check for duplicate ID
        for (Student s : students) {
            if (s.getId().equals(student.getId())) {
                throw new DuplicateStudentException(
                    "Student with ID " + student.getId() + " already exists.");
            }
        }

        students.add(student);
        saveData();
    }

    /**
     * Updates an existing student's information.
     * 
     * OOP Concept: Object Reference - The method receives a student reference
     * and updates the object's state. Changes persist after method returns.
     * 
     * @param id      The ID of the student to update
     * @param updated Student object with new data
     * @throws InvalidInputException if student not found or invalid data
     */
    public void updateStudent(String id, Student updated) throws InvalidInputException {
        if (Validator.isEmpty(id)) {
            throw new InvalidInputException("Student ID is required.");
        }

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                // Object Reference: Modifying the object's state directly
                Student s = students.get(i);
                s.setName(updated.getName());
                s.setEmail(updated.getEmail());
                s.setPhone(updated.getPhone());
                s.setDepartment(updated.getDepartment());
                s.setBatch(updated.getBatch());
                s.setSemester(updated.getSemester());
                s.setTheorySection(updated.getTheorySection());
                s.setLabSection(updated.getLabSection());
                s.setCgpa(updated.getCgpa());
                saveData();
                return;
            }
        }
        throw new InvalidInputException("Student not found with ID: " + id);
    }

    /**
     * Deletes a student by ID.
     * @param id The student ID to delete
     * @throws InvalidInputException if student not found
     */
    public void deleteStudent(String id) throws InvalidInputException {
        boolean removed = students.removeIf(s -> s.getId().equals(id));
        if (removed) {
            saveData();
        } else {
            throw new InvalidInputException("Student not found with ID: " + id);
        }
    }

    /**
     * Searches for a student by ID.
     * 
     * OOP Concept: Object Reference - Returns reference to the Student object
     * 
     * @param id The student ID to search
     * @return Student object if found
     * @throws InvalidInputException if not found
     */
    public Student searchStudent(String id) throws InvalidInputException {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                return s; // Returning object reference
            }
        }
        throw new InvalidInputException("Student not found with ID: " + id);
    }

    /**
     * Searches students by name (partial match).
     * @param name Name to search for
     * @return List of matching students
     */
    public List<Student> searchByName(String name) {
        return students.stream()
            .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
            .collect(Collectors.toList());
    }

    /**
     * Gets students by department.
     * @param department Department code
     * @return List of students in the department
     */
    public List<Student> getStudentsByDepartment(String department) {
        return students.stream()
            .filter(s -> s.getDepartment().equalsIgnoreCase(department))
            .collect(Collectors.toList());
    }

    /**
     * Gets students by batch.
     * @param batch Batch ID
     * @return List of students in the batch
     */
    public List<Student> getStudentsByBatch(String batch) {
        return students.stream()
            .filter(s -> s.getBatch().equalsIgnoreCase(batch))
            .collect(Collectors.toList());
    }

    /**
     * Returns the total count of students.
     * @return Student count
     */
    public int getStudentCount() {
        return students.size();
    }

    /**
     * Returns student count for a specific department.
     * @param department Department code
     * @return Student count
     */
    public int getStudentCountByDepartment(String department) {
        return (int) students.stream()
            .filter(s -> s.getDepartment().equalsIgnoreCase(department))
            .count();
    }

    /**
     * Saves the current student list to file.
     * OOP Concept: File Handling - Serialization
     */
    private void saveData() {
        FileManager.saveToFile(students, FILE_NAME);
    }
}
