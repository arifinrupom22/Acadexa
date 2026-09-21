/*
 * Acadexa – Smart University Management System (ACADEXA)
 * Main.java - Application entry point
 * 
 * OOP Concepts:
 * - Single Class with Single Object: University system object
 * - Exception Handling: try-catch at startup
 * - ArrayList Collections: Creating lists of sample data
 * - File Handling: Initializing data files
 */

package main;

import model.*;
import storage.FileManager;
import ui.LoginFrame;

import javax.swing.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {

    /**
     * Main entry point of the application.
     * 
     * OOP Concept: Call by Value - args is a reference passed by value
     */
    public static void main(String[] args) {
        // OOP Concept: Single Class with Single Object
        // Create a single university object to represent the institution
        University university = new University();

        // Initialize sample data on first run
        initializeSampleData();

        // Launch the login screen on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
                new LoginFrame();
            } catch (Exception e) {
                // Exception Handling: try-catch for LookAndFeel errors
                JOptionPane.showMessageDialog(null, 
                    "Error starting application: " + e.getMessage(),
                    "Startup Error", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        });
    }

    /**
     * Creates sample data files on the first application run.
     * Checks if data files exist; if not, creates realistic sample data.
     * 
     * OOP Concept: ArrayList Collections - Multiple objects stored in lists
     * OOP Concept: File Handling - Saving sample data to .dat files
     * OOP Concept: Constructor - Using parameterized constructors
     */
    private static void initializeSampleData() {
        // ============ Departments ============
        if (!FileManager.fileExists("Department.dat")) {
            List<Department> departments = new ArrayList<>();
            departments.add(new Department("D001", "Computer Science & Engineering", "CSE", "Prof. Dr. Rahman"));
            departments.add(new Department("D002", "Electrical & Electronic Engineering", "EEE", "Prof. Dr. Ahmed"));
            departments.add(new Department("D003", "Textile Engineering", "TEX", "Prof. Dr. Karim"));
            departments.add(new Department("D004", "Fashion Design & Apparel Engineering", "Fashion", "Prof. Dr. Sultana"));
            departments.add(new Department("D005", "Industrial & Production Engineering", "IPE", "Prof. Dr. Hossain"));
            FileManager.saveToFile(departments, "Department.dat");
        }

        // ============ Students ============
        if (!FileManager.fileExists("Student.dat")) {
            // OOP Concept: Single Class with Multiple Objects
            List<Student> students = new ArrayList<>();
            students.add(new Student("2023001", "Arifin Rupom", "arifin@acadexa.edu", "01711111111", 
                                     "CSE", "CSE-23", "2-2", "A", "L2", 3.75));
            students.add(new Student("2023002", "Student Two", "student2@acadexa.edu", "01722222222", 
                                     "CSE", "CSE-23", "2-2", "A", "L2", 3.50));
            students.add(new Student("2023003", "Student Three", "student3@acadexa.edu", "01733333333", 
                                     "EEE", "EEE-23", "2-2", "A", "L1", 3.25));
            students.add(new Student("2023004", "Student Four", "student4@acadexa.edu", "01744444444", 
                                     "TEX", "TEX-23", "1-2", "A", "L1", 3.80));
            students.add(new Student("2023005", "Student Five", "student5@acadexa.edu", "01755555555", 
                                     "CSE", "CSE-23", "2-2", "B", "L2", 2.95));
            FileManager.saveToFile(students, "Student.dat");
        }

        // ============ Teachers ============
        if (!FileManager.fileExists("Teacher.dat")) {
            List<Teacher> teachers = new ArrayList<>();
            teachers.add(new Teacher("T001", "Dr. Rahman", "rahman@acadexa.edu", "01811111111", 
                                     "CSE", "Professor", 85000));
            teachers.add(new Teacher("T002", "Prof. Ahmed", "ahmed@acadexa.edu", "01822222222", 
                                     "EEE", "Professor", 90000));
            teachers.add(new Teacher("T003", "Ms. Sultana", "sultana@acadexa.edu", "01833333333", 
                                     "TEX", "Assistant Professor", 65000));
            teachers.add(new Teacher("T004", "Mr. Karim", "karim@acadexa.edu", "01844444444", 
                                     "CSE", "Senior Lecturer", 55000));
            teachers.add(new Teacher("T005", "Dr. Hossain", "hossain@acadexa.edu", "01855555555", 
                                     "IPE", "Associate Professor", 75000));
            FileManager.saveToFile(teachers, "Teacher.dat");
        }

        // ============ Courses ============
        if (!FileManager.fileExists("Course.dat")) {
            List<Course> courses = new ArrayList<>();
            courses.add(new Course("CSE-2101", "Object-Oriented Programming", 3.0, "Theory", "2-2", "CSE"));
            courses.add(new Course("CSE-2102", "Data Structures", 3.0, "Theory", "2-2", "CSE"));
            courses.add(new Course("CSE-2103", "OOP Lab", 1.5, "Lab", "2-2", "CSE"));
            courses.add(new Course("EEE-2101", "Circuit Theory", 3.0, "Theory", "2-2", "EEE"));
            courses.add(new Course("TEX-2101", "Textile Fiber", 3.0, "Theory", "1-2", "TEX"));
            courses.add(new Course("TEX-2102", "Textile Fiber Lab", 1.5, "Lab", "1-2", "TEX"));
            courses.add(new Course("IPE-2101", "Engineering Materials", 2.0, "Theory", "2-1", "IPE"));
            courses.add(new Course("FAS-2101", "Fashion Illustration", 2.0, "Theory", "2-1", "Fashion"));
            // Assign teachers to courses
            courses.get(0).setAssignedTeacher("T001");
            courses.get(1).setAssignedTeacher("T004");
            courses.get(2).setAssignedTeacher("T001");
            courses.get(3).setAssignedTeacher("T002");
            courses.get(4).setAssignedTeacher("T003");
            FileManager.saveToFile(courses, "Course.dat");
        }

        // ============ Batches ============
        if (!FileManager.fileExists("Batch.dat")) {
            List<Batch> batches = new ArrayList<>();
            Batch cse23 = new Batch("CSE-23", "CSE", "2-2", "A", "L2");
            cse23.setTotalStudents(3);
            cse23.setCc1Id("T001");
            cse23.setCc2Id("T004");
            batches.add(cse23);

            Batch eee23 = new Batch("EEE-23", "EEE", "2-2", "A", "L1");
            eee23.setTotalStudents(1);
            eee23.setCc1Id("T002");
            batches.add(eee23);

            Batch tex23 = new Batch("TEX-23", "TEX", "1-2", "A", "L1");
            tex23.setTotalStudents(1);
            tex23.setCc1Id("T003");
            batches.add(tex23);

            FileManager.saveToFile(batches, "Batch.dat");
        }

        // ============ Rooms ============
        if (!FileManager.fileExists("Room.dat")) {
            List<Room> rooms = new ArrayList<>();
            rooms.add(new Room("201", 2, 60, "Theory Room", "Available"));
            rooms.add(new Room("202", 2, 55, "Theory Room", "Available"));
            rooms.add(new Room("301", 3, 30, "Computer Lab", "Available"));
            rooms.add(new Room("401", 4, 30, "Electrical Lab", "Occupied"));
            rooms.add(new Room("501", 5, 30, "Textile Lab", "Available"));
            FileManager.saveToFile(rooms, "Room.dat");
        }

        // ============ Routine ============
        if (!FileManager.fileExists("Routine.dat")) {
            List<Routine> routines = new ArrayList<>();
            routines.add(new Routine("R001", "CSE", "CSE-23", "2-2", "A", "L2",
                "CSE-2101", "T001", "201", "Saturday", "10:00", "11:30"));
            routines.add(new Routine("R002", "CSE", "CSE-23", "2-2", "A", "L2",
                "CSE-2102", "T004", "202", "Saturday", "11:45", "13:15"));
            routines.add(new Routine("R003", "CSE", "CSE-23", "2-2", "A", "L2",
                "CSE-2103", "T001", "301", "Sunday", "14:00", "16:00"));
            routines.add(new Routine("R004", "EEE", "EEE-23", "2-2", "A", "L1",
                "EEE-2101", "T002", "201", "Sunday", "10:00", "11:30"));
            routines.add(new Routine("R005", "TEX", "TEX-23", "1-2", "A", "L1",
                "TEX-2101", "T003", "202", "Saturday", "08:30", "10:00"));
            FileManager.saveToFile(routines, "Routine.dat");
        }

        // ============ Attendance ============
        if (!FileManager.fileExists("Attendance.dat")) {
            List<Attendance> attendance = new ArrayList<>();
            // Student 2023001 - CSE-2101 attendance records
            attendance.add(new Attendance("A001", "2023001", "CSE-2101", "CSE-23", 
                LocalDate.now().minusDays(14), "Present", "T001"));
            attendance.add(new Attendance("A002", "2023001", "CSE-2101", "CSE-23", 
                LocalDate.now().minusDays(12), "Present", "T001"));
            attendance.add(new Attendance("A003", "2023001", "CSE-2101", "CSE-23", 
                LocalDate.now().minusDays(9), "Absent", "T001"));
            attendance.add(new Attendance("A004", "2023001", "CSE-2101", "CSE-23", 
                LocalDate.now().minusDays(7), "Present", "T001"));
            attendance.add(new Attendance("A005", "2023001", "CSE-2101", "CSE-23", 
                LocalDate.now().minusDays(5), "Present", "T001"));
            attendance.add(new Attendance("A006", "2023001", "CSE-2101", "CSE-23", 
                LocalDate.now().minusDays(3), "Present", "T001"));
            // Student 2023002
            attendance.add(new Attendance("A007", "2023002", "CSE-2101", "CSE-23", 
                LocalDate.now().minusDays(14), "Present", "T001"));
            attendance.add(new Attendance("A008", "2023002", "CSE-2101", "CSE-23", 
                LocalDate.now().minusDays(9), "Absent", "T001"));
            attendance.add(new Attendance("A009", "2023002", "CSE-2101", "CSE-23", 
                LocalDate.now().minusDays(5), "Absent", "T001"));
            FileManager.saveToFile(attendance, "Attendance.dat");
        }

        // ============ Results ============
        if (!FileManager.fileExists("Result.dat")) {
            List<Result> results = new ArrayList<>();
            results.add(new Result("RES001", "2023001", "CSE-2101", "CSE-23", "2-2", 85, 100, "T001"));
            results.add(new Result("RES002", "2023001", "CSE-2102", "CSE-23", "2-2", 78, 100, "T004"));
            results.add(new Result("RES003", "2023001", "CSE-2103", "CSE-23", "2-2", 92, 100, "T001"));
            results.add(new Result("RES004", "2023002", "CSE-2101", "CSE-23", "2-2", 72, 100, "T001"));
            results.add(new Result("RES005", "2023002", "CSE-2102", "CSE-23", "2-2", 65, 100, "T004"));
            results.add(new Result("RES006", "2023003", "EEE-2101", "EEE-23", "2-2", 80, 100, "T002"));
            FileManager.saveToFile(results, "Result.dat");
        }

        // ============ Notices ============
        if (!FileManager.fileExists("Notice.dat")) {
            List<Notice> notices = new ArrayList<>();
            notices.add(new Notice("N001", "Mid-term Examination Schedule",
                "The mid-term examination for all departments will start from next month. " +
                "Students are requested to collect their admit cards from the department office.",
                LocalDate.now().minusDays(2), "admin"));
            notices.add(new Notice("N002", "OOP Lab Class Rescheduled",
                "The Object-Oriented Programming lab class for CSE-23 has been rescheduled " +
                "to Sunday at 2:00 PM in Room 301.",
                LocalDate.now().minusDays(5), "T001"));
            notices.add(new Notice("N003", "Semester Registration Fee",
                "All students are requested to pay their semester registration fees before " +
                "the deadline. Late payment will incur a fine.",
                LocalDate.now().minusDays(10), "admin"));
            FileManager.saveToFile(notices, "Notice.dat");
        }

        // ============ Helping Requests ============
        if (!FileManager.fileExists("HelpingRequest.dat")) {
            List<HelpingRequest> requests = new ArrayList<>();
            requests.add(new HelpingRequest("REQ-001", "2023001", "Academic",
                "CGPA Calculation Question", "How is CGPA calculated for this semester? " +
                "Can I see the grading scheme?"));
            requests.add(new HelpingRequest("REQ-002", "2023001", "Routine",
                "Lab Class Time Conflict", "My lab class conflicts with another course. " +
                "Can this be adjusted?"));
            requests.add(new HelpingRequest("REQ-003", "2023002", "Fee",
                "Tuition Fee Payment Method", "What are the accepted payment methods " +
                "for the tuition fee?"));
            requests.add(new HelpingRequest("REQ-004", "2023003", "Scholarship",
                "Scholarship Application", "When does the scholarship application " +
                "window open for this year?"));
            FileManager.saveToFile(requests, "HelpingRequest.dat");
        }

        System.out.println("ACADEXA data initialized successfully.");
    }

    /**
     * Inner class representing the university.
     * 
     * OOP Concept: Single Class with Single Object
     * Encapsulation: Private fields with getters
     */
    static class University {
        private String name = "Acadexa (Acadexa)";
        private String shortName = "Acadexa";

        public String getName() { return name; }
        public String getShortName() { return shortName; }
    }
}
