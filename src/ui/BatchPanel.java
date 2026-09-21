/*
 * Acadexa – Smart University Management System (ACADEXA)
 * BatchPanel.java - UI for batch management
 */

package ui;

import exception.InvalidInputException;
import model.Batch;
import model.Department;
import service.BatchService;
import service.DepartmentService;
import util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BatchPanel extends JPanel {

    private BatchService batchService;
    private DepartmentService departmentService;

    private JTable batchTable;
    private DefaultTableModel tableModel;
    private JTextField idField, totalField;
    private JComboBox<String> deptCombo, semesterCombo, theoryCombo, labCombo;

    public BatchPanel(BatchService bs, DepartmentService ds) {
        this.batchService = bs;
        this.departmentService = ds;

        setLayout(new BorderLayout());
        setBackground(Theme.BG_LIGHT);
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Batch Management");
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

        JLabel ft = new JLabel("Batch Information");
        ft.setFont(Theme.FONT_SECTION);
        ft.setForeground(Theme.TEXT_GREEN);
        p.add(ft, g); g.gridy++;

        addField(p, g, "Batch ID (e.g., CSE-23)", idField = new JTextField(12));
        
        deptCombo = new JComboBox<>();
        deptCombo.addItem("");
        for (Department d : departmentService.getAllDepartments()) {
            deptCombo.addItem(d.getDepartmentCode() + " - " + d.getDepartmentName());
        }
        addFormRow(p, g, "Department", deptCombo);

        semesterCombo = new JComboBox<>(new String[]{"", "1-1", "1-2", "2-1", "2-2", "3-1", "3-2", "4-1", "4-2"});
        addFormRow(p, g, "Semester", semesterCombo);

        theoryCombo = new JComboBox<>(new String[]{"", "A", "B", "C"});
        addFormRow(p, g, "Theory Section", theoryCombo);

        labCombo = new JComboBox<>(new String[]{"", "L1", "L2", "L3"});
        addFormRow(p, g, "Lab Section", labCombo);

        addField(p, g, "Total Students", totalField = new JTextField(12));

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
        
        addB.addActionListener(e -> addBatch());
        updB.addActionListener(e -> updateBatch());
        delB.addActionListener(e -> deleteBatch());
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

        String[] cols = {"Batch ID", "Department", "Semester", "Section", "Lab", "Students", "CC-1", "CC-2"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        batchTable = new JTable(tableModel);
        batchTable.setFont(Theme.FONT_SMALL);
        batchTable.setRowHeight(Theme.TABLE_ROW_HEIGHT);
        batchTable.setSelectionBackground(Theme.BG_HOVER);
        batchTable.getTableHeader().setFont(Theme.FONT_SMALL);
        batchTable.getTableHeader().setBackground(Theme.PRIMARY_COLOR);
        batchTable.getTableHeader().setForeground(Color.WHITE);

        batchTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) loadSelected();
        });

        p.add(new JScrollPane(batchTable), BorderLayout.CENTER);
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
        for (Batch b : batchService.getAllBatches()) {
            tableModel.addRow(new Object[]{
                b.getBatchId(), b.getDepartment(), b.getSemester(),
                b.getTheorySection(), b.getLabSection(), b.getTotalStudents(),
                b.getCc1Id().isEmpty() ? "Not Assigned" : b.getCc1Id(),
                b.getCc2Id().isEmpty() ? "Not Assigned" : b.getCc2Id()
            });
        }
    }

    private void loadSelected() {
        int r = batchTable.getSelectedRow();
        if (r >= 0) {
            idField.setText(tableModel.getValueAt(r, 0).toString());
            String dept = tableModel.getValueAt(r, 1).toString();
            for (int i = 0; i < deptCombo.getItemCount(); i++) {
                if (deptCombo.getItemAt(i).contains(dept)) {
                    deptCombo.setSelectedIndex(i); break;
                }
            }
            semesterCombo.setSelectedItem(tableModel.getValueAt(r, 2).toString());
            theoryCombo.setSelectedItem(tableModel.getValueAt(r, 3).toString());
            labCombo.setSelectedItem(tableModel.getValueAt(r, 4).toString());
            totalField.setText(tableModel.getValueAt(r, 5).toString());
        }
    }

    private void addBatch() {
        try {
            String dept = deptCombo.getSelectedItem() != null ?
                deptCombo.getSelectedItem().toString().split(" - ")[0] : "";
            Batch b = new Batch(idField.getText().trim(), dept,
                semesterCombo.getSelectedItem() != null ? semesterCombo.getSelectedItem().toString() : "",
                theoryCombo.getSelectedItem() != null ? theoryCombo.getSelectedItem().toString() : "",
                labCombo.getSelectedItem() != null ? labCombo.getSelectedItem().toString() : "");
            try { b.setTotalStudents(Integer.parseInt(totalField.getText().trim())); } catch (NumberFormatException e) { }
            batchService.addBatch(b);
            loadData(); clearForm();
            JOptionPane.showMessageDialog(this, "Batch added!");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateBatch() {
        try {
            String id = idField.getText().trim();
            if (id.isEmpty()) throw new InvalidInputException("Select a batch.");
            String dept = deptCombo.getSelectedItem() != null ?
                deptCombo.getSelectedItem().toString().split(" - ")[0] : "";
            Batch b = new Batch(id, dept,
                semesterCombo.getSelectedItem() != null ? semesterCombo.getSelectedItem().toString() : "",
                theoryCombo.getSelectedItem() != null ? theoryCombo.getSelectedItem().toString() : "",
                labCombo.getSelectedItem() != null ? labCombo.getSelectedItem().toString() : "");
            try { b.setTotalStudents(Integer.parseInt(totalField.getText().trim())); } catch (NumberFormatException e) { }
            batchService.updateBatch(id, b);
            loadData();
            JOptionPane.showMessageDialog(this, "Batch updated!");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteBatch() {
        String id = idField.getText().trim();
        if (id.isEmpty()) return;
        if (JOptionPane.showConfirmDialog(this, "Delete batch?", "Confirm",
            JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                batchService.deleteBatch(id);
                loadData(); clearForm();
                JOptionPane.showMessageDialog(this, "Batch deleted!");
            } catch (InvalidInputException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearForm() {
        idField.setText(""); totalField.setText("");
        deptCombo.setSelectedIndex(0); semesterCombo.setSelectedIndex(0);
        theoryCombo.setSelectedIndex(0); labCombo.setSelectedIndex(0);
        batchTable.clearSelection();
        loadData();
    }
}
