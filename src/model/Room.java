/*
 * Acadexa – Smart University Management System (ACADEXA)
 * Room.java - Room model class for classroom management
 * OOP Concept: Encapsulation - Private fields, public getters/setters
 */

package model;

import java.io.Serializable;

public class Room implements Serializable {
    
    private static final long serialVersionUID = 1L;

    // Private fields
    private String roomNo;       // Room number
    private int floor;           // Floor number
    private int capacity;        // Maximum capacity
    private String roomType;     // Theory Room, Computer Lab, Electrical Lab, Textile Lab
    private String status;       // Available, Occupied, Maintenance

    /**
     * Default constructor.
     */
    public Room() {
        this.roomNo = "";
        this.floor = 1;
        this.capacity = 0;
        this.roomType = "Theory Room";
        this.status = "Available";
    }

    /**
     * Parameterized constructor.
     */
    public Room(String roomNo, int floor, int capacity, String roomType, String status) {
        this.roomNo = roomNo;
        this.floor = floor;
        this.capacity = capacity;
        this.roomType = roomType;
        this.status = status;
    }

    // ============ Getters and Setters ============

    public String getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity > 0) {
            this.capacity = capacity;
        }
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Room " + roomNo + " (" + roomType + ")";
    }
}
