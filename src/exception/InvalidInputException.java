/*
 * Acadexa – Smart University Management System (ACADEXA)
 * InvalidInputException.java - Custom exception for invalid input validation
 * OOP Concept: Exception Handling
 */

package exception;

public class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
    public InvalidInputException(String message, Throwable cause) {
        super(message, cause);
    }
}
