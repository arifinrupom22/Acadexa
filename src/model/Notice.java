/*
 * Acadexa – Smart University Management System (ACADEXA)
 * Notice.java - Notice model class
 * OOP Concept: Encapsulation - Private fields, public getters/setters
 */

package model;

import java.io.Serializable;
import java.time.LocalDate;

public class Notice implements Serializable {
    
    private static final long serialVersionUID = 1L;

    // Private fields
    private String noticeId;        // Unique notice ID
    private String title;           // Notice title
    private String description;     // Notice description/content
    private LocalDate publishDate;  // Date of publication
    private String publishedBy;     // Person who published

    /**
     * Default constructor.
     */
    public Notice() {
        this.noticeId = "";
        this.title = "";
        this.description = "";
        this.publishDate = LocalDate.now();
        this.publishedBy = "";
    }

    /**
     * Parameterized constructor.
     */
    public Notice(String noticeId, String title, String description, 
                  LocalDate publishDate, String publishedBy) {
        this.noticeId = noticeId;
        this.title = title;
        this.description = description;
        this.publishDate = publishDate;
        this.publishedBy = publishedBy;
    }

    // ============ Getters and Setters ============

    public String getNoticeId() {
        return noticeId;
    }

    public void setNoticeId(String noticeId) {
        this.noticeId = noticeId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(LocalDate publishDate) {
        this.publishDate = publishDate;
    }

    public String getPublishedBy() {
        return publishedBy;
    }

    public void setPublishedBy(String publishedBy) {
        this.publishedBy = publishedBy;
    }

    /**
     * Checks if this notice is new (published within the last 7 days).
     */
    public boolean isNew() {
        return publishDate != null && 
               publishDate.isAfter(LocalDate.now().minusDays(7));
    }

    @Override
    public String toString() {
        return title + " (" + publishDate + ")";
    }
}
