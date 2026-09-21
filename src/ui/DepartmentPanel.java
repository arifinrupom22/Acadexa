/*
 * Acadexa – Smart University Management System (ACADEXA)
 * DepartmentPanel.java - UI for department management
 */

package ui;

import exception.InvalidInputException;
import model.Department;
import service.DepartmentService;
import service.StudentService;
import service.TeacherService;
import service.CourseService;
import util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DepartmentPanel extends JPanel {

    private DepartmentService departmentService;
    private StudentService studentService;
    private TeacherService teacherService;
    private CourseService courseService;

    private JTable deptTable;
    private DefaultTableModel tableModel;
    private JTextField idField, nameField, codeField, headField;

    public DepartmentPanel(DepartmentService ds, StudentService ss, 
                           TeacherService ts, CourseService cs) {
        this.departmentService = ds;
        this.studentService = ss;
        this.teacherService = ts;
        this.courseService = cs;

        setLayout(new BorderLayout());
        setBackground(Theme.BG_LIGHT);
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Department Management");
        title.setFont(Theme.FONT_DASHBOARD_TITLE);
        title.setForeground(Theme.TEXT_PRIMARY);
        add(title, BorderLayout.NORTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        split.setResizeWeight(0.3);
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

        JLabel ft = new JLabel("Department Information");
        ft.setFont(Theme.FONT_SECTION);
        ft.setForeground(Theme.TEXT_GREEN);
        p.add(ft, g); g.gridy++;

        addField(p, g, "Dept ID", idField = new JTextField(12));
        addField(p, g, "Name", nameField = new JTextField(12));
        addField(p, g, "Code (CSE, EEE, etc.)", codeField = new JTextField(12));
        addField(p, g, "Department Head", headField = new JTextField(12));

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
        
        addB.addActionListener(e -> addDept());
        updB.addActionListener(e -> updateDept());
        delB.addActionListener(e -> deleteDept());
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

        String[] cols = {"ID", "Name", "Code", "Head", "Students", "Teachers", "Courses"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        deptTable = new JTable(tableModel);
        deptTable.setFont(Theme.FONT_SMALL);
        deptTable.setRowHeight(Theme.TABLE_ROW_HEIGHT);
        deptTable.setSelectionBackground(Theme.BG_HOVER);
        deptTable.getTableHeader().setFont(Theme.FONT_SMALL);
        deptTable.getTableHeader().setBackground(Theme.PRIMARY_COLOR);
        deptTable.getTableHeader().setForeground(Color.WHITE);

        deptTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) loadSelected();
        });

        p.add(new JScrollPane(deptTable), BorderLayout.CENTER);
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

    private void loadData() {
        tableModel.setRowCount(0);
        for (Department d : departmentService.getAllDepartments()) {
            String code = d.getDepartmentCode();
            tableModel.addRow(new Object[]{
                d.getDepartmentId(), d.getDepartmentName(), code, d.getDepartmentHead(),
                studentService.getStudentCountByDepartment(code),
                teacherService.getTeacherCountByDepartment(code),
                courseService.getCourseCountByDepartment(code)
            });
        }
    }

    private void loadSelected() {
        int r = deptTable.getSelectedRow();
        if (r >= 0) {
            idField.setText(tableModel.getValueAt(r, 0).toString());
            nameField.setText(tableModel.getValueAt(r, 1).toString());
            codeField.setText(tableModel.getValueAt(r, 2).toString());
            headField.setText(tableModel.getValueAt(r, 3).toString());
        }
    }

    private void addDept() {
        try {
            Department d = new Department(idField.getText().trim(), nameField.getText().trim(),
                codeField.getText().trim(), headField.getText().trim());
            departmentService.addDepartment(d);
            loadData(); clearForm();
            JOptionPane.showMessageDialog(this, "Department added!");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateDept() {
        try {
            String id = idField.getText().trim();
            if (id.isEmpty()) throw new InvalidInputException("Select a department.");
            Department d = new Department(id, nameField.getText().trim(), codeField.getText().trim(), headField.getText().trim());
            departmentService.updateDepartment(id, d);
            loadData();
            JOptionPane.showMessageDialog(this, "Department updated!");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteDept() {
        String id = idField.getText().trim();
        if (id.isEmpty()) return;
        if (JOptionPane.showConfirmDialog(this, "Delete department?", "Confirm",
            JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                departmentService.deleteDepartment(id);
                loadData(); clearForm();
                JOptionPane.showMessageDialog(this, "Department deleted!");
            } catch (InvalidInputException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearForm() {
        idField.setText(""); nameField.setText(""); codeField.setText(""); headField.setText("");
        deptTable.clearSelection();
        loadData();
    }
}
