/*
 * Acadexa – Smart University Management System (ACADEXA)
 * RoomPanel.java - UI for room management with status indicators
 */

package ui;

import exception.InvalidInputException;
import model.Room;
import service.RoomService;
import util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RoomPanel extends JPanel {

    private RoomService roomService;
    private JTable roomTable;
    private DefaultTableModel tableModel;
    private JTextField roomField, floorField, capacityField;
    private JComboBox<String> typeCombo, statusCombo;

    public RoomPanel(RoomService rs) {
        this.roomService = rs;

        setLayout(new BorderLayout());
        setBackground(Theme.BG_LIGHT);
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Smart Room Management");
        title.setFont(Theme.FONT_DASHBOARD_TITLE);
        title.setForeground(Theme.TEXT_PRIMARY);
        add(title, BorderLayout.NORTH);

        // Status bar
        JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        statusBar.setBackground(Color.WHITE);
        statusBar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(5, 10, 5, 10)));

        int avail = roomService.getAvailableRoomCount();
        int total = roomService.getRoomCount();
        JLabel availLabel = new JLabel("Available: " + avail + "/" + total);
        availLabel.setFont(Theme.FONT_BODY);
        availLabel.setForeground(Theme.SUCCESS_COLOR);
        statusBar.add(availLabel);

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.setBackground(Theme.PRIMARY_COLOR);
        refreshBtn.setForeground(Color.WHITE);
        refreshBtn.setFocusPainted(false);
        refreshBtn.setBorderPainted(false);
        refreshBtn.addActionListener(e -> loadData());
        statusBar.add(refreshBtn);

        add(statusBar, BorderLayout.NORTH);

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

        JLabel ft = new JLabel("Room Information");
        ft.setFont(Theme.FONT_SECTION);
        ft.setForeground(Theme.TEXT_GREEN);
        p.add(ft, g); g.gridy++;

        addField(p, g, "Room Number", roomField = new JTextField(12));
        addField(p, g, "Floor", floorField = new JTextField(12));
        addField(p, g, "Capacity", capacityField = new JTextField(12));

        typeCombo = new JComboBox<>(new String[]{"Theory Room", "Computer Lab", "Electrical Lab", "Textile Lab"});
        addRow(p, g, "Room Type", typeCombo);

        statusCombo = new JComboBox<>(new String[]{"Available", "Occupied", "Maintenance"});
        addRow(p, g, "Status", statusCombo);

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

        addB.addActionListener(e -> addRoom());
        updB.addActionListener(e -> updateRoom());
        delB.addActionListener(e -> deleteRoom());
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

        String[] cols = {"Room No", "Floor", "Capacity", "Type", "Status"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        roomTable = new JTable(tableModel);
        roomTable.setFont(Theme.FONT_SMALL);
        roomTable.setRowHeight(Theme.TABLE_ROW_HEIGHT);
        roomTable.setSelectionBackground(Theme.BG_HOVER);
        roomTable.getTableHeader().setFont(Theme.FONT_SMALL);
        roomTable.getTableHeader().setBackground(Theme.PRIMARY_COLOR);
        roomTable.getTableHeader().setForeground(Color.WHITE);

        // Color-code status column
        roomTable.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (column == 4) {
                    String status = value.toString();
                    if (status.equals("Available")) setForeground(Theme.SUCCESS_COLOR);
                    else if (status.equals("Occupied")) setForeground(Theme.DANGER_COLOR);
                    else setForeground(Theme.WARNING_COLOR);
                }
                return c;
            }
        });

        roomTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) loadSelected();
        });

        p.add(new JScrollPane(roomTable), BorderLayout.CENTER);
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

    private void addRow(JPanel p, GridBagConstraints g, String label, JComboBox<String> cb) {
        JLabel l = new JLabel(label);
        l.setFont(Theme.FONT_SMALL);
        l.setForeground(Theme.TEXT_SECONDARY);
        p.add(l, g); g.gridy++;
        cb.setFont(Theme.FONT_BODY);
        p.add(cb, g); g.gridy++;
    }

    private void loadData() {
        tableModel.setRowCount(0);
        for (Room r : roomService.getAllRooms()) {
            tableModel.addRow(new Object[]{
                r.getRoomNo(), r.getFloor(), r.getCapacity(),
                r.getRoomType(), r.getStatus()
            });
        }
    }

    private void loadSelected() {
        int r = roomTable.getSelectedRow();
        if (r >= 0) {
            roomField.setText(tableModel.getValueAt(r, 0).toString());
            floorField.setText(tableModel.getValueAt(r, 1).toString());
            capacityField.setText(tableModel.getValueAt(r, 2).toString());
            typeCombo.setSelectedItem(tableModel.getValueAt(r, 3).toString());
            statusCombo.setSelectedItem(tableModel.getValueAt(r, 4).toString());
        }
    }

    private void addRoom() {
        try {
            Room room = new Room(roomField.getText().trim(),
                Integer.parseInt(floorField.getText().trim()),
                Integer.parseInt(capacityField.getText().trim()),
                typeCombo.getSelectedItem() != null ? typeCombo.getSelectedItem().toString() : "",
                statusCombo.getSelectedItem() != null ? statusCombo.getSelectedItem().toString() : "");
            roomService.addRoom(room);
            loadData(); clearForm();
            JOptionPane.showMessageDialog(this, "Room added!");
        } catch (InvalidInputException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateRoom() {
        try {
            String roomNo = roomField.getText().trim();
            if (roomNo.isEmpty()) throw new InvalidInputException("Select a room.");
            Room room = new Room(roomNo,
                Integer.parseInt(floorField.getText().trim()),
                Integer.parseInt(capacityField.getText().trim()),
                typeCombo.getSelectedItem() != null ? typeCombo.getSelectedItem().toString() : "",
                statusCombo.getSelectedItem() != null ? statusCombo.getSelectedItem().toString() : "");
            roomService.updateRoom(roomNo, room);
            loadData();
            JOptionPane.showMessageDialog(this, "Room updated!");
        } catch (InvalidInputException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteRoom() {
        String roomNo = roomField.getText().trim();
        if (roomNo.isEmpty()) return;
        if (JOptionPane.showConfirmDialog(this, "Delete room?", "Confirm",
            JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                roomService.deleteRoom(roomNo);
                loadData(); clearForm();
                JOptionPane.showMessageDialog(this, "Room deleted!");
            } catch (InvalidInputException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearForm() {
        roomField.setText(""); floorField.setText(""); capacityField.setText("");
        typeCombo.setSelectedIndex(0); statusCombo.setSelectedIndex(0);
        roomTable.clearSelection();
        loadData();
    }
}
