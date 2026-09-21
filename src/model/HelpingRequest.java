/*
 * Acadexa – Smart University Management System (ACADEXA)
 * HelpingRequest.java - Helping Zone request model class
 * OOP Concept: Encapsulation - Private fields, public getters/setters
 */

package model;

import java.io.Serializable;
import java.time.LocalDate;

public class HelpingRequest implements Serializable {
    
    private static final long serialVersionUID = 1L;

    // Private fields
    private String requestId;       // Unique request ID
    private String studentId;       // Student who submitted
    private String category;        // Category (Academic, Routine, Exam, Lab, Fee, Scholarship, Others)
    private String subject;         // Subject of the request
    private String description;     // Detailed description
    private LocalDate submissionDate; // Date of submission
    private String status;          // Pending, In Progress, Resolved, Rejected
    private String reply;           // Teacher/Admin reply
    private String repliedBy;       // Who replied

    /**
     * Default constructor.
     */
    public HelpingRequest() {
        this.requestId = "";
        this.studentId = "";
        this.category = "Others";
        this.subject = "";
        this.description = "";
        this.submissionDate = LocalDate.now();
        this.status = "Pending";
        this.reply = "";
        this.repliedBy = "";
    }

    /**
     * Parameterized constructor.
     */
    public HelpingRequest(String requestId, String studentId, String category,
                          String subject, String description) {
        this.requestId = requestId;
        this.studentId = studentId;
        this.category = category;
        this.subject = subject;
        this.description = description;
        this.submissionDate = LocalDate.now();
        this.status = "Pending";
        this.reply = "";
        this.repliedBy = "";
    }

    // ============ Getters and Setters ============

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getSubmissionDate() {
        return submissionDate;
    }

    public void setSubmissionDate(LocalDate submissionDate) {
        this.submissionDate = submissionDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReply() {
        return reply;
    }

    public void setReply(String reply) {
        this.reply = reply;
    }

    public String getRepliedBy() {
        return repliedBy;
    }

    public void setRepliedBy(String repliedBy) {
        this.repliedBy = repliedBy;
    }

    @Override
    public String toString() {
        return subject + " (" + status + ")";
    }
}
