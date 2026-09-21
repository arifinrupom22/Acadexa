/*
 * Acadexa – Smart University Management System (ACADEXA)
 * TeacherConflictException.java - Custom exception for teacher scheduling conflicts
 * OOP Concept: Exception Handling
 */

package exception;

public class TeacherConflictException extends Exception {
    public TeacherConflictException(String message) {
        super(message);
    }
    public TeacherConflictException(String message, Throwable cause) {
        super(message, cause);
    }
}
