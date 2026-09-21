/*
 * Acadexa – Smart University Management System (ACADEXA)
 * InvalidScheduleException.java - Custom exception for invalid schedule entries
 * OOP Concept: Exception Handling
 */

package exception;

public class InvalidScheduleException extends Exception {
    public InvalidScheduleException(String message) {
        super(message);
    }
    public InvalidScheduleException(String message, Throwable cause) {
        super(message, cause);
    }
}
