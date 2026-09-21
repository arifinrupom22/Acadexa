/*
 * Acadexa – Smart University Management System (ACADEXA)
 * BatchCCPanel.java - UI for Batch Course Coordinator (CC) management
 */

package ui;

import exception.InvalidInputException;
import model.Batch;
import model.Teacher;
import service.BatchService;
import service.TeacherService;
import util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BatchCCPanel extends JPanel {

    private BatchService batchService;
    private TeacherService teacherService;

    private JTable ccTable;
    private DefaultTableModel tableModel;
    private JComboBox<String> batchCombo, cc1Combo, cc2Combo;
    private JLabel currentCC1Label, currentCC2Label;

    public BatchCCPanel(BatchService bs, TeacherService ts) {
        this.batchService = bs;
        this.teacherService = ts;

        setLayout(new BorderLayout());
        setBackground(Theme.BG_LIGHT);
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Batch Course Coordinator Management");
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

        JLabel ft = new JLabel("Assign Course Coordinators");
        ft.setFont(Theme.FONT_SECTION);
        ft.setForeground(Theme.TEXT_GREEN);
        p.add(ft, g); g.gridy++;

        // Batch selection
        batchCombo = new JComboBox<>();
        batchCombo.addItem("");
        for (Batch b : batchService.getAllBatches()) {
            batchCombo.addItem(b.getBatchId());
        }
        addRow(p, g, "Select Batch", batchCombo);
        batchCombo.addActionListener(e -> updateCCInfo());

        g.insets = new Insets(10, 0, 3, 0);
        JLabel currentLabel = new JLabel("Current CC Information:");
        currentLabel.setFont(Theme.FONT_BODY);
        currentLabel.setForeground(Theme.TEXT_PRIMARY);
        p.add(currentLabel, g); g.gridy++;

        currentCC1Label = new JLabel("CC-1: Not Assigned");
        currentCC1Label.setFont(Theme.FONT_SMALL);
        currentCC1Label.setForeground(Theme.TEXT_SECONDARY);
        p.add(currentCC1Label, g); g.gridy++;

        currentCC2Label = new JLabel("CC-2: Not Assigned");
        currentCC2Label.setFont(Theme.FONT_SMALL);
        currentCC2Label.setForeground(Theme.TEXT_SECONDARY);
        p.add(currentCC2Label, g); g.gridy++;

        // Teacher selection
        g.insets = new Insets(10, 0, 3, 0);
        JLabel assignLabel = new JLabel("Assign Coordinators:");
        assignLabel.setFont(Theme.FONT_BODY);
        assignLabel.setForeground(Theme.TEXT_PRIMARY);
        p.add(assignLabel, g); g.gridy++;

        cc1Combo = new JComboBox<>();
        cc2Combo = new JComboBox<>();
        updateTeacherCombos();

        addRow(p, g, "CC-1 (Teacher)", cc1Combo);
        addRow(p, g, "CC-2 (Teacher)", cc2Combo);

        g.insets = new Insets(10, 0, 3, 0);
        JPanel bp = new JPanel(new GridLayout(2, 3, 5, 5));
        bp.setBackground(Color.WHITE);

        JButton assign1 = new JButton("Assign CC-1"); assign1.setBackground(Theme.PRIMARY_COLOR);
        JButton assign2 = new JButton("Assign CC-2"); assign2.setBackground(Theme.INFO_COLOR);
        JButton remove1 = new JButton("Remove CC-1"); remove1.setBackground(Theme.DANGER_COLOR);
        JButton remove2 = new JButton("Remove CC-2"); remove2.setBackground(Theme.WARNING_COLOR);
        JButton clearBtn = new JButton("Clear"); clearBtn.setBackground(Color.GRAY);

        for (JButton b : new JButton[]{assign1, assign2, remove1, remove2, clearBtn}) {
            b.setFont(Theme.FONT_SMALL);
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setBorderPainted(false);
            b.setPreferredSize(new Dimension(100, 32));
        }

        assign1.addActionListener(e -> assignCC1());
        assign2.addActionListener(e -> assignCC2());
        remove1.addActionListener(e -> removeCC1());
        remove2.addActionListener(e -> removeCC2());
        clearBtn.addActionListener(e -> clearForm());

        bp.add(assign1); bp.add(assign2);
        bp.add(remove1); bp.add(remove2); bp.add(clearBtn);
        p.add(bp, g);

        return p;
    }

    private JPanel createTablePanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(10, 10, 10, 10)));

        String[] cols = {"Batch ID", "Department", "Semester", "CC-1 ID", "CC-1 Name", "CC-2 ID", "CC-2 Name"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        ccTable = new JTable(tableModel);
        ccTable.setFont(Theme.FONT_SMALL);
        ccTable.setRowHeight(Theme.TABLE_ROW_HEIGHT);
        ccTable.setSelectionBackground(Theme.BG_HOVER);
        ccTable.getTableHeader().setFont(Theme.FONT_SMALL);
        ccTable.getTableHeader().setBackground(Theme.PRIMARY_COLOR);
        ccTable.getTableHeader().setForeground(Color.WHITE);

        p.add(new JScrollPane(ccTable), BorderLayout.CENTER);
        loadData();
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

    private void updateTeacherCombos() {
        cc1Combo.removeAllItems(); cc2Combo.removeAllItems();
        cc1Combo.addItem(""); cc2Combo.addItem("");
        for (Teacher t : teacherService.getAllTeachers()) {
            String item = t.getId() + " - " + t.getName();
            cc1Combo.addItem(item);
            cc2Combo.addItem(item);
        }
    }

    private void updateCCInfo() {
        String batchId = batchCombo.getSelectedItem() != null ? batchCombo.getSelectedItem().toString() : "";
        if (batchId.isEmpty()) {
            currentCC1Label.setText("CC-1: Not Assigned");
            currentCC2Label.setText("CC-2: Not Assigned");
            return;
        }
        Batch b = batchService.getBatchById(batchId);
        if (b != null) {
            String cc1 = b.getCc1Id().isEmpty() ? "Not Assigned" : b.getCc1Id() + " - " + getTeacherName(b.getCc1Id());
            String cc2 = b.getCc2Id().isEmpty() ? "Not Assigned" : b.getCc2Id() + " - " + getTeacherName(b.getCc2Id());
            currentCC1Label.setText("CC-1: " + cc1);
            currentCC2Label.setText("CC-2: " + cc2);
        }
    }

    private String getTeacherName(String id) {
        for (Teacher t : teacherService.getAllTeachers()) {
            if (t.getId().equals(id)) return t.getName();
        }
        return "Unknown";
    }

    private void loadData() {
        tableModel.setRowCount(0);
        for (Batch b : batchService.getAllBatches()) {
            String cc1Name = b.getCc1Id().isEmpty() ? "" : getTeacherName(b.getCc1Id());
            String cc2Name = b.getCc2Id().isEmpty() ? "" : getTeacherName(b.getCc2Id());
            tableModel.addRow(new Object[]{
                b.getBatchId(), b.getDepartment(), b.getSemester(),
                b.getCc1Id().isEmpty() ? "N/A" : b.getCc1Id(),
                cc1Name.isEmpty() ? "N/A" : cc1Name,
                b.getCc2Id().isEmpty() ? "N/A" : b.getCc2Id(),
                cc2Name.isEmpty() ? "N/A" : cc2Name
            });
        }
    }

    private void assignCC1() {
        String batchId = batchCombo.getSelectedItem() != null ? batchCombo.getSelectedItem().toString() : "";
        String teacher = cc1Combo.getSelectedItem() != null ? cc1Combo.getSelectedItem().toString() : "";
        if (batchId.isEmpty() || teacher.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select batch and teacher.");
            return;
        }
        try {
            batchService.assignCC1(batchId, teacher.split(" - ")[0]);
            loadData(); updateCCInfo();
            JOptionPane.showMessageDialog(this, "CC-1 assigned!");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void assignCC2() {
        String batchId = batchCombo.getSelectedItem() != null ? batchCombo.getSelectedItem().toString() : "";
        String teacher = cc2Combo.getSelectedItem() != null ? cc2Combo.getSelectedItem().toString() : "";
        if (batchId.isEmpty() || teacher.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select batch and teacher.");
            return;
        }
        try {
            batchService.assignCC2(batchId, teacher.split(" - ")[0]);
            loadData(); updateCCInfo();
            JOptionPane.showMessageDialog(this, "CC-2 assigned!");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void removeCC1() {
        String batchId = batchCombo.getSelectedItem() != null ? batchCombo.getSelectedItem().toString() : "";
        if (batchId.isEmpty()) return;
        try {
            batchService.removeCC1(batchId);
            loadData(); updateCCInfo();
            JOptionPane.showMessageDialog(this, "CC-1 removed!");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void removeCC2() {
        String batchId = batchCombo.getSelectedItem() != null ? batchCombo.getSelectedItem().toString() : "";
        if (batchId.isEmpty()) return;
        try {
            batchService.removeCC2(batchId);
            loadData(); updateCCInfo();
            JOptionPane.showMessageDialog(this, "CC-2 removed!");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        batchCombo.setSelectedIndex(0);
        cc1Combo.setSelectedIndex(0); cc2Combo.setSelectedIndex(0);
        currentCC1Label.setText("CC-1: Not Assigned");
        currentCC2Label.setText("CC-2: Not Assigned");
    }
}
