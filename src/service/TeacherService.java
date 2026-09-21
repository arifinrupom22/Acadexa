/*
 * Acadexa – Smart University Management System (ACADEXA)
 * TeacherService.java - Business logic for teacher management
 * OOP Concepts: ArrayList, Exception Handling, File Handling
 */

package service;

import exception.DuplicateTeacherException;
import exception.InvalidInputException;
import model.Teacher;
import storage.FileManager;
import util.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TeacherService {

    private static final String FILE_NAME = "Teacher.dat";
    private List<Teacher> teachers;

    public TeacherService() {
        this.teachers = new ArrayList<>(FileManager.loadFromFile(FILE_NAME));
    }

    public List<Teacher> getAllTeachers() {
        return new ArrayList<>(teachers);
    }

    public void addTeacher(Teacher teacher) 
            throws DuplicateTeacherException, InvalidInputException {
        if (Validator.isEmpty(teacher.getId())) {
            throw new InvalidInputException("Teacher ID is required.");
        }
        if (Validator.isEmpty(teacher.getName())) {
            throw new InvalidInputException("Teacher name is required.");
        }
        if (Validator.isEmpty(teacher.getDepartment())) {
            throw new InvalidInputException("Department is required.");
        }

        for (Teacher t : teachers) {
            if (t.getId().equals(teacher.getId())) {
                throw new DuplicateTeacherException(
                    "Teacher with ID " + teacher.getId() + " already exists.");
            }
        }

        teachers.add(teacher);
        saveData();
    }

    public void updateTeacher(String id, Teacher updated) throws InvalidInputException {
        for (int i = 0; i < teachers.size(); i++) {
            if (teachers.get(i).getId().equals(id)) {
                Teacher t = teachers.get(i);
                t.setName(updated.getName());
                t.setEmail(updated.getEmail());
                t.setPhone(updated.getPhone());
                t.setDepartment(updated.getDepartment());
                t.setDesignation(updated.getDesignation());
                t.setSalary(updated.getSalary());
                saveData();
                return;
            }
        }
        throw new InvalidInputException("Teacher not found with ID: " + id);
    }

    public void deleteTeacher(String id) throws InvalidInputException {
        boolean removed = teachers.removeIf(t -> t.getId().equals(id));
        if (removed) {
            saveData();
        } else {
            throw new InvalidInputException("Teacher not found with ID: " + id);
        }
    }

    public Teacher searchTeacher(String id) throws InvalidInputException {
        for (Teacher t : teachers) {
            if (t.getId().equals(id)) {
                return t;
            }
        }
        throw new InvalidInputException("Teacher not found with ID: " + id);
    }

    public List<Teacher> searchByName(String name) {
        return teachers.stream()
            .filter(t -> t.getName().toLowerCase().contains(name.toLowerCase()))
            .collect(Collectors.toList());
    }

    public List<Teacher> getTeachersByDepartment(String department) {
        return teachers.stream()
            .filter(t -> t.getDepartment().equalsIgnoreCase(department))
            .collect(Collectors.toList());
    }

    public int getTeacherCount() {
        return teachers.size();
    }

    public int getTeacherCountByDepartment(String department) {
        return (int) teachers.stream()
            .filter(t -> t.getDepartment().equalsIgnoreCase(department))
            .count();
    }

    private void saveData() {
        FileManager.saveToFile(teachers, FILE_NAME);
    }
}
