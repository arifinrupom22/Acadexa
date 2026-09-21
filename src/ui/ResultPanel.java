/*
 * Acadexa – Smart University Management System (ACADEXA)
 * ResultPanel.java - UI for result management with grade display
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
import java.util.List;

public class ResultPanel extends JPanel {

    private ResultService resultService;
    private StudentService studentService;
    private CourseService courseService;
    private String userId;
    private String userRole;

    private JTable resultTable;
    private DefaultTableModel tableModel;
    private JLabel gpaLabel, cgpaLabel;

    // Teacher form references (wired so marks entry actually works)
    private JComboBox<String> courseCb;
    private JComboBox<String> studentCb;
    private JComboBox<String> semesterCb;
    private JTextField marksField;

    public ResultPanel(ResultService rs, StudentService ss, CourseService cs,
                       String userId, String role) {
        this.resultService = rs;
        this.studentService = ss;
        this.courseService = cs;
        this.userId = userId;
        this.userRole = role;

        setLayout(new BorderLayout());
        setBackground(Theme.BG_LIGHT);
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Result Management");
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

        // GPA Summary
        JPanel summaryPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        summaryPanel.setBackground(Color.WHITE);
        summaryPanel.setBorder(new EmptyBorder(0, 0, 15, 0));

        JPanel gpaCard = createStatCard("GPA", "0.00", Theme.PRIMARY_COLOR);
        JPanel cgpaCard = createStatCard("CGPA", "0.00", Theme.SUCCESS_COLOR);
        JPanel totalCard = createStatCard("Total Courses", "0", Theme.INFO_COLOR);

        summaryPanel.add(gpaCard);
        summaryPanel.add(cgpaCard);
        summaryPanel.add(totalCard);

        p.add(summaryPanel, BorderLayout.NORTH);

        // Results table
        String[] cols = {"Course", "Credit", "Marks", "Grade", "Grade Point", "Semester"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        resultTable = new JTable(tableModel);
        resultTable.setFont(Theme.FONT_SMALL);
        resultTable.setRowHeight(Theme.TABLE_ROW_HEIGHT);
        resultTable.getTableHeader().setBackground(Theme.PRIMARY_COLOR);
        resultTable.getTableHeader().setForeground(Color.WHITE);
        resultTable.setSelectionBackground(Theme.BG_HOVER);

        JScrollPane scroll = new JScrollPane(resultTable);
        scroll.setBorder(BorderFactory.createTitledBorder("Semester Results"));
        p.add(scroll, BorderLayout.CENTER);

        // Load student results
        loadStudentResults();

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

        JLabel ft = new JLabel("Enter Marks");
        ft.setFont(Theme.FONT_SECTION);
        ft.setForeground(Theme.TEXT_GREEN);
        p.add(ft, g); g.gridy++;

        courseCb = new JComboBox<>();
        courseCb.addItem("");
        for (Course c : courseService.getAllCourses()) {
            courseCb.addItem(c.getCourseCode() + " - " + c.getCourseName());
        }
        addRow(p, g, "Course", courseCb);

        studentCb = new JComboBox<>();
        studentCb.addItem("");
        for (Student s : studentService.getAllStudents()) {
            studentCb.addItem(s.getId() + " - " + s.getName());
        }
        addRow(p, g, "Student", studentCb);

        semesterCb = new JComboBox<>(new String[]{"", "1-1", "1-2", "2-1", "2-2", "3-1", "3-2", "4-1", "4-2"});
        addRow(p, g, "Semester", semesterCb);

        marksField = new JTextField(12);
        addField(p, g, "Marks (0-100)", marksField);

        g.insets = new Insets(10, 0, 3, 0);
        JPanel bp = new JPanel(new GridLayout(2, 2, 5, 5));
        bp.setBackground(Color.WHITE);

        JButton saveB = new JButton("Save"); saveB.setBackground(Theme.PRIMARY_COLOR);
        JButton updateB = new JButton("Update"); updateB.setBackground(Theme.INFO_COLOR);
        JButton clrB = new JButton("Clear"); clrB.setBackground(Color.GRAY);

        for (JButton b : new JButton[]{saveB, updateB, clrB}) {
            b.setFont(Theme.FONT_SMALL);
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setBorderPainted(false);
            b.setPreferredSize(new Dimension(100, 32));
        }

        // Wire buttons so teachers can actually enter and update marks
        saveB.addActionListener(e -> saveMarks());
        updateB.addActionListener(e -> updateMarks());
        clrB.addActionListener(e -> clearTeacherForm());

        bp.add(saveB); bp.add(updateB); bp.add(clrB);
        p.add(bp, g);

        return p;
    }

    /**
     * Saves a new result record from the teacher form.
     */
    private void saveMarks() {
        try {
            String courseItem = courseCb.getSelectedItem() != null ? courseCb.getSelectedItem().toString() : "";
            String studentItem = studentCb.getSelectedItem() != null ? studentCb.getSelectedItem().toString() : "";
            String sem = semesterCb.getSelectedItem() != null ? semesterCb.getSelectedItem().toString() : "";
            if (courseItem.isEmpty() || studentItem.isEmpty() || sem.isEmpty()) {
                throw new InvalidInputException("Select course, student, and semester.");
            }
            String courseCode = courseItem.split(" - ")[0];
            String studentId = studentItem.split(" - ")[0];
            double marks = Double.parseDouble(marksField.getText().trim());

            Result r = new Result("RES-" + System.currentTimeMillis(), studentId,
                courseCode, "", sem, marks, 100.0, userId);
            resultService.addResult(r);
            loadAllResults();
            clearTeacherForm();
            JOptionPane.showMessageDialog(this, "Marks saved for " + studentId);
        } catch (InvalidInputException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Updates marks for an existing result selected in the table.
     */
    private void updateMarks() {
        int row = resultTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a result row to update.");
            return;
        }
        try {
            String resultId = tableModel.getValueAt(row, 0).toString();
            double marks = Double.parseDouble(marksField.getText().trim());
            resultService.updateMarks(resultId, marks, 100.0);
            loadAllResults();
            clearTeacherForm();
            JOptionPane.showMessageDialog(this, "Marks updated!");
        } catch (InvalidInputException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearTeacherForm() {
        courseCb.setSelectedIndex(0);
        studentCb.setSelectedIndex(0);
        semesterCb.setSelectedIndex(0);
        marksField.setText("");
    }

    private JPanel createTableView() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(10, 10, 10, 10)));

        String[] cols = {"Result ID", "Student", "Course", "Marks", "Grade", "GPA", "Semester"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        resultTable = new JTable(tableModel);
        resultTable.setFont(Theme.FONT_SMALL);
        resultTable.setRowHeight(Theme.TABLE_ROW_HEIGHT);
        resultTable.getTableHeader().setBackground(Theme.PRIMARY_COLOR);
        resultTable.getTableHeader().setForeground(Color.WHITE);

        p.add(new JScrollPane(resultTable), BorderLayout.CENTER);
        loadAllResults();
        return p;
    }

    private JPanel createStatCard(String label, String value, Color color) {
        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(15, 15, 15, 15)));

        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.gridy = 0;

        JLabel valLabel = new JLabel(value);
        valLabel.setFont(Theme.FONT_CARD_NUMBER);
        valLabel.setForeground(color);
        card.add(valLabel, g);

        g.gridy = 1;
        JLabel nameLabel = new JLabel(label);
        nameLabel.setFont(Theme.FONT_BODY);
        nameLabel.setForeground(Theme.TEXT_SECONDARY);
        card.add(nameLabel, g);

        gpaLabel = label.equals("GPA") ? valLabel : gpaLabel;
        cgpaLabel = label.equals("CGPA") ? valLabel : cgpaLabel;

        return card;
    }

    private void addRow(JPanel p, GridBagConstraints g, String label, JComboBox<String> cb) {
        JLabel l = new JLabel(label);
        l.setFont(Theme.FONT_SMALL);
        l.setForeground(Theme.TEXT_SECONDARY);
        p.add(l, g); g.gridy++;
        cb.setFont(Theme.FONT_BODY);
        p.add(cb, g); g.gridy++;
    }

    private void addField(JPanel p, GridBagConstraints g, String label, JTextField field) {
        JLabel l = new JLabel(label);
        l.setFont(Theme.FONT_SMALL);
        l.setForeground(Theme.TEXT_SECONDARY);
        p.add(l, g); g.gridy++;
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR), new EmptyBorder(5, 8, 5, 8)));
        field.setFont(Theme.FONT_BODY);
        p.add(field, g); g.gridy++;
    }

    private void loadStudentResults() {
        tableModel.setRowCount(0);
        List<Result> results = resultService.getResultsByStudent(userId);
        for (Result r : results) {
            tableModel.addRow(new Object[]{
                r.getCourseCode(),
                getCourseCredit(r.getCourseCode()),
                r.getMarks() + "/" + r.getTotalMarks(),
                r.getGrade(),
                r.getGradePoint(),
                r.getSemester()
            });
        }

        // Calculate and display GPA for first semester found
        if (!results.isEmpty()) {
            String semester = results.get(0).getSemester();
            double gpa = resultService.calculateGPA(userId, semester);
            double cgpa = resultService.calculateCGPA(userId);
            if (gpaLabel != null) gpaLabel.setText(String.format("%.2f", gpa));
            if (cgpaLabel != null) cgpaLabel.setText(String.format("%.2f", cgpa));
        }
    }

    private void loadAllResults() {
        tableModel.setRowCount(0);
        for (Result r : resultService.getAllResults()) {
            tableModel.addRow(new Object[]{
                r.getResultId(), r.getStudentId(), r.getCourseCode(),
                r.getMarks(), r.getGrade(), r.getGradePoint(), r.getSemester()
            });
        }
    }

    private double getCourseCredit(String courseCode) {
        for (Course c : courseService.getAllCourses()) {
            if (c.getCourseCode().equalsIgnoreCase(courseCode)) {
                return c.getCredit();
            }
        }
        return 0;
    }
}
