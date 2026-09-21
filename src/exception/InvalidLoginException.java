/*
 * Acadexa – Smart University Management System (ACADEXA)
 * InvalidLoginException.java - Custom exception for failed authentication
 * 
 * OOP Concept: Exception Handling - Custom exception class extending Exception
 */

package exception;

public class InvalidLoginException extends Exception {

    /**
     * Constructor with error message.
     * @param message The error message describing the login failure
     */
    public InvalidLoginException(String message) {
        super(message);
    }

    /**
     * Constructor with message and cause.
     * @param message The error message
     * @param cause The underlying cause
     */
    public InvalidLoginException(String message, Throwable cause) {
        super(message, cause);
    }
}
