/*
 * Acadexa – Smart University Management System (ACADEXA)
 * RoomService.java - Business logic for room management
 * OOP Concepts: ArrayList, Exception Handling, File Handling
 */

package service;

import exception.InvalidInputException;
import model.Room;
import storage.FileManager;
import util.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RoomService {

    private static final String FILE_NAME = "Room.dat";
    private List<Room> rooms;

    public RoomService() {
        this.rooms = new ArrayList<>(FileManager.loadFromFile(FILE_NAME));
    }

    public List<Room> getAllRooms() {
        return new ArrayList<>(rooms);
    }

    public void addRoom(Room room) throws InvalidInputException {
        if (Validator.isEmpty(room.getRoomNo())) {
            throw new InvalidInputException("Room number is required.");
        }
        if (room.getCapacity() <= 0) {
            throw new InvalidInputException("Capacity must be greater than 0.");
        }

        for (Room r : rooms) {
            if (r.getRoomNo().equals(room.getRoomNo())) {
                throw new InvalidInputException("Room " + room.getRoomNo() + " already exists.");
            }
        }

        rooms.add(room);
        saveData();
    }

    public void updateRoom(String roomNo, Room updated) throws InvalidInputException {
        for (Room r : rooms) {
            if (r.getRoomNo().equals(roomNo)) {
                r.setFloor(updated.getFloor());
                r.setCapacity(updated.getCapacity());
                r.setRoomType(updated.getRoomType());
                r.setStatus(updated.getStatus());
                saveData();
                return;
            }
        }
        throw new InvalidInputException("Room not found: " + roomNo);
    }

    public void deleteRoom(String roomNo) throws InvalidInputException {
        boolean removed = rooms.removeIf(r -> r.getRoomNo().equals(roomNo));
        if (removed) {
            saveData();
        } else {
            throw new InvalidInputException("Room not found: " + roomNo);
        }
    }

    public void setRoomStatus(String roomNo, String status) throws InvalidInputException {
        for (Room r : rooms) {
            if (r.getRoomNo().equals(roomNo)) {
                r.setStatus(status);
                saveData();
                return;
            }
        }
        throw new InvalidInputException("Room not found: " + roomNo);
    }

    public List<Room> getAvailableRooms() {
        return rooms.stream()
            .filter(r -> r.getStatus().equals("Available"))
            .collect(Collectors.toList());
    }

    public List<Room> getOccupiedRooms() {
        return rooms.stream()
            .filter(r -> r.getStatus().equals("Occupied"))
            .collect(Collectors.toList());
    }

    public List<Room> getRoomsByType(String roomType) {
        return rooms.stream()
            .filter(r -> r.getRoomType().equalsIgnoreCase(roomType))
            .collect(Collectors.toList());
    }

    public int getRoomCount() {
        return rooms.size();
    }

    public int getAvailableRoomCount() {
        return (int) rooms.stream()
            .filter(r -> r.getStatus().equals("Available"))
            .count();
    }

    private void saveData() {
        FileManager.saveToFile(rooms, FILE_NAME);
    }
}
