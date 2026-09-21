/*
 * Acadexa – Smart University Management System (ACADEXA)
 * ReportService.java - Business logic for generating reports
 * OOP Concepts: Methods, File Handling (export to text), ArrayList
 */

package service;

import model.*;
import storage.FileManager;

import java.io.*;
import java.util.List;

public class ReportService {

    private StudentService studentService;
    private TeacherService teacherService;
    private DepartmentService departmentService;
    private CourseService courseService;
    private BatchService batchService;
    private RoutineService routineService;
    private RoomService roomService;
    private AttendanceService attendanceService;
    private ResultService resultService;
    private NoticeService noticeService;
    private HelpingZoneService helpingZoneService;

    public ReportService() {
        this.studentService = new StudentService();
        this.teacherService = new TeacherService();
        this.departmentService = new DepartmentService();
        this.courseService = new CourseService();
        this.batchService = new BatchService();
        this.routineService = new RoutineService();
        this.roomService = new RoomService();
        this.attendanceService = new AttendanceService();
        this.resultService = new ResultService();
        this.noticeService = new NoticeService();
        this.helpingZoneService = new HelpingZoneService();
    }

    /**
     * Exports a report to a text file.
     * OOP Concept: File Handling - Writing report to text file
     * 
     * @param reportType Type of report for filename
     * @param content Report content as string
     */
    public void exportToTextFile(String reportType, String content) {
        String fileName = "data/" + reportType + "_Report_" + 
                         System.currentTimeMillis() + ".txt";
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(content);
        } catch (IOException e) {
            System.err.println("Error exporting report: " + e.getMessage());
        }
    }

    public String generateStudentReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("        STUDENT REPORT - ACADEXA\n");
        sb.append("=========================================\n\n");
        sb.append("Total Students: ").append(studentService.getStudentCount()).append("\n\n");
        
        List<Student> students = studentService.getAllStudents();
        sb.append(String.format("%-12s %-25s %-12s %-10s\n", 
                 "ID", "Name", "Department", "Batch"));
        sb.append("----------------------------------------------------\n");
        
        for (Student s : students) {
            sb.append(String.format("%-12s %-25s %-12s %-10s\n",
                     s.getId(), s.getName(), s.getDepartment(), s.getBatch()));
        }
        
        sb.append("\n--- End of Report ---\n");
        return sb.toString();
    }

    public String generateTeacherReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("        TEACHER REPORT - ACADEXA\n");
        sb.append("=========================================\n\n");
        sb.append("Total Teachers: ").append(teacherService.getTeacherCount()).append("\n\n");
        
        List<Teacher> teachers = teacherService.getAllTeachers();
        sb.append(String.format("%-8s %-25s %-12s %-20s\n",
                 "ID", "Name", "Department", "Designation"));
        sb.append("--------------------------------------------------------\n");
        
        for (Teacher t : teachers) {
            sb.append(String.format("%-8s %-25s %-12s %-20s\n",
                     t.getId(), t.getName(), t.getDepartment(), t.getDesignation()));
        }
        
        sb.append("\n--- End of Report ---\n");
        return sb.toString();
    }

    public String generateDepartmentReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("     DEPARTMENT REPORT - ACADEXA\n");
        sb.append("=========================================\n\n");
        sb.append("Total Departments: ").append(departmentService.getDepartmentCount()).append("\n\n");
        
        List<Department> departments = departmentService.getAllDepartments();
        for (Department d : departments) {
            sb.append("Department: ").append(d.getDepartmentName()).append("\n");
            sb.append("Code: ").append(d.getDepartmentCode()).append("\n");
            sb.append("Head: ").append(d.getDepartmentHead()).append("\n");
            sb.append("Total Students: ")
              .append(studentService.getStudentCountByDepartment(d.getDepartmentCode())).append("\n");
            sb.append("Total Teachers: ")
              .append(teacherService.getTeacherCountByDepartment(d.getDepartmentCode())).append("\n");
            sb.append("Total Courses: ")
              .append(courseService.getCourseCountByDepartment(d.getDepartmentCode())).append("\n");
            sb.append("---\n");
        }
        
        sb.append("\n--- End of Report ---\n");
        return sb.toString();
    }

    public String generateCourseReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("        COURSE REPORT - ACADEXA\n");
        sb.append("=========================================\n\n");
        sb.append("Total Courses: ").append(courseService.getCourseCount()).append("\n\n");
        
        List<Course> courses = courseService.getAllCourses();
        sb.append(String.format("%-12s %-30s %-6s %-8s %-10s\n",
                 "Code", "Name", "Credit", "Type", "Department"));
        sb.append("---------------------------------------------------------------\n");
        
        for (Course c : courses) {
            sb.append(String.format("%-12s %-30s %-6.1f %-8s %-10s\n",
                     c.getCourseCode(), c.getCourseName(), c.getCredit(),
                     c.getCourseType(), c.getDepartment()));
        }
        
        sb.append("\n--- End of Report ---\n");
        return sb.toString();
    }

    public String generateAttendanceReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("      ATTENDANCE REPORT - ACADEXA\n");
        sb.append("=========================================\n\n");
        sb.append("Total Records: ").append(attendanceService.getTotalRecords()).append("\n\n");
        
        List<Attendance> records = attendanceService.getAllRecords();
        sb.append(String.format("%-12s %-12s %-10s %-10s\n",
                 "Student ID", "Course Code", "Date", "Status"));
        sb.append("------------------------------------------------\n");
        
        for (Attendance a : records) {
            sb.append(String.format("%-12s %-12s %-10s %-10s\n",
                     a.getStudentId(), a.getCourseCode(), 
                     a.getDate().toString(), a.getStatus()));
        }
        
        sb.append("\n--- End of Report ---\n");
        return sb.toString();
    }

    public String generateResultReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("        RESULT REPORT - ACADEXA\n");
        sb.append("=========================================\n\n");
        sb.append("Total Results: ").append(resultService.getResultCount()).append("\n\n");
        
        List<Result> results = resultService.getAllResults();
        sb.append(String.format("%-8s %-10s %-6s %-6s\n",
                 "Student", "Course", "Grade", "GPA"));
        sb.append("----------------------------------------\n");
        
        for (Result r : results) {
            sb.append(String.format("%-8s %-10s %-6s %-6.2f\n",
                     r.getStudentId(), r.getCourseCode(), 
                     r.getGrade(), r.getGradePoint()));
        }
        
        sb.append("\n--- End of Report ---\n");
        return sb.toString();
    }

    public String generateRoomUsageReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("     ROOM USAGE REPORT - ACADEXA\n");
        sb.append("=========================================\n\n");
        sb.append("Total Rooms: ").append(roomService.getRoomCount()).append("\n");
        sb.append("Available: ").append(roomService.getAvailableRoomCount()).append("\n\n");
        
        List<Room> rooms = roomService.getAllRooms();
        for (Room r : rooms) {
            sb.append("Room: ").append(r.getRoomNo())
              .append(" | Floor: ").append(r.getFloor())
              .append(" | Type: ").append(r.getRoomType())
              .append(" | Capacity: ").append(r.getCapacity())
              .append(" | Status: ").append(r.getStatus())
              .append("\n");
        }
        
        sb.append("\n--- End of Report ---\n");
        return sb.toString();
    }

    public String generateRoutineReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("      ROUTINE REPORT - ACADEXA\n");
        sb.append("=========================================\n\n");
        sb.append("Total Entries: ").append(routineService.getRoutineCount()).append("\n\n");
        
        List<Routine> routines = routineService.getAllRoutines();
        for (Routine r : routines) {
            sb.append(r.getDay()).append(" | ")
              .append(r.getStartTime()).append("-").append(r.getEndTime()).append(" | ")
              .append(r.getCourseCode()).append(" | ")
              .append("Batch: ").append(r.getBatch()).append(" | ")
              .append("Room: ").append(r.getRoomNo()).append(" | ")
              .append("Teacher: ").append(r.getTeacherId())
              .append("\n");
        }
        
        sb.append("\n--- End of Report ---\n");
        return sb.toString();
    }

    public String generateHelpingZoneReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("    HELPING ZONE REPORT - ACADEXA\n");
        sb.append("=========================================\n\n");
        sb.append("Total Requests: ").append(helpingZoneService.getTotalRequests()).append("\n");
        sb.append("Pending: ").append(helpingZoneService.getPendingCount()).append("\n");
        sb.append("In Progress: ").append(helpingZoneService.getInProgressCount()).append("\n");
        sb.append("Resolved: ").append(helpingZoneService.getResolvedCount()).append("\n");
        sb.append("Rejected: ").append(helpingZoneService.getRejectedCount()).append("\n\n");
        
        List<HelpingRequest> requests = helpingZoneService.getAllRequests();
        sb.append(String.format("%-8s %-12s %-20s %-12s\n",
                 "ID", "Student ID", "Subject", "Status"));
        sb.append("------------------------------------------------\n");
        
        for (HelpingRequest r : requests) {
            sb.append(String.format("%-8s %-12s %-20s %-12s\n",
                     r.getRequestId(), r.getStudentId(), 
                     r.getSubject(), r.getStatus()));
        }
        
        sb.append("\n--- End of Report ---\n");
        return sb.toString();
    }
}
