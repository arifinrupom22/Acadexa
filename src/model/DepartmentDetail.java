/*
 * Acadexa – Smart University Management System (ACADEXA)
 * DepartmentDetail.java - Model for the public academic department pages
 *
 * OOP Concepts:
 * - Encapsulation: Private fields with public getters/setters
 * - ArrayList: Faculty / study-leave / staff are stored in ArrayLists
 * - Object Reference: Holds a TeacherProfile object as the department head
 */

package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDetail implements Serializable {

    private static final long serialVersionUID = 1L;

    // ============ Private Fields (Encapsulation) ============
    private String key;          // CSE, EEE, TEX, IPE, FDAE
    private String name;         // Full name e.g. "Computer Science & Engineering (CSE)"
    private String shortName;    // e.g. "CSE"
    private String tagline;      // "Explore the department overview, ..."
    private String overview;     // Department Overview paragraph
    private String headMessage;  // Message from the Head paragraph

    // Object Reference: the head of the department is a TeacherProfile object
    private TeacherProfile head;

    // ArrayList collections (OOP: ArrayList Collections)
    private List<TeacherProfile> faculty = new ArrayList<>();
    private List<TeacherProfile> studyLeave = new ArrayList<>();
    private List<TeacherProfile> staff = new ArrayList<>();

    // Tabular data
    private String[][] publications;  // Title | Authors | Year
    private String[][] labs;          // Name | Description

    // ============ Getters and Setters ============

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }

    public String getTagline() { return tagline; }
    public void setTagline(String tagline) { this.tagline = tagline; }

    public String getOverview() { return overview; }
    public void setOverview(String overview) { this.overview = overview; }

    public String getHeadMessage() { return headMessage; }
    public void setHeadMessage(String headMessage) { this.headMessage = headMessage; }

    public TeacherProfile getHead() { return head; }
    public void setHead(TeacherProfile head) { this.head = head; }

    public List<TeacherProfile> getFaculty() { return faculty; }
    public List<TeacherProfile> getStudyLeave() { return studyLeave; }
    public List<TeacherProfile> getStaff() { return staff; }

    public String[][] getPublications() { return publications; }
    public void setPublications(String[][] publications) { this.publications = publications; }

    public String[][] getLabs() { return labs; }
    public void setLabs(String[][] labs) { this.labs = labs; }
}
