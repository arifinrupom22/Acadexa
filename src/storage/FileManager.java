/*
 * Acadexa – Smart University Management System (ACADEXA)
 * FileManager.java - Handles all file I/O operations using Java serialization
 * 
 * OOP Concepts:
 * - Exception Handling: try-catch-finally, throws
 * - File Handling: Java file I/O with serialization
 * - ArrayList Collections: Storing and retrieving lists
 */

package storage;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    // Data directory path - automatically created in project directory
    private static final String DATA_DIR = "data";

    /**
     * Static block to create the data directory when the class is loaded.
     * Ensures the data folder exists before any file operations.
     */
    static {
        File dataDir = new File(DATA_DIR);
        if (!dataDir.exists()) {
            dataDir.mkdirs();
        }
    }

    /**
     * Returns the full file path for a given filename.
     * @param fileName Name of the data file
     * @return Full path string
     */
    private static String getFilePath(String fileName) {
        return DATA_DIR + File.separator + fileName;
    }

    /**
     * Saves an ArrayList of objects to a file using serialization.
     * 
     * OOP Concept: File Handling - Writing objects to file
     * OOP Concept: Exception Handling - try-with-resources
     * 
     * @param list     The ArrayList to save
     * @param fileName The target filename
     * @param <T>      The type of objects in the list
     */
    public static <T extends Serializable> void saveToFile(List<T> list, String fileName) {
        // try-with-resources - automatically closes resources
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(getFilePath(fileName)))) {
            oos.writeObject(list);
        } catch (FileNotFoundException e) {
            // Handle missing file
            System.err.println("File not found: " + fileName + " - " + e.getMessage());
        } catch (IOException e) {
            // Handle I/O errors
            System.err.println("Error saving to file: " + fileName + " - " + e.getMessage());
        }
    }

    /**
     * Loads an ArrayList of objects from a file using deserialization.
     * 
     * OOP Concept: File Handling - Reading objects from file
     * OOP Concept: Exception Handling - try-catch with multiple catch blocks
     * 
     * @param fileName The source filename
     * @param <T>      The type of objects in the list
     * @return ArrayList of deserialized objects, or empty list on error
     */
    @SuppressWarnings("unchecked")
    public static <T extends Serializable> List<T> loadFromFile(String fileName) {
        File file = new File(getFilePath(fileName));
        
        // Check if file exists before trying to read
        if (!file.exists()) {
            return new ArrayList<>();
        }

        // try-with-resources for automatic resource management
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(file))) {
            Object obj = ois.readObject();
            if (obj instanceof List) {
                return (List<T>) obj;
            }
            return new ArrayList<>();
        } catch (FileNotFoundException e) {
            // File not found - return empty list
            System.err.println("Data file not found: " + fileName);
            return new ArrayList<>();
        } catch (IOException e) {
            // Handle corrupted file or I/O errors
            System.err.println("Error reading file: " + fileName + " - " + e.getMessage()
                + ". Creating new data file.");
            return new ArrayList<>();
        } catch (ClassNotFoundException e) {
            // Handle class not found during deserialization
            System.err.println("Class not found when reading: " + fileName + " - " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Checks if a data file exists.
     * @param fileName The filename to check
     * @return true if the file exists
     */
    public static boolean fileExists(String fileName) {
        return new File(getFilePath(fileName)).exists();
    }

    /**
     * Deletes a data file.
     * @param fileName The filename to delete
     * @return true if deletion was successful
     */
    public static boolean deleteFile(String fileName) {
        File file = new File(getFilePath(fileName));
        return file.exists() && file.delete();
    }

    /**
     * Returns the size of a data file in bytes.
     * @param fileName The filename
     * @return File size in bytes, or 0 if file doesn't exist
     */
    public static long getFileSize(String fileName) {
        File file = new File(getFilePath(fileName));
        if (file.exists()) {
            return file.length();
        }
        return 0;
    }

    /**
     * Appends a single serializable object to an existing file.
     * Loads existing data, adds the new object, and saves back.
     * 
     * @param item     The object to add
     * @param fileName The target filename
     * @param <T>      The type of object
     */
    public static <T extends Serializable> void appendToFile(T item, String fileName) {
        List<T> list = loadFromFile(fileName);
        list.add(item);
        saveToFile(list, fileName);
    }
}
