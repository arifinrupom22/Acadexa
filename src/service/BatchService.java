/*
 * Acadexa – Smart University Management System (ACADEXA)
 * BatchService.java - Business logic for batch management
 * OOP Concepts: ArrayList, Exception Handling, File Handling
 */

package service;

import exception.InvalidInputException;
import model.Batch;
import model.Student;
import storage.FileManager;
import util.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class BatchService {

    private static final String FILE_NAME = "Batch.dat";
    private List<Batch> batches;

    public BatchService() {
        this.batches = new ArrayList<>(FileManager.loadFromFile(FILE_NAME));
    }

    public List<Batch> getAllBatches() {
        return new ArrayList<>(batches);
    }

    public void addBatch(Batch batch) throws InvalidInputException {
        if (Validator.isEmpty(batch.getBatchId())) {
            throw new InvalidInputException("Batch ID is required.");
        }
        if (Validator.isEmpty(batch.getDepartment())) {
            throw new InvalidInputException("Department is required.");
        }

        for (Batch b : batches) {
            if (b.getBatchId().equals(batch.getBatchId())) {
                throw new InvalidInputException("Batch ID already exists.");
            }
        }

        batches.add(batch);
        saveData();
    }

    public void updateBatch(String id, Batch updated) throws InvalidInputException {
        for (Batch batch : batches) {
            if (batch.getBatchId().equals(id)) {
                batch.setDepartment(updated.getDepartment());
                batch.setSemester(updated.getSemester());
                batch.setTheorySection(updated.getTheorySection());
                batch.setLabSection(updated.getLabSection());
                batch.setTotalStudents(updated.getTotalStudents());
                saveData();
                return;
            }
        }
        throw new InvalidInputException("Batch not found with ID: " + id);
    }

    public void deleteBatch(String id) throws InvalidInputException {
        boolean removed = batches.removeIf(b -> b.getBatchId().equals(id));
        if (removed) {
            saveData();
        } else {
            throw new InvalidInputException("Batch not found with ID: " + id);
        }
    }

    public Batch getBatchById(String id) {
        for (Batch b : batches) {
            if (b.getBatchId().equals(id)) {
                return b;
            }
        }
        return null;
    }

    public List<Batch> getBatchesByDepartment(String department) {
        return batches.stream()
            .filter(b -> b.getDepartment().equalsIgnoreCase(department))
            .collect(Collectors.toList());
    }

    public void assignCC1(String batchId, String teacherId) throws InvalidInputException {
        for (Batch b : batches) {
            if (b.getBatchId().equals(batchId)) {
                b.setCc1Id(teacherId);
                saveData();
                return;
            }
        }
        throw new InvalidInputException("Batch not found with ID: " + batchId);
    }

    public void assignCC2(String batchId, String teacherId) throws InvalidInputException {
        for (Batch b : batches) {
            if (b.getBatchId().equals(batchId)) {
                b.setCc2Id(teacherId);
                saveData();
                return;
            }
        }
        throw new InvalidInputException("Batch not found with ID: " + batchId);
    }

    public void removeCC1(String batchId) throws InvalidInputException {
        for (Batch b : batches) {
            if (b.getBatchId().equals(batchId)) {
                b.setCc1Id("");
                saveData();
                return;
            }
        }
        throw new InvalidInputException("Batch not found with ID: " + batchId);
    }

    public void removeCC2(String batchId) throws InvalidInputException {
        for (Batch b : batches) {
            if (b.getBatchId().equals(batchId)) {
                b.setCc2Id("");
                saveData();
                return;
            }
        }
        throw new InvalidInputException("Batch not found with ID: " + batchId);
    }

    public int getBatchCount() {
        return batches.size();
    }

    private void saveData() {
        FileManager.saveToFile(batches, FILE_NAME);
    }
}
