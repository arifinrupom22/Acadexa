/*
 * Acadexa – Smart University Management System (ACADEXA)
 * CoursePanel.java - UI for course management
 */

package ui;

import exception.InvalidInputException;
import model.Course;
import model.Department;
import model.Teacher;
import service.CourseService;
import service.DepartmentService;
import service.TeacherService;
import util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CoursePanel extends JPanel {

    private CourseService courseService;
    private DepartmentService departmentService;
    private TeacherService teacherService;

    private JTable courseTable;
    private DefaultTableModel tableModel;
    private JTextField codeField, nameField, creditField;
    private JComboBox<String> deptCombo, typeCombo, semesterCombo, teacherCombo;

    public CoursePanel(CourseService cs, DepartmentService ds, TeacherService ts) {
        this.courseService = cs;
        this.departmentService = ds;
        this.teacherService = ts;

        setLayout(new BorderLayout());
        setBackground(Theme.BG_LIGHT);
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Course Management");
        title.setFont(Theme.FONT_DASHBOARD_TITLE);
        title.setForeground(Theme.TEXT_PRIMARY);
        add(title, BorderLayout.NORTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        split.setResizeWeight(0.35);
        split.setBorder(null);
        split.setLeftComponent(createFormPanel());
        split.setRightComponent(createTablePanel());
        add(split, BorderLayout.CENTER);
    }

    private JPanel createFormPanel() {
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

        JLabel ft = new JLabel("Course Information");
        ft.setFont(Theme.FONT_SECTION);
        ft.setForeground(Theme.TEXT_GREEN);
        p.add(ft, g); g.gridy++;

        addField(p, g, "Course Code", codeField = new JTextField(12));
        addField(p, g, "Course Name", nameField = new JTextField(12));
        addField(p, g, "Credit", creditField = new JTextField(12));

        typeCombo = new JComboBox<>(new String[]{"", "Theory", "Lab"});
        addFormRow(p, g, "Course Type", typeCombo);

        deptCombo = new JComboBox<>();
        deptCombo.addItem("");
        for (Department d : departmentService.getAllDepartments()) {
            deptCombo.addItem(d.getDepartmentCode() + " - " + d.getDepartmentName());
        }
        addFormRow(p, g, "Department", deptCombo);

        semesterCombo = new JComboBox<>(new String[]{"", "1-1", "1-2", "2-1", "2-2", "3-1", "3-2", "4-1", "4-2"});
        addFormRow(p, g, "Semester", semesterCombo);

        teacherCombo = new JComboBox<>();
        teacherCombo.addItem("");
        for (Teacher t : teacherService.getAllTeachers()) {
            teacherCombo.addItem(t.getId() + " - " + t.getName());
        }
        addFormRow(p, g, "Assigned Teacher", teacherCombo);

        g.insets = new Insets(10, 0, 3, 0);
        JPanel bp = new JPanel(new GridLayout(2, 3, 5, 5));
        bp.setBackground(Color.WHITE);

        JButton addB = new JButton("Add"); addB.setBackground(Theme.PRIMARY_COLOR);
        JButton updB = new JButton("Update"); updB.setBackground(Theme.INFO_COLOR);
        JButton delB = new JButton("Delete"); delB.setBackground(Theme.DANGER_COLOR);
        JButton clrB = new JButton("Clear"); clrB.setBackground(Color.GRAY);

        for (JButton b : new JButton[]{addB, updB, delB, clrB}) {
            b.setFont(Theme.FONT_SMALL);
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setBorderPainted(false);
            b.setPreferredSize(new Dimension(90, 32));
        }

        addB.addActionListener(e -> addCourse());
        updB.addActionListener(e -> updateCourse());
        delB.addActionListener(e -> deleteCourse());
        clrB.addActionListener(e -> clearForm());

        bp.add(addB); bp.add(updB); bp.add(delB); bp.add(clrB);
        p.add(bp, g);
        return p;
    }

    private JPanel createTablePanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(10, 10, 10, 10)));

        String[] cols = {"Code", "Name", "Credit", "Type", "Semester", "Department", "Teacher"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        courseTable = new JTable(tableModel);
        courseTable.setFont(Theme.FONT_SMALL);
        courseTable.setRowHeight(Theme.TABLE_ROW_HEIGHT);
        courseTable.setSelectionBackground(Theme.BG_HOVER);
        courseTable.getTableHeader().setFont(Theme.FONT_SMALL);
        courseTable.getTableHeader().setBackground(Theme.PRIMARY_COLOR);
        courseTable.getTableHeader().setForeground(Color.WHITE);

        courseTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) loadSelected();
        });

        p.add(new JScrollPane(courseTable), BorderLayout.CENTER);
        loadData();
        return p;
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

    private void addFormRow(JPanel p, GridBagConstraints g, String label, JComboBox<String> cb) {
        JLabel l = new JLabel(label);
        l.setFont(Theme.FONT_SMALL);
        l.setForeground(Theme.TEXT_SECONDARY);
        p.add(l, g); g.gridy++;
        cb.setFont(Theme.FONT_BODY);
        p.add(cb, g); g.gridy++;
    }

    private void loadData() {
        tableModel.setRowCount(0);
        for (Course c : courseService.getAllCourses()) {
            String teacher = "";
            if (!c.getAssignedTeacher().isEmpty()) {
                teacher = c.getAssignedTeacher();
            }
            tableModel.addRow(new Object[]{
                c.getCourseCode(), c.getCourseName(), c.getCredit(),
                c.getCourseType(), c.getSemester(), c.getDepartment(), teacher
            });
        }
    }

    private void loadSelected() {
        int r = courseTable.getSelectedRow();
        if (r >= 0) {
            codeField.setText(tableModel.getValueAt(r, 0).toString());
            nameField.setText(tableModel.getValueAt(r, 1).toString());
            creditField.setText(tableModel.getValueAt(r, 2).toString());
            typeCombo.setSelectedItem(tableModel.getValueAt(r, 3).toString());
            semesterCombo.setSelectedItem(tableModel.getValueAt(r, 4).toString());
            String dept = tableModel.getValueAt(r, 5).toString();
            for (int i = 0; i < deptCombo.getItemCount(); i++) {
                if (deptCombo.getItemAt(i).contains(dept)) {
                    deptCombo.setSelectedIndex(i); break;
                }
            }
            String teacher = tableModel.getValueAt(r, 6).toString();
            for (int i = 0; i < teacherCombo.getItemCount(); i++) {
                if (teacherCombo.getItemAt(i).contains(teacher)) {
                    teacherCombo.setSelectedIndex(i); break;
                }
            }
        }
    }

    private void addCourse() {
        try {
            Course c = collectData();
            courseService.addCourse(c);
            loadData(); clearForm();
            JOptionPane.showMessageDialog(this, "Course added!");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateCourse() {
        try {
            String code = codeField.getText().trim();
            if (code.isEmpty()) throw new InvalidInputException("Select a course.");
            Course c = collectData();
            courseService.updateCourse(code, c);
            loadData();
            JOptionPane.showMessageDialog(this, "Course updated!");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteCourse() {
        String code = codeField.getText().trim();
        if (code.isEmpty()) return;
        if (JOptionPane.showConfirmDialog(this, "Delete course?", "Confirm",
            JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                courseService.deleteCourse(code);
                loadData(); clearForm();
                JOptionPane.showMessageDialog(this, "Course deleted!");
            } catch (InvalidInputException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private Course collectData() {
        String code = codeField.getText().trim();
        String name = nameField.getText().trim();
        double credit = 0;
        try { credit = Double.parseDouble(creditField.getText().trim()); } catch (NumberFormatException e) { }
        String type = typeCombo.getSelectedItem() != null ? typeCombo.getSelectedItem().toString() : "";
        String semester = semesterCombo.getSelectedItem() != null ? semesterCombo.getSelectedItem().toString() : "";
        String dept = deptCombo.getSelectedItem() != null ? deptCombo.getSelectedItem().toString().split(" - ")[0] : "";
        String teacher = teacherCombo.getSelectedItem() != null ? teacherCombo.getSelectedItem().toString().split(" - ")[0] : "";
        Course c = new Course(code, name, credit, type, semester, dept);
        c.setAssignedTeacher(teacher);
        return c;
    }

    private void clearForm() {
        codeField.setText(""); nameField.setText(""); creditField.setText("");
        typeCombo.setSelectedIndex(0); deptCombo.setSelectedIndex(0);
        semesterCombo.setSelectedIndex(0); teacherCombo.setSelectedIndex(0);
        courseTable.clearSelection();
        loadData();
    }
}
