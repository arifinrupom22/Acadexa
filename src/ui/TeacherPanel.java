/*
 * Acadexa – Smart University Management System (ACADEXA)
 * TeacherPanel.java - UI for teacher management
 * OOP Concepts: ArrayList (JTable), Exception Handling, Encapsulation
 */

package ui;

import exception.DuplicateTeacherException;
import exception.InvalidInputException;
import model.Teacher;
import model.Department;
import service.TeacherService;
import service.DepartmentService;
import util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class TeacherPanel extends JPanel {

    private TeacherService teacherService;
    private DepartmentService departmentService;

    private JTable teacherTable;
    private DefaultTableModel tableModel;
    private JTextField idField, nameField, emailField, phoneField, salaryField;
    private JComboBox<String> deptCombo, designationCombo;

    public TeacherPanel(TeacherService ts, DepartmentService ds) {
        this.teacherService = ts;
        this.departmentService = ds;
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBackground(Theme.BG_LIGHT);
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Teacher Management");
        title.setFont(Theme.FONT_DASHBOARD_TITLE);
        title.setForeground(Theme.TEXT_PRIMARY);
        add(title, BorderLayout.NORTH);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setResizeWeight(0.35);
        splitPane.setBorder(null);
        splitPane.setLeftComponent(createFormPanel());
        splitPane.setRightComponent(createTablePanel());
        add(splitPane, BorderLayout.CENTER);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(15, 15, 15, 15)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(3, 0, 3, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel formTitle = new JLabel("Teacher Information");
        formTitle.setFont(Theme.FONT_SECTION);
        formTitle.setForeground(Theme.TEXT_GREEN);
        panel.add(formTitle, gbc);
        gbc.gridy++;

        addFormRow(panel, gbc, "Teacher ID (T###)", idField = new JTextField(15));
        addFormRow(panel, gbc, "Full Name", nameField = new JTextField(15));
        
        deptCombo = new JComboBox<>();
        deptCombo.addItem("");
        for (Department d : departmentService.getAllDepartments()) {
            deptCombo.addItem(d.getDepartmentCode() + " - " + d.getDepartmentName());
        }
        addFormRow(panel, gbc, "Department", deptCombo);

        designationCombo = new JComboBox<>(new String[]{"", "Professor", "Associate Professor", 
            "Assistant Professor", "Senior Lecturer", "Lecturer", "Lab Instructor"});
        addFormRow(panel, gbc, "Designation", designationCombo);
        
        addFormRow(panel, gbc, "Email", emailField = new JTextField(15));
        addFormRow(panel, gbc, "Phone (01XXXXXXXXX)", phoneField = new JTextField(15));
        addFormRow(panel, gbc, "Salary", salaryField = new JTextField(15));

        gbc.insets = new Insets(10, 0, 3, 0);
        JPanel btnPanel = new JPanel(new GridLayout(2, 3, 5, 5));
        btnPanel.setBackground(Color.WHITE);

        JButton addBtn = createButton("Add", Theme.PRIMARY_COLOR, e -> addTeacher());
        JButton updateBtn = createButton("Update", Theme.INFO_COLOR, e -> updateTeacher());
        JButton deleteBtn = createButton("Delete", Theme.DANGER_COLOR, e -> deleteTeacher());
        JButton searchBtn = createButton("Search", Theme.SECONDARY_COLOR, e -> searchTeacher());
        JButton clearBtn = createButton("Clear", Color.GRAY, e -> clearForm());

        btnPanel.add(addBtn);
        btnPanel.add(updateBtn);
        btnPanel.add(deleteBtn);
        btnPanel.add(searchBtn);
        btnPanel.add(clearBtn);
        panel.add(btnPanel, gbc);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(10, 10, 10, 10)
        ));

        String[] columns = {"ID", "Name", "Department", "Designation", "Email", "Phone", "Salary"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        teacherTable = new JTable(tableModel);
        teacherTable.setFont(Theme.FONT_SMALL);
        teacherTable.setRowHeight(Theme.TABLE_ROW_HEIGHT);
        teacherTable.setSelectionBackground(Theme.BG_HOVER);
        teacherTable.getTableHeader().setFont(Theme.FONT_SMALL);
        teacherTable.getTableHeader().setBackground(Theme.PRIMARY_COLOR);
        teacherTable.getTableHeader().setForeground(Color.WHITE);

        teacherTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) loadSelectedRow();
        });

        JScrollPane scrollPane = new JScrollPane(teacherTable);
        scrollPane.setBorder(null);
        panel.add(scrollPane, BorderLayout.CENTER);

        loadTableData(teacherService.getAllTeachers());
        return panel;
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, String label, JComponent field) {
        JLabel jl = new JLabel(label);
        jl.setFont(Theme.FONT_SMALL);
        jl.setForeground(Theme.TEXT_SECONDARY);
        panel.add(jl, gbc);
        gbc.gridy++;
        if (field instanceof JTextField) {
            ((JTextField) field).setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER_COLOR), new EmptyBorder(5, 8, 5, 8)));
            ((JTextField) field).setFont(Theme.FONT_BODY);
        }
        panel.add(field, gbc);
        gbc.gridy++;
    }

    private JButton createButton(String text, Color bgColor, java.awt.event.ActionListener listener) {
        JButton btn = new JButton(text);
        btn.setFont(Theme.FONT_SMALL);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(90, 32));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(listener);
        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { btn.setBackground(bgColor.darker()); }
            @Override public void mouseExited(MouseEvent e) { btn.setBackground(bgColor); }
        });
        return btn;
    }

    private void loadTableData(List<Teacher> teachers) {
        tableModel.setRowCount(0);
        for (Teacher t : teachers) {
            tableModel.addRow(new Object[]{
                t.getId(), t.getName(), t.getDepartment(),
                t.getDesignation(), t.getEmail(), t.getPhone(), t.getSalary()
            });
        }
    }

    private void loadSelectedRow() {
        int row = teacherTable.getSelectedRow();
        if (row >= 0) {
            idField.setText(tableModel.getValueAt(row, 0).toString());
            nameField.setText(tableModel.getValueAt(row, 1).toString());
            String dept = tableModel.getValueAt(row, 2).toString();
            for (int i = 0; i < deptCombo.getItemCount(); i++) {
                if (deptCombo.getItemAt(i).contains(dept)) {
                    deptCombo.setSelectedIndex(i);
                    break;
                }
            }
            designationCombo.setSelectedItem(tableModel.getValueAt(row, 3).toString());
            emailField.setText(tableModel.getValueAt(row, 4).toString());
            phoneField.setText(tableModel.getValueAt(row, 5).toString());
            salaryField.setText(String.valueOf(tableModel.getValueAt(row, 6)));
        }
    }

    private void addTeacher() {
        try {
            Teacher t = collectData();
            teacherService.addTeacher(t);
            loadTableData(teacherService.getAllTeachers());
            clearForm();
            JOptionPane.showMessageDialog(this, "Teacher added successfully!");
        } catch (DuplicateTeacherException | InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateTeacher() {
        try {
            String id = idField.getText().trim();
            if (id.isEmpty()) throw new InvalidInputException("Select a teacher to update.");
            Teacher t = collectData();
            teacherService.updateTeacher(id, t);
            loadTableData(teacherService.getAllTeachers());
            JOptionPane.showMessageDialog(this, "Teacher updated successfully!");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteTeacher() {
        String id = idField.getText().trim();
        if (id.isEmpty()) return;
        if (JOptionPane.showConfirmDialog(this, "Delete teacher " + id + "?",
            "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                teacherService.deleteTeacher(id);
                loadTableData(teacherService.getAllTeachers());
                clearForm();
                JOptionPane.showMessageDialog(this, "Teacher deleted successfully!");
            } catch (InvalidInputException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void searchTeacher() {
        String q = JOptionPane.showInputDialog(this, "Enter Teacher ID or Name:");
        if (q == null || q.trim().isEmpty()) {
            loadTableData(teacherService.getAllTeachers());
            return;
        }
        q = q.trim();
        try {
            Teacher t = teacherService.searchTeacher(q);
            // Java 8 compatible: use singletonList instead of List.of (Java 9+)
            loadTableData(java.util.Collections.singletonList(t));
        } catch (InvalidInputException e) {
            List<Teacher> results = teacherService.searchByName(q);
            if (results.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No teachers found.");
            } else {
                loadTableData(results);
            }
        }
    }

    private Teacher collectData() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String dept = deptCombo.getSelectedItem() != null ?
            deptCombo.getSelectedItem().toString().split(" - ")[0] : "";
        String desig = designationCombo.getSelectedItem() != null ?
            designationCombo.getSelectedItem().toString() : "";
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        double salary = 0;
        try { salary = Double.parseDouble(salaryField.getText().trim()); } catch (NumberFormatException e) { }
        
        Teacher t = new Teacher(id, name, email, phone, dept, desig, salary);
        return t;
    }

    private void clearForm() {
        idField.setText(""); nameField.setText(""); emailField.setText("");
        phoneField.setText(""); salaryField.setText("");
        deptCombo.setSelectedIndex(0); designationCombo.setSelectedIndex(0);
        teacherTable.clearSelection();
        loadTableData(teacherService.getAllTeachers());
    }
}
