/*
 * Acadexa – Smart University Management System (ACADEXA)
 * TeacherProfile.java - Model for the public faculty / teacher profile pages
 *
 * This class stores everything shown on the Acadexa website teacher profile
 * pages: biography, education, experience, research interests, supervisions,
 * projects, memberships, awards, publications and contact information.
 *
 * OOP Concepts:
 * - Encapsulation: All fields are private with public getters/setters
 * - Constructor: Parameterized constructor for core information
 * - Method Chaining: Setters return "this" (fluent style) for compact data setup
 */

package model;

import java.io.Serializable;

public class TeacherProfile implements Serializable {

    private static final long serialVersionUID = 1L;

    // ============ Private Fields (Encapsulation) ============
    private String id;            // Unique profile id used for navigation
    private String name;          // Full name
    private String designation;   // e.g. Assistant Professor, Technical Officer
    private String department;    // Full department name
    private String departmentKey; // Department code (CSE, EEE, TEX, IPE, FDAE)
    private String email;         // Official email
    private String phone;         // Mobile number
    private String workstation;   // e.g. AC-211, C-03
    private String joiningDate;   // Joining date at Acadexa
    private String biography;     // Biography paragraph

    // Tabular data - each String[] is one row
    private String[][] education;     // Degree | Major | Institute | Country | Year
    private String[][] experience;    // Title | Organization | Location | From | To
    private String[][] interests;     // Subject | Description | Goal / Target
    private String[][] supervisions;  // Level | Title | Student | Research Area | Status
    private String[][] projects;      // Project | Subject | Fund | From | To | Status | Collaboration
    private String[][] memberships;   // Name | Type | From | Expires
    private String[][] awards;        // Type | Title | Year | Country | Description
    private String[][] publications;  // Type | Title

    // ============ Constructors ============

    /** Default constructor. */
    public TeacherProfile() {
    }

    /** Parameterized constructor with core information. */
    public TeacherProfile(String id, String name, String designation, String email, String department) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.email = email;
        this.department = department;
    }

    // ============ Fluent Setters (return this for chaining) ============

    public TeacherProfile setPhone(String phone) { this.phone = phone; return this; }
    public TeacherProfile setWorkstation(String workstation) { this.workstation = workstation; return this; }
    public TeacherProfile setJoiningDate(String joiningDate) { this.joiningDate = joiningDate; return this; }
    public TeacherProfile setBiography(String biography) { this.biography = biography; return this; }
    public TeacherProfile setDepartmentKey(String departmentKey) { this.departmentKey = departmentKey; return this; }
    public TeacherProfile setEducation(String[][] v) { this.education = v; return this; }
    public TeacherProfile setExperience(String[][] v) { this.experience = v; return this; }
    public TeacherProfile setInterests(String[][] v) { this.interests = v; return this; }
    public TeacherProfile setSupervisions(String[][] v) { this.supervisions = v; return this; }
    public TeacherProfile setProjects(String[][] v) { this.projects = v; return this; }
    public TeacherProfile setMemberships(String[][] v) { this.memberships = v; return this; }
    public TeacherProfile setAwards(String[][] v) { this.awards = v; return this; }
    public TeacherProfile setPublications(String[][] v) { this.publications = v; return this; }

    // ============ Getters ============

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDesignation() { return designation; }
    public String getDepartment() { return department; }
    public String getDepartmentKey() { return departmentKey; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getWorkstation() { return workstation; }
    public String getJoiningDate() { return joiningDate; }
    public String getBiography() { return biography; }
    public String[][] getEducation() { return education; }
    public String[][] getExperience() { return experience; }
    public String[][] getInterests() { return interests; }
    public String[][] getSupervisions() { return supervisions; }
    public String[][] getProjects() { return projects; }
    public String[][] getMemberships() { return memberships; }
    public String[][] getAwards() { return awards; }
    public String[][] getPublications() { return publications; }
}
