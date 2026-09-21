/*
 * Acadexa – Smart University Management System (ACADEXA)
 * StudentPanel.java - UI for student management
 * OOP Concepts: ArrayList (JTable), Exception Handling, File Handling
 */

package ui;

import exception.DuplicateStudentException;
import exception.InvalidInputException;
import model.Student;
import model.Department;
import model.Batch;
import service.StudentService;
import service.DepartmentService;
import service.BatchService;
import util.Theme;
import util.Validator;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class StudentPanel extends JPanel {

    private StudentService studentService;
    private DepartmentService departmentService;
    private BatchService batchService;

    // UI Components
    private JTable studentTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private JTextField idField, nameField, emailField, phoneField;
    private JTextField cgpaField;
    private JComboBox<String> deptCombo, batchCombo, semesterCombo;
    private JComboBox<String> theorySectionCombo, labSectionCombo;

    public StudentPanel(StudentService ss, DepartmentService ds, BatchService bs) {
        this.studentService = ss;
        this.departmentService = ds;
        this.batchService = bs;

        setLayout(new BorderLayout());
        setBackground(Theme.BG_LIGHT);
        setBorder(new EmptyBorder(15, 15, 15, 15));

        // Title
        JLabel title = new JLabel("Student Management");
        title.setFont(Theme.FONT_DASHBOARD_TITLE);
        title.setForeground(Theme.TEXT_PRIMARY);
        title.setBorder(new EmptyBorder(0, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        // Main content with form and table
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setResizeWeight(0.35);
        splitPane.setBorder(null);
        splitPane.setBackground(Theme.BG_LIGHT);

        // Form panel
        splitPane.setLeftComponent(createFormPanel());

        // Table panel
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

        // Title
        JLabel formTitle = new JLabel("Student Information");
        formTitle.setFont(Theme.FONT_SECTION);
        formTitle.setForeground(Theme.TEXT_GREEN);
        panel.add(formTitle, gbc);
        gbc.gridy++;

        // ID
        addFormField(panel, gbc, "Student ID", idField = new JTextField(15));
        gbc.gridy++;
        // Name
        addFormField(panel, gbc, "Full Name", nameField = new JTextField(15));
        gbc.gridy++;
        // Department
        deptCombo = new JComboBox<>();
        deptCombo.addItem("");
        for (Department d : departmentService.getAllDepartments()) {
            deptCombo.addItem(d.getDepartmentCode() + " - " + d.getDepartmentName());
        }
        addFormField(panel, gbc, "Department", deptCombo);
        gbc.gridy++;
        // Batch
        batchCombo = new JComboBox<>();
        batchCombo.addItem("");
        updateBatchCombo();
        addFormField(panel, gbc, "Batch", batchCombo);
        gbc.gridy++;
        // Semester
        semesterCombo = new JComboBox<>(new String[]{"", "1-1", "1-2", "2-1", "2-2", "3-1", "3-2", "4-1", "4-2"});
        addFormField(panel, gbc, "Semester", semesterCombo);
        gbc.gridy++;
        // Theory Section
        theorySectionCombo = new JComboBox<>(new String[]{"", "A", "B", "C"});
        addFormField(panel, gbc, "Theory Section", theorySectionCombo);
        gbc.gridy++;
        // Lab Section
        labSectionCombo = new JComboBox<>(new String[]{"", "L1", "L2", "L3"});
        addFormField(panel, gbc, "Lab Section", labSectionCombo);
        gbc.gridy++;
        // Email
        addFormField(panel, gbc, "Email", emailField = new JTextField(15));
        gbc.gridy++;
        // Phone
        addFormField(panel, gbc, "Phone", phoneField = new JTextField(15));
        gbc.gridy++;
        // CGPA
        addFormField(panel, gbc, "CGPA", cgpaField = new JTextField(15));
        gbc.gridy++;

        // Buttons
        gbc.insets = new Insets(8, 0, 3, 0);
        JPanel btnPanel = new JPanel(new GridLayout(2, 3, 5, 5));
        btnPanel.setBackground(Color.WHITE);
        
        JButton addBtn = createButton("Add", Theme.PRIMARY_COLOR);
        JButton updateBtn = createButton("Update", Theme.INFO_COLOR);
        JButton deleteBtn = createButton("Delete", Theme.DANGER_COLOR);
        JButton searchBtn = createButton("Search", Theme.SECONDARY_COLOR);
        JButton clearBtn = createButton("Clear", Color.GRAY);
        
        addBtn.addActionListener(e -> addStudent());
        updateBtn.addActionListener(e -> updateStudent());
        deleteBtn.addActionListener(e -> deleteStudent());
        searchBtn.addActionListener(e -> searchStudent());
        clearBtn.addActionListener(e -> clearForm());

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

        // Search bar
        JPanel searchPanel = new JPanel(new BorderLayout(5, 0));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(new EmptyBorder(0, 0, 8, 0));

        searchField = new JTextField();
        searchField.setFont(Theme.FONT_BODY);
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR),
            new EmptyBorder(5, 8, 5, 8)
        ));
        searchField.addActionListener(e -> searchStudent());

        JButton searchBtn = new JButton("Search");
        searchBtn.setFont(Theme.FONT_BUTTON);
        searchBtn.setBackground(Theme.PRIMARY_COLOR);
        searchBtn.setForeground(Color.WHITE);
        searchBtn.setFocusPainted(false);
        searchBtn.setBorderPainted(false);
        searchBtn.setPreferredSize(new Dimension(100, 35));
        searchBtn.addActionListener(e -> searchStudent());

        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchBtn, BorderLayout.EAST);

        panel.add(searchPanel, BorderLayout.NORTH);

        // Table
        String[] columns = {"ID", "Name", "Department", "Batch", "Semester", "Section", "Email", "Phone", "CGPA"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        studentTable = new JTable(tableModel);
        studentTable.setFont(Theme.FONT_SMALL);
        studentTable.setRowHeight(Theme.TABLE_ROW_HEIGHT);
        studentTable.setSelectionBackground(Theme.BG_HOVER);
        studentTable.setSelectionForeground(Theme.TEXT_PRIMARY);
        studentTable.getTableHeader().setFont(Theme.FONT_SMALL);
        studentTable.getTableHeader().setBackground(Theme.PRIMARY_COLOR);
        studentTable.getTableHeader().setForeground(Color.WHITE);
        studentTable.setShowGrid(true);
        studentTable.setGridColor(Theme.BORDER_COLOR);

        // Row selection listener
        studentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedRow();
            }
        });

        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBorder(null);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Load data
        loadTableData(studentService.getAllStudents());

        return panel;
    }

    private void addFormField(JPanel panel, GridBagConstraints gbc, String label, JComponent field) {
        JLabel jLabel = new JLabel(label);
        jLabel.setFont(Theme.FONT_SMALL);
        jLabel.setForeground(Theme.TEXT_SECONDARY);
        panel.add(jLabel, gbc);
        gbc.gridy++;

        if (field instanceof JTextField) {
            ((JTextField) field).setFont(Theme.FONT_BODY);
            ((JTextField) field).setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER_COLOR),
                new EmptyBorder(5, 8, 5, 8)
            ));
        } else if (field instanceof JComboBox) {
            ((JComboBox) field).setFont(Theme.FONT_BODY);
        }
        panel.add(field, gbc);
        gbc.gridy++;
    }

    private JButton createButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(Theme.FONT_SMALL);
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(90, 32));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) { btn.setBackground(bgColor.darker()); }
            @Override
            public void mouseExited(MouseEvent e) { btn.setBackground(bgColor); }
        });
        return btn;
    }

    private void loadTableData(List<Student> students) {
        tableModel.setRowCount(0);
        for (Student s : students) {
            tableModel.addRow(new Object[]{
                s.getId(), s.getName(), s.getDepartment(), s.getBatch(),
                s.getSemester(), s.getTheorySection() + "/" + s.getLabSection(),
                s.getEmail(), s.getPhone(), s.getCgpa()
            });
        }
    }

    private void loadSelectedRow() {
        int row = studentTable.getSelectedRow();
        if (row >= 0) {
            idField.setText(tableModel.getValueAt(row, 0).toString());
            nameField.setText(tableModel.getValueAt(row, 1).toString());
            deptCombo.setSelectedItem(findDeptItem(tableModel.getValueAt(row, 2).toString()));
            batchCombo.setSelectedItem(findBatchItem(tableModel.getValueAt(row, 3).toString()));
            semesterCombo.setSelectedItem(tableModel.getValueAt(row, 4).toString());
            String[] sections = tableModel.getValueAt(row, 5).toString().split("/");
            theorySectionCombo.setSelectedItem(sections.length > 0 ? sections[0] : "");
            labSectionCombo.setSelectedItem(sections.length > 1 ? sections[1] : "");
            emailField.setText(tableModel.getValueAt(row, 6).toString());
            phoneField.setText(tableModel.getValueAt(row, 7).toString());
            cgpaField.setText(tableModel.getValueAt(row, 8).toString());
        }
    }

    private String findDeptItem(String deptCode) {
        for (int i = 0; i < deptCombo.getItemCount(); i++) {
            String item = deptCombo.getItemAt(i);
            if (item.contains(deptCode)) return item;
        }
        return "";
    }

    private String findBatchItem(String batchId) {
        for (int i = 0; i < batchCombo.getItemCount(); i++) {
            if (batchCombo.getItemAt(i).equals(batchId)) return batchId;
        }
        return "";
    }

    private void updateBatchCombo() {
        batchCombo.removeAllItems();
        batchCombo.addItem("");
        for (Batch b : batchService.getAllBatches()) {
            batchCombo.addItem(b.getBatchId());
        }
    }

    // ==================== CRUD Operations ====================

    private void addStudent() {
        try {
            Student student = collectFormData();
            studentService.addStudent(student);
            loadTableData(studentService.getAllStudents());
            clearForm();
            JOptionPane.showMessageDialog(this, "Student added successfully!");
        } catch (DuplicateStudentException | InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateStudent() {
        try {
            String id = idField.getText().trim();
            if (id.isEmpty()) {
                throw new InvalidInputException("Select a student to update.");
            }
            Student student = collectFormData();
            studentService.updateStudent(id, student);
            loadTableData(studentService.getAllStudents());
            JOptionPane.showMessageDialog(this, "Student updated successfully!");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteStudent() {
        String id = idField.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a student to delete.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Delete student " + id + "?", 
            "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                studentService.deleteStudent(id);
                loadTableData(studentService.getAllStudents());
                clearForm();
                JOptionPane.showMessageDialog(this, "Student deleted successfully!");
            } catch (InvalidInputException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void searchStudent() {
        String query = searchField.getText().trim();
        if (query.isEmpty()) {
            loadTableData(studentService.getAllStudents());
            return;
        }
        try {
            Student s = studentService.searchStudent(query);
            // Java 8 compatible: use singletonList instead of List.of (Java 9+)
            loadTableData(java.util.Collections.singletonList(s));
            loadRowForStudent(s);
        } catch (InvalidInputException e) {
            List<Student> results = studentService.searchByName(query);
            if (results.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No students found.", "Search", JOptionPane.INFORMATION_MESSAGE);
            } else {
                loadTableData(results);
            }
        }
    }

    private void loadRowForStudent(Student s) {
        idField.setText(s.getId());
        nameField.setText(s.getName());
    }

    private Student collectFormData() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String dept = deptCombo.getSelectedItem() != null ? 
            deptCombo.getSelectedItem().toString().split(" - ")[0] : "";
        String batch = batchCombo.getSelectedItem() != null ? 
            batchCombo.getSelectedItem().toString() : "";
        String semester = semesterCombo.getSelectedItem() != null ? 
            semesterCombo.getSelectedItem().toString() : "";
        String theorySec = theorySectionCombo.getSelectedItem() != null ? 
            theorySectionCombo.getSelectedItem().toString() : "";
        String labSec = labSectionCombo.getSelectedItem() != null ? 
            labSectionCombo.getSelectedItem().toString() : "";
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        double cgpa = 0.0;
        try {
            cgpa = Double.parseDouble(cgpaField.getText().trim());
        } catch (NumberFormatException e) { }

        Student student = new Student(id, name, email, phone, dept, batch, semester, theorySec, labSec, cgpa);
        return student;
    }

    private void clearForm() {
        idField.setText("");
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        cgpaField.setText("");
        deptCombo.setSelectedIndex(0);
        batchCombo.setSelectedIndex(0);
        semesterCombo.setSelectedIndex(0);
        theorySectionCombo.setSelectedIndex(0);
        labSectionCombo.setSelectedIndex(0);
        studentTable.clearSelection();
        searchField.setText("");
        loadTableData(studentService.getAllStudents());
    }
}
