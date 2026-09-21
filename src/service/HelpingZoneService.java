/*
 * Acadexa – Smart University Management System (ACADEXA)
 * HelpingZoneService.java - Business logic for Helping Zone management
 * OOP Concepts: ArrayList, Exception Handling, File Handling
 */

package service;

import exception.InvalidInputException;
import model.HelpingRequest;
import storage.FileManager;
import util.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class HelpingZoneService {

    private static final String FILE_NAME = "HelpingRequest.dat";
    private List<HelpingRequest> requests;

    public HelpingZoneService() {
        this.requests = new ArrayList<>(FileManager.loadFromFile(FILE_NAME));
    }

    public List<HelpingRequest> getAllRequests() {
        return new ArrayList<>(requests);
    }

    public void addRequest(HelpingRequest request) throws InvalidInputException {
        if (Validator.isEmpty(request.getSubject())) {
            throw new InvalidInputException("Subject is required.");
        }
        if (Validator.isEmpty(request.getDescription())) {
            throw new InvalidInputException("Description is required.");
        }
        if (Validator.isEmpty(request.getCategory())) {
            throw new InvalidInputException("Category is required.");
        }

        requests.add(request);
        saveData();
    }

    public void updateStatus(String requestId, String status) throws InvalidInputException {
        for (HelpingRequest r : requests) {
            if (r.getRequestId().equals(requestId)) {
                r.setStatus(status);
                saveData();
                return;
            }
        }
        throw new InvalidInputException("Request not found with ID: " + requestId);
    }

    public void replyToRequest(String requestId, String reply, String repliedBy) 
            throws InvalidInputException {
        for (HelpingRequest r : requests) {
            if (r.getRequestId().equals(requestId)) {
                r.setReply(reply);
                r.setRepliedBy(repliedBy);
                r.setStatus("In Progress");
                saveData();
                return;
            }
        }
        throw new InvalidInputException("Request not found with ID: " + requestId);
    }

    public void markResolved(String requestId) throws InvalidInputException {
        for (HelpingRequest r : requests) {
            if (r.getRequestId().equals(requestId)) {
                r.setStatus("Resolved");
                saveData();
                return;
            }
        }
        throw new InvalidInputException("Request not found with ID: " + requestId);
    }

    public List<HelpingRequest> getRequestsByStudent(String studentId) {
        return requests.stream()
            .filter(r -> r.getStudentId().equals(studentId))
            .collect(Collectors.toList());
    }

    public List<HelpingRequest> getRequestsByStatus(String status) {
        return requests.stream()
            .filter(r -> r.getStatus().equalsIgnoreCase(status))
            .collect(Collectors.toList());
    }

    public List<HelpingRequest> getRequestsByCategory(String category) {
        return requests.stream()
            .filter(r -> r.getCategory().equalsIgnoreCase(category))
            .collect(Collectors.toList());
    }

    public int getTotalRequests() {
        return requests.size();
    }

    public int getPendingCount() {
        return (int) requests.stream()
            .filter(r -> r.getStatus().equals("Pending"))
            .count();
    }

    public int getInProgressCount() {
        return (int) requests.stream()
            .filter(r -> r.getStatus().equals("In Progress"))
            .count();
    }

    public int getResolvedCount() {
        return (int) requests.stream()
            .filter(r -> r.getStatus().equals("Resolved"))
            .count();
    }

    public int getRejectedCount() {
        return (int) requests.stream()
            .filter(r -> r.getStatus().equals("Rejected"))
            .count();
    }

    private void saveData() {
        FileManager.saveToFile(requests, FILE_NAME);
    }
}
