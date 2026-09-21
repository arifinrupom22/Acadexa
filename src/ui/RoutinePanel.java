/*
 * Acadexa – Smart University Management System (ACADEXA)
 * RoutinePanel.java - UI for routine management with timetable view
 * OOP Concepts: Exception Handling (custom exceptions for conflicts)
 */

package ui;

import exception.*;
import model.*;
import service.*;
import util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class RoutinePanel extends JPanel {

    private RoutineService routineService;
    private CourseService courseService;
    private TeacherService teacherService;
    private RoomService roomService;
    private BatchService batchService;

    private JTable routineTable;
    private DefaultTableModel tableModel;
    private JTextField idField, startField, endField;
    private JComboBox<String> deptCombo, batchCombo, semesterCombo;
    private JComboBox<String> sectionCombo, labCombo, courseCombo;
    private JComboBox<String> teacherCombo, roomCombo, dayCombo;
    private JTextField searchField;

    public RoutinePanel(RoutineService rs, CourseService cs, TeacherService ts,
                        RoomService rms, BatchService bs) {
        this.routineService = rs;
        this.courseService = cs;
        this.teacherService = ts;
        this.roomService = rms;
        this.batchService = bs;

        setLayout(new BorderLayout());
        setBackground(Theme.BG_LIGHT);
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Routine Management");
        title.setFont(Theme.FONT_DASHBOARD_TITLE);
        title.setForeground(Theme.TEXT_PRIMARY);
        add(title, BorderLayout.NORTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        split.setResizeWeight(0.4);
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
        g.insets = new Insets(2, 0, 2, 0);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1.0;

        JLabel ft = new JLabel("Routine Entry");
        ft.setFont(Theme.FONT_SECTION);
        ft.setForeground(Theme.TEXT_GREEN);
        p.add(ft, g); g.gridy++;

        addRow(p, g, "Routine ID", idField = new JTextField(12));

        deptCombo = new JComboBox<>();
        deptCombo.addItem(""); deptCombo.addItem("CSE"); deptCombo.addItem("EEE");
        deptCombo.addItem("TEX"); deptCombo.addItem("Fashion"); deptCombo.addItem("IPE");
        addRow(p, g, "Department", deptCombo);

        batchCombo = new JComboBox<>();
        batchCombo.addItem("");
        for (Batch b : batchService.getAllBatches()) {
            batchCombo.addItem(b.getBatchId());
        }
        addRow(p, g, "Batch", batchCombo);

        semesterCombo = new JComboBox<>(new String[]{"", "1-1", "1-2", "2-1", "2-2", "3-1", "3-2", "4-1", "4-2"});
        addRow(p, g, "Semester", semesterCombo);

        sectionCombo = new JComboBox<>(new String[]{"", "A", "B", "C"});
        addRow(p, g, "Theory Section", sectionCombo);

        labCombo = new JComboBox<>(new String[]{"", "L1", "L2", "L3"});
        addRow(p, g, "Lab Section", labCombo);

        courseCombo = new JComboBox<>();
        courseCombo.addItem("");
        for (Course c : courseService.getAllCourses()) {
            courseCombo.addItem(c.getCourseCode() + " - " + c.getCourseName());
        }
        addRow(p, g, "Course", courseCombo);

        teacherCombo = new JComboBox<>();
        teacherCombo.addItem("");
        for (Teacher t : teacherService.getAllTeachers()) {
            teacherCombo.addItem(t.getId() + " - " + t.getName());
        }
        addRow(p, g, "Teacher", teacherCombo);

        roomCombo = new JComboBox<>();
        roomCombo.addItem("");
        for (Room r : roomService.getAllRooms()) {
            roomCombo.addItem(r.getRoomNo() + " (" + r.getRoomType() + ")");
        }
        addRow(p, g, "Room", roomCombo);

        dayCombo = new JComboBox<>(new String[]{"", "Saturday", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday"});
        addRow(p, g, "Day", dayCombo);

        addRow(p, g, "Start (HH:MM)", startField = new JTextField(12));
        addRow(p, g, "End (HH:MM)", endField = new JTextField(12));

        g.insets = new Insets(8, 0, 3, 0);
        JPanel bp = new JPanel(new GridLayout(2, 3, 5, 5));
        bp.setBackground(Color.WHITE);

        JButton addB = new JButton("Add"); addB.setBackground(Theme.PRIMARY_COLOR);
        JButton delB = new JButton("Delete"); delB.setBackground(Theme.DANGER_COLOR);
        JButton clrB = new JButton("Clear"); clrB.setBackground(Color.GRAY);

        for (JButton b : new JButton[]{addB, delB, clrB}) {
            b.setFont(Theme.FONT_SMALL);
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setBorderPainted(false);
            b.setPreferredSize(new Dimension(90, 32));
        }

        addB.addActionListener(e -> addRoutine());
        delB.addActionListener(e -> deleteRoutine());
        clrB.addActionListener(e -> clearForm());

        bp.add(addB); bp.add(delB); bp.add(clrB);
        p.add(bp, g);

        return p;
    }

    private JPanel createTablePanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(10, 10, 10, 10)));

        // Search bar
        JPanel searchPanel = new JPanel(new BorderLayout(5, 0));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(new EmptyBorder(0, 0, 8, 0));

        JComboBox<String> filterCombo = new JComboBox<>(new String[]{"All", "By Department", "By Batch", "By Day"});
        searchField = new JTextField();
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR), new EmptyBorder(5, 8, 5, 8)));

        JButton filterBtn = new JButton("Filter");
        filterBtn.setBackground(Theme.PRIMARY_COLOR);
        filterBtn.setForeground(Color.WHITE);
        filterBtn.setFocusPainted(false);
        filterBtn.setBorderPainted(false);
        filterBtn.addActionListener(e -> filterRoutines(filterCombo.getSelectedItem().toString()));

        searchPanel.add(filterCombo, BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(filterBtn, BorderLayout.EAST);

        p.add(searchPanel, BorderLayout.NORTH);

        // Table
        String[] cols = {"ID", "Department", "Batch", "Semester", "Section/Lab", 
                         "Course", "Teacher", "Room", "Day", "Start", "End"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        routineTable = new JTable(tableModel);
        routineTable.setFont(Theme.FONT_SMALL);
        routineTable.setRowHeight(Theme.TABLE_ROW_HEIGHT);
        routineTable.setSelectionBackground(Theme.BG_HOVER);
        routineTable.getTableHeader().setFont(Theme.FONT_SMALL);
        routineTable.getTableHeader().setBackground(Theme.PRIMARY_COLOR);
        routineTable.getTableHeader().setForeground(Color.WHITE);

        p.add(new JScrollPane(routineTable), BorderLayout.CENTER);
        loadData(routineService.getAllRoutines());
        return p;
    }

    private void addRow(JPanel p, GridBagConstraints g, String label, JComponent field) {
        JLabel l = new JLabel(label);
        l.setFont(Theme.FONT_SMALL);
        l.setForeground(Theme.TEXT_SECONDARY);
        p.add(l, g); g.gridy++;
        if (field instanceof JTextField) {
            ((JTextField) field).setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER_COLOR), new EmptyBorder(4, 6, 4, 6)));
            ((JTextField) field).setFont(Theme.FONT_SMALL);
        }
        field.setFont(Theme.FONT_SMALL);
        p.add(field, g); g.gridy++;
    }

    private void loadData(List<Routine> routines) {
        tableModel.setRowCount(0);
        for (Routine r : routines) {
            String secLab = r.getTheorySection();
            if (!r.getLabSection().isEmpty()) secLab += "/" + r.getLabSection();
            tableModel.addRow(new Object[]{
                r.getRoutineId(), r.getDepartment(), r.getBatch(), r.getSemester(),
                secLab, r.getCourseCode(), r.getTeacherId(), r.getRoomNo(),
                r.getDay(), r.getStartTime(), r.getEndTime()
            });
        }
    }

    private void filterRoutines(String filterType) {
        String query = searchField.getText().trim();
        List<Routine> result;
        switch (filterType) {
            case "By Department":
                result = routineService.getRoutinesByDepartment(query);
                break;
            case "By Batch":
                result = routineService.getRoutinesByBatch(query);
                break;
            case "By Day":
                result = routineService.getRoutinesByDay(query);
                break;
            default:
                result = routineService.getAllRoutines();
        }
        loadData(result);
    }

    private void addRoutine() {
        try {
            String dept = deptCombo.getSelectedItem() != null ? deptCombo.getSelectedItem().toString() : "";
            String batch = batchCombo.getSelectedItem() != null ? batchCombo.getSelectedItem().toString() : "";
            String sem = semesterCombo.getSelectedItem() != null ? semesterCombo.getSelectedItem().toString() : "";
            String sec = sectionCombo.getSelectedItem() != null ? sectionCombo.getSelectedItem().toString() : "";
            String lab = labCombo.getSelectedItem() != null ? labCombo.getSelectedItem().toString() : "";
            String course = courseCombo.getSelectedItem() != null ? courseCombo.getSelectedItem().toString().split(" - ")[0] : "";
            String teacher = teacherCombo.getSelectedItem() != null ? teacherCombo.getSelectedItem().toString().split(" - ")[0] : "";
            String room = roomCombo.getSelectedItem() != null ? roomCombo.getSelectedItem().toString().split(" ")[0] : "";
            String day = dayCombo.getSelectedItem() != null ? dayCombo.getSelectedItem().toString() : "";
            String start = startField.getText().trim();
            String end = endField.getText().trim();

            Routine routine = new Routine(idField.getText().trim(), dept, batch, sem, sec, lab,
                                         course, teacher, room, day, start, end);
            routineService.addRoutine(routine);
            loadData(routineService.getAllRoutines());
            clearForm();
            JOptionPane.showMessageDialog(this, "Routine entry added!");
        } catch (RoomConflictException | TeacherConflictException | 
                 BatchConflictException | InvalidScheduleException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Schedule Conflict", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteRoutine() {
        int row = routineTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a routine entry."); return; }
        String id = tableModel.getValueAt(row, 0).toString();
        if (JOptionPane.showConfirmDialog(this, "Delete routine entry?", "Confirm",
            JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                routineService.deleteRoutine(id);
                loadData(routineService.getAllRoutines());
                JOptionPane.showMessageDialog(this, "Routine entry deleted!");
            } catch (InvalidScheduleException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearForm() {
        idField.setText(""); startField.setText(""); endField.setText("");
        deptCombo.setSelectedIndex(0); batchCombo.setSelectedIndex(0);
        semesterCombo.setSelectedIndex(0); sectionCombo.setSelectedIndex(0);
        labCombo.setSelectedIndex(0); courseCombo.setSelectedIndex(0);
        teacherCombo.setSelectedIndex(0); roomCombo.setSelectedIndex(0);
        dayCombo.setSelectedIndex(0);
        loadData(routineService.getAllRoutines());
    }
}
