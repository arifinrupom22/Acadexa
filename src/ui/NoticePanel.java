/*
 * Acadexa – Smart University Management System (ACADEXA)
 * NoticePanel.java - UI for notice board management
 */

package ui;

import exception.InvalidInputException;
import model.Notice;
import service.NoticeService;
import util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class NoticePanel extends JPanel {

    private NoticeService noticeService;
    private String userId;
    private String userRole;

    private JTable noticeTable;
    private DefaultTableModel tableModel;
    private JTextField idField, titleField;
    private JTextArea descArea;

    public NoticePanel(NoticeService ns, String userId, String role) {
        this.noticeService = ns;
        this.userId = userId;
        this.userRole = role;

        setLayout(new BorderLayout());
        setBackground(Theme.BG_LIGHT);
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Notice Board");
        title.setFont(Theme.FONT_DASHBOARD_TITLE);
        title.setForeground(Theme.TEXT_PRIMARY);
        add(title, BorderLayout.NORTH);

        if (role.equals("Admin")) {
            JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
            split.setResizeWeight(0.35);
            split.setBorder(null);
            split.setLeftComponent(createFormPanel());
            split.setRightComponent(createViewPanel());
            add(split, BorderLayout.CENTER);
        } else {
            add(createViewPanel(), BorderLayout.CENTER);
        }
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

        JLabel ft = new JLabel("Publish Notice");
        ft.setFont(Theme.FONT_SECTION);
        ft.setForeground(Theme.TEXT_GREEN);
        p.add(ft, g); g.gridy++;

        addField(p, g, "Notice ID", idField = new JTextField(12));
        addField(p, g, "Title", titleField = new JTextField(12));

        JLabel descLabel = new JLabel("Description:");
        descLabel.setFont(Theme.FONT_SMALL);
        descLabel.setForeground(Theme.TEXT_SECONDARY);
        p.add(descLabel, g); g.gridy++;

        descArea = new JTextArea(5, 15);
        descArea.setFont(Theme.FONT_BODY);
        descArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR), new EmptyBorder(5, 8, 5, 8)));
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        JScrollPane descScroll = new JScrollPane(descArea);
        p.add(descScroll, g); g.gridy++;

        g.insets = new Insets(10, 0, 3, 0);
        JPanel bp = new JPanel(new GridLayout(2, 3, 5, 5));
        bp.setBackground(Color.WHITE);

        JButton addB = new JButton("Publish"); addB.setBackground(Theme.PRIMARY_COLOR);
        JButton delB = new JButton("Delete"); delB.setBackground(Theme.DANGER_COLOR);
        JButton clrB = new JButton("Clear"); clrB.setBackground(Color.GRAY);

        for (JButton b : new JButton[]{addB, delB, clrB}) {
            b.setFont(Theme.FONT_SMALL);
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setBorderPainted(false);
            b.setPreferredSize(new Dimension(90, 32));
        }

        addB.addActionListener(e -> publishNotice());
        delB.addActionListener(e -> deleteNotice());
        clrB.addActionListener(e -> clearForm());

        bp.add(addB); bp.add(delB); bp.add(clrB);
        p.add(bp, g);

        return p;
    }

    private JPanel createViewPanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(10, 10, 10, 10)));

        // Search
        JPanel searchPanel = new JPanel(new BorderLayout(5, 0));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(new EmptyBorder(0, 0, 8, 0));

        JTextField searchField = new JTextField();
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR), new EmptyBorder(5, 8, 5, 8)));

        JButton searchBtn = new JButton("Search");
        searchBtn.setBackground(Theme.PRIMARY_COLOR);
        searchBtn.setForeground(Color.WHITE);
        searchBtn.setFocusPainted(false);
        searchBtn.setBorderPainted(false);
        searchBtn.addActionListener(e -> {
            String q = searchField.getText().trim();
            if (q.isEmpty()) loadData(noticeService.getAllNotices());
            else loadData(noticeService.searchNotices(q));
        });

        searchPanel.add(searchField, BorderLayout.CENTER);
        searchPanel.add(searchBtn, BorderLayout.EAST);

        p.add(searchPanel, BorderLayout.NORTH);

        // Notice cards / Table
        String[] cols = {"ID", "Title", "Description", "Date", "Published By", "Status"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        noticeTable = new JTable(tableModel);
        noticeTable.setFont(Theme.FONT_SMALL);
        noticeTable.setRowHeight(Theme.TABLE_ROW_HEIGHT);
        noticeTable.setSelectionBackground(Theme.BG_HOVER);
        noticeTable.getTableHeader().setFont(Theme.FONT_SMALL);
        noticeTable.getTableHeader().setBackground(Theme.PRIMARY_COLOR);
        noticeTable.getTableHeader().setForeground(Color.WHITE);

        // Color "NEW" status
        noticeTable.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (column == 5 && value != null && value.toString().equals("NEW")) {
                    setForeground(Theme.PRIMARY_COLOR);
                    setFont(getFont().deriveFont(Font.BOLD));
                }
                return c;
            }
        });

        p.add(new JScrollPane(noticeTable), BorderLayout.CENTER);
        loadData(noticeService.getAllNotices());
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

    private void loadData(List<Notice> notices) {
        tableModel.setRowCount(0);
        for (Notice n : notices) {
            String desc = n.getDescription().length() > 50 ? 
                n.getDescription().substring(0, 50) + "..." : n.getDescription();
            tableModel.addRow(new Object[]{
                n.getNoticeId(), n.getTitle(), desc,
                n.getPublishDate(), n.getPublishedBy(),
                n.isNew() ? "NEW" : ""
            });
        }
    }

    private void publishNotice() {
        try {
            Notice n = new Notice(idField.getText().trim(), titleField.getText().trim(),
                descArea.getText().trim(), LocalDate.now(), userId);
            noticeService.addNotice(n);
            loadData(noticeService.getAllNotices());
            clearForm();
            JOptionPane.showMessageDialog(this, "Notice published!");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteNotice() {
        String id = idField.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a Notice ID to delete.");
            return;
        }
        if (JOptionPane.showConfirmDialog(this, "Delete notice?", "Confirm",
            JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                noticeService.deleteNotice(id);
                loadData(noticeService.getAllNotices());
                clearForm();
                JOptionPane.showMessageDialog(this, "Notice deleted!");
            } catch (InvalidInputException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearForm() {
        idField.setText(""); titleField.setText(""); descArea.setText("");
        loadData(noticeService.getAllNotices());
    }
}
