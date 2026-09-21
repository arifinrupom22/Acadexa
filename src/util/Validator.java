/*
 * Acadexa – Smart University Management System (ACADEXA)
 * Validator.java - Input validation utility class
 * 
 * OOP Concept: Encapsulation - Static methods for validation
 */

package util;

import java.util.regex.Pattern;

public class Validator {

    // Email validation pattern
    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");

    // Phone number validation pattern (Bangladesh format: 01XXXXXXXXX)
    private static final Pattern PHONE_PATTERN = 
        Pattern.compile("^01[3-9]\\d{8}$");

    /**
     * Validates an email address.
     * @param email The email to validate
     * @return true if valid
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    /**
     * Validates a Bangladeshi phone number.
     * @param phone The phone number to validate
     * @return true if valid
     */
    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone.trim()).matches();
    }

    /**
     * Checks if a string is empty or null.
     * @param str The string to check
     * @return true if empty or null
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * Validates student ID format (7 digits starting with year).
     * @param studentId The ID to validate
     * @return true if valid format
     */
    public static boolean isValidStudentId(String studentId) {
        if (isEmpty(studentId)) {
            return false;
        }
        return studentId.matches("\\d{7}");
    }

    /**
     * Validates teacher ID format (T followed by 3 digits).
     * @param teacherId The ID to validate
     * @return true if valid format
     */
    public static boolean isValidTeacherId(String teacherId) {
        if (isEmpty(teacherId)) {
            return false;
        }
        return teacherId.matches("T\\d{3}");
    }

    /**
     * Validates course code format (e.g., CSE-2101).
     * @param courseCode The code to validate
     * @return true if valid format
     */
    public static boolean isValidCourseCode(String courseCode) {
        if (isEmpty(courseCode)) {
            return false;
        }
        return courseCode.matches("[A-Z]{3,4}-\\d{4}");
    }

    /**
     * Validates credit value (between 0.5 and 4.0).
     * @param credit The credit to validate
     * @return true if valid
     */
    public static boolean isValidCredit(double credit) {
        return credit >= 0.5 && credit <= 4.0;
    }

    /**
     * Validates a positive salary value.
     * @param salary The salary to validate
     * @return true if valid
     */
    public static boolean isValidSalary(double salary) {
        return salary > 0;
    }

    /**
     * Validates CGPA (between 0.0 and 4.0).
     * @param cgpa The CGPA to validate
     * @return true if valid
     */
    public static boolean isValidCGPA(double cgpa) {
        return cgpa >= 0.0 && cgpa <= 4.0;
    }

    /**
     * Validates a room number format.
     * @param roomNo The room number to validate
     * @return true if valid (alphanumeric)
     */
    public static boolean isValidRoomNo(String roomNo) {
        if (isEmpty(roomNo)) {
            return false;
        }
        return roomNo.matches("[A-Za-z0-9-]+");
    }

    /**
     * Validates batch ID format (e.g., CSE-23).
     * @param batchId The batch ID to validate
     * @return true if valid format
     */
    public static boolean isValidBatchId(String batchId) {
        if (isEmpty(batchId)) {
            return false;
        }
        return batchId.matches("[A-Z]{3,4}-\\d{2}");
    }

    /**
     * Validates time format (HH:MM in 24-hour format).
     * @param time The time string to validate
     * @return true if valid format
     */
    public static boolean isValidTime(String time) {
        if (isEmpty(time)) {
            return false;
        }
        return time.matches("([01]\\d|2[0-3]):[0-5]\\d");
    }

    /**
     * Validates day name (must be a valid weekday).
     * @param day The day to validate
     * @return true if valid
     */
    public static boolean isValidDay(String day) {
        if (isEmpty(day)) {
            return false;
        }
        String d = day.trim().toLowerCase();
        return d.equals("saturday") || d.equals("sunday") || 
               d.equals("monday") || d.equals("tuesday") || 
               d.equals("wednesday") || d.equals("thursday") || 
               d.equals("friday");
    }

    /**
     * Validates section name (single letter: A-Z).
     * @param section The section to validate
     * @return true if valid
     */
    public static boolean isValidSection(String section) {
        if (isEmpty(section)) {
            return false;
        }
        return section.matches("[A-Z]");
    }

    /**
     * Validates semester format (e.g., 1-1, 2-2).
     * @param semester The semester to validate
     * @return true if valid
     */
    public static boolean isValidSemester(String semester) {
        if (isEmpty(semester)) {
            return false;
        }
        return semester.matches("[1-4]-[12]");
    }

    /**
     * Returns a user-friendly error message for validation failures.
     * @param fieldName The name of the field being validated
     * @return Error message string
     */
    public static String getRequiredFieldMessage(String fieldName) {
        return fieldName + " is required and cannot be empty.";
    }

    /**
     * Returns an invalid format message.
     * @param fieldName The name of the field
     * @return Error message string
     */
    public static String getInvalidFormatMessage(String fieldName) {
        return "Invalid " + fieldName + " format. Please enter a valid " + fieldName + ".";
    }
}
