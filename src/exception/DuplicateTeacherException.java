/*
 * Acadexa – Smart University Management System (ACADEXA)
 * DuplicateTeacherException.java - Custom exception for duplicate teacher IDs
 * OOP Concept: Exception Handling
 */

package exception;

public class DuplicateTeacherException extends Exception {
    public DuplicateTeacherException(String message) {
        super(message);
    }
    public DuplicateTeacherException(String message, Throwable cause) {
        super(message, cause);
    }
}
