/*
 * Acadexa – Smart University Management System (ACADEXA)
 * DepartmentService.java - Business logic for department management
 * OOP Concepts: ArrayList, Exception Handling, File Handling
 */

package service;

import exception.InvalidInputException;
import model.Department;
import storage.FileManager;
import util.Validator;

import java.util.ArrayList;
import java.util.List;

public class DepartmentService {

    private static final String FILE_NAME = "Department.dat";
    private List<Department> departments;

    public DepartmentService() {
        this.departments = new ArrayList<>(FileManager.loadFromFile(FILE_NAME));
    }

    public List<Department> getAllDepartments() {
        return new ArrayList<>(departments);
    }

    public void addDepartment(Department department) throws InvalidInputException {
        if (Validator.isEmpty(department.getDepartmentId())) {
            throw new InvalidInputException("Department ID is required.");
        }
        if (Validator.isEmpty(department.getDepartmentName())) {
            throw new InvalidInputException("Department name is required.");
        }
        if (Validator.isEmpty(department.getDepartmentCode())) {
            throw new InvalidInputException("Department code is required.");
        }

        for (Department d : departments) {
            if (d.getDepartmentId().equals(department.getDepartmentId())) {
                throw new InvalidInputException("Department ID already exists.");
            }
        }

        departments.add(department);
        saveData();
    }

    public void updateDepartment(String id, Department updated) throws InvalidInputException {
        for (int i = 0; i < departments.size(); i++) {
            if (departments.get(i).getDepartmentId().equals(id)) {
                Department d = departments.get(i);
                d.setDepartmentName(updated.getDepartmentName());
                d.setDepartmentCode(updated.getDepartmentCode());
                d.setDepartmentHead(updated.getDepartmentHead());
                saveData();
                return;
            }
        }
        throw new InvalidInputException("Department not found with ID: " + id);
    }

    public void deleteDepartment(String id) throws InvalidInputException {
        boolean removed = departments.removeIf(d -> d.getDepartmentId().equals(id));
        if (removed) {
            saveData();
        } else {
            throw new InvalidInputException("Department not found with ID: " + id);
        }
    }

    public Department getDepartmentByCode(String code) {
        for (Department d : departments) {
            if (d.getDepartmentCode().equalsIgnoreCase(code)) {
                return d;
            }
        }
        return null;
    }

    public int getDepartmentCount() {
        return departments.size();
    }

    private void saveData() {
        FileManager.saveToFile(departments, FILE_NAME);
    }
}
