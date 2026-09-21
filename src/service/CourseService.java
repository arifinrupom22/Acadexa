/*
 * Acadexa – Smart University Management System (ACADEXA)
 * CourseService.java - Business logic for course management
 * OOP Concepts: ArrayList, Exception Handling, File Handling
 */

package service;

import exception.InvalidInputException;
import model.Course;
import storage.FileManager;
import util.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CourseService {

    private static final String FILE_NAME = "Course.dat";
    private List<Course> courses;

    public CourseService() {
        this.courses = new ArrayList<>(FileManager.loadFromFile(FILE_NAME));
    }

    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }

    public void addCourse(Course course) throws InvalidInputException {
        if (Validator.isEmpty(course.getCourseCode())) {
            throw new InvalidInputException("Course code is required.");
        }
        if (Validator.isEmpty(course.getCourseName())) {
            throw new InvalidInputException("Course name is required.");
        }
        if (!Validator.isValidCredit(course.getCredit())) {
            throw new InvalidInputException("Credit must be between 0.5 and 4.0.");
        }

        for (Course c : courses) {
            if (c.getCourseCode().equalsIgnoreCase(course.getCourseCode())) {
                throw new InvalidInputException("Course code already exists.");
            }
        }

        courses.add(course);
        saveData();
    }

    public void updateCourse(String code, Course updated) throws InvalidInputException {
        for (Course c : courses) {
            if (c.getCourseCode().equalsIgnoreCase(code)) {
                c.setCourseName(updated.getCourseName());
                c.setCredit(updated.getCredit());
                c.setCourseType(updated.getCourseType());
                c.setSemester(updated.getSemester());
                c.setDepartment(updated.getDepartment());
                c.setAssignedTeacher(updated.getAssignedTeacher());
                saveData();
                return;
            }
        }
        throw new InvalidInputException("Course not found with code: " + code);
    }

    public void deleteCourse(String code) throws InvalidInputException {
        boolean removed = courses.removeIf(c -> c.getCourseCode().equalsIgnoreCase(code));
        if (removed) {
            saveData();
        } else {
            throw new InvalidInputException("Course not found with code: " + code);
        }
    }

    public Course searchCourse(String code) throws InvalidInputException {
        for (Course c : courses) {
            if (c.getCourseCode().equalsIgnoreCase(code)) {
                return c;
            }
        }
        throw new InvalidInputException("Course not found with code: " + code);
    }

    public List<Course> getCoursesByDepartment(String department) {
        return courses.stream()
            .filter(c -> c.getDepartment().equalsIgnoreCase(department))
            .collect(Collectors.toList());
    }

    public List<Course> getCoursesByTeacher(String teacherId) {
        return courses.stream()
            .filter(c -> c.getAssignedTeacher().equals(teacherId))
            .collect(Collectors.toList());
    }

    public List<Course> getCoursesBySemester(String semester) {
        return courses.stream()
            .filter(c -> c.getSemester().equals(semester))
            .collect(Collectors.toList());
    }

    public void assignTeacher(String courseCode, String teacherId) throws InvalidInputException {
        for (Course c : courses) {
            if (c.getCourseCode().equalsIgnoreCase(courseCode)) {
                c.setAssignedTeacher(teacherId);
                saveData();
                return;
            }
        }
        throw new InvalidInputException("Course not found with code: " + courseCode);
    }

    public int getCourseCount() {
        return courses.size();
    }

    public int getCourseCountByDepartment(String department) {
        return (int) courses.stream()
            .filter(c -> c.getDepartment().equalsIgnoreCase(department))
            .count();
    }

    private void saveData() {
        FileManager.saveToFile(courses, FILE_NAME);
    }
}
