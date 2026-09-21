/*
 * Acadexa – Smart University Management System (ACADEXA)
 * RoomConflictException.java - Custom exception for room scheduling conflicts
 * OOP Concept: Exception Handling
 */

package exception;

public class RoomConflictException extends Exception {
    public RoomConflictException(String message) {
        super(message);
    }
    public RoomConflictException(String message, Throwable cause) {
        super(message, cause);
    }
}
