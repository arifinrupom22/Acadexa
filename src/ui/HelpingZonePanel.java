/*
 * Acadexa – Smart University Management System (ACADEXA)
 * HelpingZonePanel.java - UI for Acadexa Student Helping Zone
 */

package ui;

import exception.InvalidInputException;
import model.HelpingRequest;
import service.HelpingZoneService;
import util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HelpingZonePanel extends JPanel {

    private HelpingZoneService helpingZoneService;
    private String userId;
    private String userRole;

    private JTable requestTable;
    private DefaultTableModel tableModel;
    private JTextField subjectField, searchField;
    private JTextArea descArea, replyArea;
    private JComboBox<String> categoryCombo;
    private JLabel statusCountLabel;

    public HelpingZonePanel(HelpingZoneService hzs, String userId, String role) {
        this.helpingZoneService = hzs;
        this.userId = userId;
        this.userRole = role;

        setLayout(new BorderLayout());
        setBackground(Theme.BG_LIGHT);
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Acadexa Student Helping Zone");
        title.setFont(Theme.FONT_DASHBOARD_TITLE);
        title.setForeground(Theme.TEXT_GREEN);
        add(title, BorderLayout.NORTH);

        // Status bar
        JPanel statusBar = createStatusBar();
        add(statusBar, BorderLayout.NORTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        split.setResizeWeight(0.35);
        split.setBorder(null);

        if (role.equals("Student")) {
            split.setLeftComponent(createStudentForm());
        } else {
            split.setLeftComponent(createStaffForm());
        }
        split.setRightComponent(createTablePanel());
        add(split, BorderLayout.CENTER);
    }

    private JPanel createStatusBar() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(5, 10, 5, 10)));

        int total = helpingZoneService.getTotalRequests();
        int pending = helpingZoneService.getPendingCount();
        int inProgress = helpingZoneService.getInProgressCount();
        int resolved = helpingZoneService.getResolvedCount();

        p.add(createStatLabel("Total: " + total, Theme.TEXT_PRIMARY));
        p.add(createStatLabel("Pending: " + pending, Theme.DANGER_COLOR));
        p.add(createStatLabel("In Progress: " + inProgress, Theme.WARNING_COLOR));
        p.add(createStatLabel("Resolved: " + resolved, Theme.SUCCESS_COLOR));

        statusCountLabel = new JLabel("");
        statusCountLabel.setFont(Theme.FONT_SMALL);

        return p;
    }

    private JLabel createStatLabel(String text, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(Theme.FONT_BODY);
        label.setForeground(color);
        return label;
    }

    private JPanel createStudentForm() {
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

        JLabel ft = new JLabel("Submit a Request");
        ft.setFont(Theme.FONT_SECTION);
        ft.setForeground(Theme.TEXT_GREEN);
        p.add(ft, g); g.gridy++;

        categoryCombo = new JComboBox<>(new String[]{"Academic", "Routine", "Exam", 
            "Lab", "Fee", "Scholarship", "Others"});
        addRow(p, g, "Category", categoryCombo);

        JLabel subLabel = new JLabel("Subject:");
        subLabel.setFont(Theme.FONT_SMALL);
        subLabel.setForeground(Theme.TEXT_SECONDARY);
        p.add(subLabel, g); g.gridy++;

        subjectField = new JTextField(15);
        subjectField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR), new EmptyBorder(5, 8, 5, 8)));
        subjectField.setFont(Theme.FONT_BODY);
        p.add(subjectField, g); g.gridy++;

        JLabel descLabel = new JLabel("Description:");
        descLabel.setFont(Theme.FONT_SMALL);
        descLabel.setForeground(Theme.TEXT_SECONDARY);
        p.add(descLabel, g); g.gridy++;

        descArea = new JTextArea(4, 15);
        descArea.setFont(Theme.FONT_BODY);
        descArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR), new EmptyBorder(5, 8, 5, 8)));
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        JScrollPane descScroll = new JScrollPane(descArea);
        p.add(descScroll, g); g.gridy++;

        g.insets = new Insets(8, 0, 3, 0);
        JButton submitBtn = new JButton("Submit Request");
        submitBtn.setBackground(Theme.PRIMARY_COLOR);
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setFocusPainted(false);
        submitBtn.setBorderPainted(false);
        submitBtn.setPreferredSize(new Dimension(150, 35));
        submitBtn.addActionListener(e -> submitRequest());
        p.add(submitBtn, g);

        return p;
    }

    private JPanel createStaffForm() {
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

        JLabel ft = new JLabel("Manage Requests");
        ft.setFont(Theme.FONT_SECTION);
        ft.setForeground(Theme.TEXT_GREEN);
        p.add(ft, g); g.gridy++;

        JLabel replyLabel = new JLabel("Reply to Request:");
        replyLabel.setFont(Theme.FONT_SMALL);
        replyLabel.setForeground(Theme.TEXT_SECONDARY);
        p.add(replyLabel, g); g.gridy++;

        replyArea = new JTextArea(4, 15);
        replyArea.setFont(Theme.FONT_BODY);
        replyArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR), new EmptyBorder(5, 8, 5, 8)));
        replyArea.setLineWrap(true);
        replyArea.setWrapStyleWord(true);
        JScrollPane replyScroll = new JScrollPane(replyArea);
        p.add(replyScroll, g); g.gridy++;

        g.insets = new Insets(8, 0, 3, 0);
        JPanel bp = new JPanel(new GridLayout(3, 1, 5, 5));
        bp.setBackground(Color.WHITE);

        JButton replyBtn = new JButton("Reply"); replyBtn.setBackground(Theme.INFO_COLOR);
        JButton resolveBtn = new JButton("Mark Resolved"); resolveBtn.setBackground(Theme.SUCCESS_COLOR);
        JButton rejectBtn = new JButton("Reject"); rejectBtn.setBackground(Theme.DANGER_COLOR);

        for (JButton b : new JButton[]{replyBtn, resolveBtn, rejectBtn}) {
            b.setFont(Theme.FONT_SMALL);
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setBorderPainted(false);
            b.setPreferredSize(new Dimension(140, 32));
        }

        replyBtn.addActionListener(e -> replyToRequest());
        resolveBtn.addActionListener(e -> markResolved());
        rejectBtn.addActionListener(e -> rejectRequest());

        bp.add(replyBtn); bp.add(resolveBtn); bp.add(rejectBtn);
        p.add(bp, g);

        return p;
    }

    private JPanel createTablePanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(10, 10, 10, 10)));

        // Filter bar
        JPanel filterPanel = new JPanel(new BorderLayout(5, 0));
        filterPanel.setBackground(Color.WHITE);
        filterPanel.setBorder(new EmptyBorder(0, 0, 8, 0));

        JComboBox<String> filterCombo = new JComboBox<>(
            new String[]{"All", "Pending", "In Progress", "Resolved", "Rejected"});
        filterCombo.addActionListener(e -> filterRequests(
            filterCombo.getSelectedItem().toString()));

        filterPanel.add(filterCombo, BorderLayout.WEST);
        p.add(filterPanel, BorderLayout.NORTH);

        // Table
        String[] cols = {"ID", "Student", "Category", "Subject", "Date", "Status", "Reply"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        requestTable = new JTable(tableModel);
        requestTable.setFont(Theme.FONT_SMALL);
        requestTable.setRowHeight(Theme.TABLE_ROW_HEIGHT);
        requestTable.setSelectionBackground(Theme.BG_HOVER);
        requestTable.getTableHeader().setFont(Theme.FONT_SMALL);
        requestTable.getTableHeader().setBackground(Theme.PRIMARY_COLOR);
        requestTable.getTableHeader().setForeground(Color.WHITE);

        // Color status
        requestTable.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (column == 5) {
                    String status = value.toString();
                    if (status.equals("Pending")) setForeground(Theme.DANGER_COLOR);
                    else if (status.equals("In Progress")) setForeground(Theme.WARNING_COLOR);
                    else if (status.equals("Resolved")) setForeground(Theme.SUCCESS_COLOR);
                    else setForeground(Theme.TEXT_SECONDARY);
                }
                return c;
            }
        });

        p.add(new JScrollPane(requestTable), BorderLayout.CENTER);
        loadData(helpingZoneService.getAllRequests());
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

    private void loadData(List<HelpingRequest> requests) {
        tableModel.setRowCount(0);
        for (HelpingRequest r : requests) {
            String replyPreview = r.getReply() != null && !r.getReply().isEmpty() ?
                r.getReply().substring(0, Math.min(r.getReply().length(), 30)) + "..." : "";
            tableModel.addRow(new Object[]{
                r.getRequestId(), r.getStudentId(), r.getCategory(),
                r.getSubject(), r.getSubmissionDate(), r.getStatus(), replyPreview
            });
        }
    }

    private void filterRequests(String filter) {
        if (filter.equals("All")) {
            loadData(helpingZoneService.getAllRequests());
        } else {
            loadData(helpingZoneService.getRequestsByStatus(filter));
        }
    }

    private void submitRequest() {
        try {
            String id = "REQ-" + System.currentTimeMillis();
            HelpingRequest hr = new HelpingRequest(id, userId,
                categoryCombo.getSelectedItem() != null ? categoryCombo.getSelectedItem().toString() : "",
                subjectField.getText().trim(), descArea.getText().trim());
            helpingZoneService.addRequest(hr);
            subjectField.setText(""); descArea.setText("");
            loadData(helpingZoneService.getRequestsByStudent(userId));
            JOptionPane.showMessageDialog(this, "Request submitted! Your ID: " + id);
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void replyToRequest() {
        int row = requestTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a request."); return; }
        String id = tableModel.getValueAt(row, 0).toString();
        String reply = replyArea.getText().trim();
        if (reply.isEmpty()) { JOptionPane.showMessageDialog(this, "Enter your reply."); return; }
        try {
            helpingZoneService.replyToRequest(id, reply, userId);
            replyArea.setText("");
            loadData(helpingZoneService.getAllRequests());
            JOptionPane.showMessageDialog(this, "Reply sent!");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void markResolved() {
        int row = requestTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a request."); return; }
        String id = tableModel.getValueAt(row, 0).toString();
        try {
            helpingZoneService.markResolved(id);
            loadData(helpingZoneService.getAllRequests());
            JOptionPane.showMessageDialog(this, "Request resolved!");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void rejectRequest() {
        int row = requestTable.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a request."); return; }
        String id = tableModel.getValueAt(row, 0).toString();
        try {
            helpingZoneService.updateStatus(id, "Rejected");
            loadData(helpingZoneService.getAllRequests());
            JOptionPane.showMessageDialog(this, "Request rejected.");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
