/*
 * Acadexa – Smart University Management System (ACADEXA)
 * RoutineService.java - Business logic for routine management with conflict detection
 * 
 * OOP Concepts:
 * - Exception Handling: Multiple custom exceptions
 * - ArrayList: Managing routines
 * - Methods: Conflict checking logic
 */

package service;

import exception.BatchConflictException;
import exception.InvalidScheduleException;
import exception.RoomConflictException;
import exception.TeacherConflictException;
import model.Room;
import model.Routine;
import storage.FileManager;
import util.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RoutineService {

    private static final String FILE_NAME = "Routine.dat";
    private static final String ROOM_FILE = "Room.dat";
    private List<Routine> routines;

    public RoutineService() {
        this.routines = new ArrayList<>(FileManager.loadFromFile(FILE_NAME));
    }

    public List<Routine> getAllRoutines() {
        return new ArrayList<>(routines);
    }

    /**
     * Adds a new routine entry with full conflict checking.
     * 
     * OOP Concept: Exception Handling - Multiple throws with custom exceptions
     * 
     * @param routine The routine to add
     * @throws RoomConflictException if room is double-booked
     * @throws TeacherConflictException if teacher has overlapping class
     * @throws BatchConflictException if batch has overlapping class
     * @throws InvalidScheduleException if schedule parameters are invalid
     */
    public void addRoutine(Routine routine) 
            throws RoomConflictException, TeacherConflictException, 
                   BatchConflictException, InvalidScheduleException {

        // Validate inputs
        if (Validator.isEmpty(routine.getRoutineId()) ||
            Validator.isEmpty(routine.getDay()) ||
            Validator.isEmpty(routine.getStartTime()) ||
            Validator.isEmpty(routine.getEndTime())) {
            throw new InvalidScheduleException("All routine fields are required.");
        }

        if (!Validator.isValidDay(routine.getDay())) {
            throw new InvalidScheduleException("Invalid day: " + routine.getDay());
        }

        if (!Validator.isValidTime(routine.getStartTime()) ||
            !Validator.isValidTime(routine.getEndTime())) {
            throw new InvalidScheduleException("Invalid time format. Use HH:MM (24-hour).");
        }

        // Check if start time is before end time
        if (routine.getStartTime().compareTo(routine.getEndTime()) >= 0) {
            throw new InvalidScheduleException("Start time must be before end time.");
        }

        // Check for room conflicts
        for (Routine r : routines) {
            if (r.getRoomNo().equals(routine.getRoomNo()) && 
                r.getDay().equalsIgnoreCase(routine.getDay())) {
                if (timesOverlap(r.getStartTime(), r.getEndTime(), 
                               routine.getStartTime(), routine.getEndTime())) {
                    throw new RoomConflictException(
                        "Room " + routine.getRoomNo() + " is already booked on " + 
                        routine.getDay() + " from " + r.getStartTime() + " to " + r.getEndTime());
                }
            }
        }

        // Check for teacher conflicts
        for (Routine r : routines) {
            if (r.getTeacherId().equals(routine.getTeacherId()) && 
                r.getDay().equalsIgnoreCase(routine.getDay())) {
                if (timesOverlap(r.getStartTime(), r.getEndTime(),
                               routine.getStartTime(), routine.getEndTime())) {
                    throw new TeacherConflictException(
                        "Teacher " + routine.getTeacherId() + " already has a class on " +
                        routine.getDay() + " from " + r.getStartTime() + " to " + r.getEndTime());
                }
            }
        }

        // Check for batch conflicts
        for (Routine r : routines) {
            if (r.getBatch().equals(routine.getBatch()) && 
                r.getDay().equalsIgnoreCase(routine.getDay())) {
                if (timesOverlap(r.getStartTime(), r.getEndTime(),
                               routine.getStartTime(), routine.getEndTime())) {
                    throw new BatchConflictException(
                        "Batch " + routine.getBatch() + " already has a class on " +
                        routine.getDay() + " from " + r.getStartTime() + " to " + r.getEndTime());
                }
            }
        }

        // Check room type suitability for lab courses
        List<Room> rooms = FileManager.loadFromFile(ROOM_FILE);
        String courseType = getCourseTypeFromCode(routine.getCourseCode());
        
        for (Room room : rooms) {
            if (room.getRoomNo().equals(routine.getRoomNo())) {
                if (courseType != null && courseType.equals("Lab")) {
                    if (!room.getRoomType().toLowerCase().contains("lab")) {
                        throw new InvalidScheduleException(
                            "Room " + routine.getRoomNo() + " is not a laboratory room. " +
                            "Lab courses require a laboratory room.");
                    }
                }
                break;
            }
        }

        routines.add(routine);
        saveData();
    }

    /**
     * Updates an existing routine entry.
     */
    public void updateRoutine(String id, Routine updated) 
            throws InvalidScheduleException {
        for (int i = 0; i < routines.size(); i++) {
            if (routines.get(i).getRoutineId().equals(id)) {
                routines.set(i, updated);
                saveData();
                return;
            }
        }
        throw new InvalidScheduleException("Routine not found with ID: " + id);
    }

    public void deleteRoutine(String id) throws InvalidScheduleException {
        boolean removed = routines.removeIf(r -> r.getRoutineId().equals(id));
        if (removed) {
            saveData();
        } else {
            throw new InvalidScheduleException("Routine not found with ID: " + id);
        }
    }

    /**
     * Checks if two time ranges overlap.
     * 
     * OOP Concept: Method - Utility method for time comparison
     * Call by Value: String parameters are passed by value
     * 
     * @param start1 Start time of first class
     * @param end1   End time of first class
     * @param start2 Start time of second class
     * @param end2   End time of second class
     * @return true if the times overlap
     */
    private boolean timesOverlap(String start1, String end1, String start2, String end2) {
        // Call by Value: These string parameters are references passed by value
        // Changing them here won't affect the original variables
        return start1.compareTo(end2) < 0 && start2.compareTo(end1) < 0;
    }

    /**
     * Gets the course type based on course code.
     */
    private String getCourseTypeFromCode(String courseCode) {
        List<model.Course> courses = FileManager.loadFromFile("Course.dat");
        for (model.Course c : courses) {
            if (c.getCourseCode().equalsIgnoreCase(courseCode)) {
                return c.getCourseType();
            }
        }
        return null;
    }

    public List<Routine> getRoutinesByBatch(String batch) {
        return routines.stream()
            .filter(r -> r.getBatch().equalsIgnoreCase(batch))
            .collect(Collectors.toList());
    }

    public List<Routine> getRoutinesByTeacher(String teacherId) {
        return routines.stream()
            .filter(r -> r.getTeacherId().equals(teacherId))
            .collect(Collectors.toList());
    }

    public List<Routine> getRoutinesByDay(String day) {
        return routines.stream()
            .filter(r -> r.getDay().equalsIgnoreCase(day))
            .collect(Collectors.toList());
    }

    public List<Routine> getRoutinesByDepartment(String department) {
        return routines.stream()
            .filter(r -> r.getDepartment().equalsIgnoreCase(department))
            .collect(Collectors.toList());
    }

    public List<Routine> getRoutinesForStudent(String department, String batch, 
                                                String semester, String theorySection, 
                                                String labSection) {
        return routines.stream()
            .filter(r -> r.getDepartment().equalsIgnoreCase(department))
            .filter(r -> r.getBatch().equalsIgnoreCase(batch))
            .filter(r -> r.getSemester().equals(semester))
            .filter(r -> r.getTheorySection().equals(theorySection) || 
                        r.getLabSection().equals(labSection))
            .collect(Collectors.toList());
    }

    public int getRoutineCount() {
        return routines.size();
    }

    private void saveData() {
        FileManager.saveToFile(routines, FILE_NAME);
    }
}
