/*
 * Acadexa – Smart University Management System (ACADEXA)
 * AttendancePanel.java - UI for attendance management
 */

package ui;

import exception.InvalidInputException;
import model.*;
import service.*;
import util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class AttendancePanel extends JPanel {

    private AttendanceService attendanceService;
    private StudentService studentService;
    private CourseService courseService;
    private String userId;
    private String userRole;

    private JTable attendanceTable;
    private DefaultTableModel tableModel;
    private JComboBox<String> courseCombo, batchCombo;
    private JLabel percentageLabel, statusLabel;
    private JProgressBar progressBar;

    // Teacher form references (wired so attendance taking actually works)
    private JComboBox<String> takeCourseCombo;
    private JComboBox<String> takeBatchCombo;

    public AttendancePanel(AttendanceService as, StudentService ss, 
                           CourseService cs, String userId, String role) {
        this.attendanceService = as;
        this.studentService = ss;
        this.courseService = cs;
        this.userId = userId;
        this.userRole = role;

        setLayout(new BorderLayout());
        setBackground(Theme.BG_LIGHT);
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Attendance Management");
        title.setFont(Theme.FONT_DASHBOARD_TITLE);
        title.setForeground(Theme.TEXT_PRIMARY);
        add(title, BorderLayout.NORTH);

        if (role.equals("Student")) {
            add(createStudentView(), BorderLayout.CENTER);
        } else {
            JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
            split.setResizeWeight(0.35);
            split.setBorder(null);
            split.setLeftComponent(createTeacherForm());
            split.setRightComponent(createTableView());
            add(split, BorderLayout.CENTER);
        }
    }

    private JPanel createStudentView() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(20, 20, 20, 20)));

        // Course selection
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        topPanel.setBackground(Color.WHITE);

        topPanel.add(new JLabel("Select Course:"));
        courseCombo = new JComboBox<>();
        courseCombo.addItem("");
        for (Course c : courseService.getAllCourses()) {
            courseCombo.addItem(c.getCourseCode() + " - " + c.getCourseName());
        }
        courseCombo.addActionListener(e -> updateAttendanceView());
        topPanel.add(courseCombo);

        p.add(topPanel, BorderLayout.NORTH);

        // Attendance stats
        JPanel statsPanel = new JPanel(new GridBagLayout());
        statsPanel.setBackground(Color.WHITE);
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.gridy = 0;
        g.insets = new Insets(10, 10, 5, 10);

        JLabel perTitle = new JLabel("Attendance Percentage");
        perTitle.setFont(Theme.FONT_SECTION);
        perTitle.setForeground(Theme.TEXT_PRIMARY);
        statsPanel.add(perTitle, g);

        g.gridy = 1;
        progressBar = new JProgressBar(0, 100);
        progressBar.setPreferredSize(new Dimension(300, 25));
        progressBar.setStringPainted(true);
        progressBar.setForeground(Theme.PRIMARY_COLOR);
        statsPanel.add(progressBar, g);

        g.gridy = 2;
        g.insets = new Insets(5, 10, 5, 10);
        percentageLabel = new JLabel("0%");
        percentageLabel.setFont(Theme.FONT_CARD_NUMBER);
        percentageLabel.setForeground(Theme.TEXT_GREEN);
        statsPanel.add(percentageLabel, g);

        g.gridy = 3;
        statusLabel = new JLabel("No Data");
        statusLabel.setFont(Theme.FONT_BODY);
        statusLabel.setForeground(Theme.TEXT_SECONDARY);
        statsPanel.add(statusLabel, g);

        p.add(statsPanel, BorderLayout.CENTER);

        // Attendance history table
        String[] cols = {"Date", "Course", "Status"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        attendanceTable = new JTable(tableModel);
        attendanceTable.setFont(Theme.FONT_SMALL);
        attendanceTable.setRowHeight(Theme.TABLE_ROW_HEIGHT);
        attendanceTable.getTableHeader().setBackground(Theme.PRIMARY_COLOR);
        attendanceTable.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(attendanceTable);
        scroll.setBorder(BorderFactory.createTitledBorder("Attendance History"));
        p.add(scroll, BorderLayout.SOUTH);

        return p;
    }

    private JPanel createTeacherForm() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(15, 15, 15, 15)));

        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.gridy = 0;
        g.anchor = GridBagConstraints.WEST;
        g.insets = new Insets(3, 0, 3, 0);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1.0;

        JLabel ft = new JLabel("Take Attendance");
        ft.setFont(Theme.FONT_SECTION);
        ft.setForeground(Theme.TEXT_GREEN);
        p.add(ft, g); g.gridy++;

        takeCourseCombo = new JComboBox<>();
        takeCourseCombo.addItem("");
        for (Course c : courseService.getAllCourses()) {
            takeCourseCombo.addItem(c.getCourseCode() + " - " + c.getCourseName());
        }
        addRow(p, g, "Course", takeCourseCombo);

        takeBatchCombo = new JComboBox<>();
        takeBatchCombo.addItem("");
        // Populate batches from existing students
        for (Student s : studentService.getAllStudents()) {
            String b = s.getBatch();
            if (!b.isEmpty() && indexOfCombo(takeBatchCombo, b) < 0) {
                takeBatchCombo.addItem(b);
            }
        }
        addRow(p, g, "Batch", takeBatchCombo);

        JButton loadBtn = new JButton("Load Students");
        loadBtn.setBackground(Theme.PRIMARY_COLOR);
        loadBtn.setForeground(Color.WHITE);
        loadBtn.setFocusPainted(false);
        loadBtn.setBorderPainted(false);
        loadBtn.setPreferredSize(new Dimension(130, 35));
        loadBtn.addActionListener(e -> loadStudentsForAttendance());
        g.insets = new Insets(10, 0, 3, 0);
        p.add(loadBtn, g);

        JButton saveBtn = new JButton("Save All");
        saveBtn.setBackground(Theme.SUCCESS_COLOR);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFocusPainted(false);
        saveBtn.setBorderPainted(false);
        saveBtn.setPreferredSize(new Dimension(130, 35));
        saveBtn.addActionListener(e -> saveAttendance());
        g.gridy++;
        p.add(saveBtn, g);

        JLabel info = new JLabel("Select course and batch, then mark P/A and save");
        info.setFont(Theme.FONT_SMALL);
        info.setForeground(Theme.TEXT_SECONDARY);
        g.gridy++;
        p.add(info, g);

        return p;
    }

    /**
     * Helper: returns index of a value in a combo, or -1 if not present.
     */
    private int indexOfCombo(JComboBox<String> combo, String value) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).equals(value)) return i;
        }
        return -1;
    }

    /**
     * Loads the students of the selected batch into the table as Present by default.
     */
    private void loadStudentsForAttendance() {
        String batch = takeBatchCombo.getSelectedItem() != null ? takeBatchCombo.getSelectedItem().toString() : "";
        if (batch.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a batch first.");
            return;
        }
        List<Student> students = studentService.getStudentsByBatch(batch);
        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No students found in batch " + batch);
            return;
        }
        tableModel.setRowCount(0);
        for (Student s : students) {
            tableModel.addRow(new Object[]{s.getId(), s.getName(), Boolean.TRUE});
        }
    }

    /**
     * Saves attendance for all rows using the checkbox state (checked = Present).
     */
    private void saveAttendance() {
        String courseItem = takeCourseCombo.getSelectedItem() != null ? takeCourseCombo.getSelectedItem().toString() : "";
        String batch = takeBatchCombo.getSelectedItem() != null ? takeBatchCombo.getSelectedItem().toString() : "";
        if (courseItem.isEmpty() || batch.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select course and batch.");
            return;
        }
        String courseCode = courseItem.split(" - ")[0];
        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Load students first.");
            return;
        }
        try {
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                String studentId = tableModel.getValueAt(i, 0).toString();
                Object statusVal = tableModel.getValueAt(i, 2);
                String status = (statusVal != null && Boolean.TRUE.equals(statusVal)) ? "Present" : "Absent";
                attendanceService.markAttendance(studentId, courseCode, batch,
                    java.time.LocalDate.now(), status, userId);
            }
            JOptionPane.showMessageDialog(this, "Attendance saved for " + tableModel.getRowCount() + " students.");
            tableModel.setRowCount(0);
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JPanel createTableView() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(10, 10, 10, 10)));

        String[] cols = {"Student ID", "Name", "Status"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return c == 2; }
            @Override public Class<?> getColumnClass(int c) { return c == 2 ? Boolean.class : String.class; }
        };
        attendanceTable = new JTable(tableModel);
        attendanceTable.setFont(Theme.FONT_SMALL);
        attendanceTable.setRowHeight(Theme.TABLE_ROW_HEIGHT);
        attendanceTable.getTableHeader().setBackground(Theme.PRIMARY_COLOR);
        attendanceTable.getTableHeader().setForeground(Color.WHITE);

        p.add(new JScrollPane(attendanceTable), BorderLayout.CENTER);
        return p;
    }

    private void addRow(JPanel p, GridBagConstraints g, String label, JComboBox<String> cb) {
        JLabel l = new JLabel(label);
        l.setFont(Theme.FONT_SMALL);
        l.setForeground(Theme.TEXT_SECONDARY);
        p.add(l, g); g.gridy++;
        cb.setFont(Theme.FONT_BODY);
        p.add(cb, g); g.gridy++;
    }

    private void updateAttendanceView() {
        String courseItem = courseCombo.getSelectedItem() != null ? courseCombo.getSelectedItem().toString() : "";
        if (courseItem.isEmpty()) return;
        String courseCode = courseItem.split(" - ")[0];

        double percentage = attendanceService.getAttendancePercentage(userId, courseCode);
        progressBar.setValue((int) percentage);
        percentageLabel.setText(String.format("%.1f%%", percentage));

        String status = attendanceService.getAttendanceStatus(percentage);
        statusLabel.setText("Status: " + status);

        // Color code
        if (percentage >= 90) statusLabel.setForeground(Theme.SUCCESS_COLOR);
        else if (percentage >= 80) statusLabel.setForeground(Theme.PRIMARY_COLOR);
        else if (percentage >= 75) statusLabel.setForeground(Theme.WARNING_COLOR);
        else statusLabel.setForeground(Theme.DANGER_COLOR);

        // Load history
        DefaultTableModel model = (DefaultTableModel) attendanceTable.getModel();
        model.setRowCount(0);
        for (Attendance a : attendanceService.getAttendanceByStudent(userId)) {
            if (a.getCourseCode().equalsIgnoreCase(courseCode)) {
                model.addRow(new Object[]{a.getDate(), a.getCourseCode(), a.getStatus()});
            }
        }
    }
}
