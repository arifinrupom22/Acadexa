/*
 * Acadexa – Smart University Management System (ACADEXA)
 * DuplicateStudentException.java - Custom exception for duplicate student IDs
 * OOP Concept: Exception Handling
 */

package exception;

public class DuplicateStudentException extends Exception {
    public DuplicateStudentException(String message) {
        super(message);
    }
    public DuplicateStudentException(String message, Throwable cause) {
        super(message, cause);
    }
}
