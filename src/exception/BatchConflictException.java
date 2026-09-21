/*
 * Acadexa – Smart University Management System (ACADEXA)
 * BatchConflictException.java - Custom exception for batch scheduling conflicts
 * OOP Concept: Exception Handling
 */

package exception;

public class BatchConflictException extends Exception {
    public BatchConflictException(String message) {
        super(message);
    }
    public BatchConflictException(String message, Throwable cause) {
        super(message, cause);
    }
}
