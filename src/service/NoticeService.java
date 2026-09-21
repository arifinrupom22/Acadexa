/*
 * Acadexa – Smart University Management System (ACADEXA)
 * NoticeService.java - Business logic for notice management
 * OOP Concepts: ArrayList, Exception Handling, File Handling
 */

package service;

import exception.InvalidInputException;
import model.Notice;
import storage.FileManager;
import util.Validator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class NoticeService {

    private static final String FILE_NAME = "Notice.dat";
    private List<Notice> notices;

    public NoticeService() {
        this.notices = new ArrayList<>(FileManager.loadFromFile(FILE_NAME));
    }

    public List<Notice> getAllNotices() {
        return new ArrayList<>(notices);
    }

    public void addNotice(Notice notice) throws InvalidInputException {
        if (Validator.isEmpty(notice.getTitle())) {
            throw new InvalidInputException("Notice title is required.");
        }
        if (Validator.isEmpty(notice.getDescription())) {
            throw new InvalidInputException("Notice description is required.");
        }

        notices.add(notice);
        saveData();
    }

    public void updateNotice(String id, Notice updated) throws InvalidInputException {
        for (Notice n : notices) {
            if (n.getNoticeId().equals(id)) {
                n.setTitle(updated.getTitle());
                n.setDescription(updated.getDescription());
                n.setPublishDate(updated.getPublishDate());
                n.setPublishedBy(updated.getPublishedBy());
                saveData();
                return;
            }
        }
        throw new InvalidInputException("Notice not found with ID: " + id);
    }

    public void deleteNotice(String id) throws InvalidInputException {
        boolean removed = notices.removeIf(n -> n.getNoticeId().equals(id));
        if (removed) {
            saveData();
        } else {
            throw new InvalidInputException("Notice not found with ID: " + id);
        }
    }

    public List<Notice> searchNotices(String keyword) {
        return notices.stream()
            .filter(n -> n.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                         n.getDescription().toLowerCase().contains(keyword.toLowerCase()))
            .collect(Collectors.toList());
    }

    public List<Notice> getRecentNotices(int count) {
        return notices.stream()
            .sorted((a, b) -> b.getPublishDate().compareTo(a.getPublishDate()))
            .limit(count)
            .collect(Collectors.toList());
    }

    public int getNoticeCount() {
        return notices.size();
    }

    private void saveData() {
        FileManager.saveToFile(notices, FILE_NAME);
    }
}
