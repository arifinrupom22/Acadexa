/*
 * Acadexa – Smart University Management System (ACADEXA)
 * ReportPanel.java - UI for viewing and exporting reports
 * OOP Concepts: File Handling (export to text file), Encapsulation
 */

package ui;

import service.ReportService;
import util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ReportPanel extends JPanel {

    private ReportService reportService;
    private JTextArea reportArea;
    private JLabel reportTitle;

    private String[] reportNames = {
        "Student Report", "Teacher Report", "Department Report", "Course Report",
        "Attendance Report", "Result Report", "Room Usage Report", "Routine Report",
        "Helping Zone Report"
    };

    public ReportPanel(ReportService rs) {
        this.reportService = rs;

        setLayout(new BorderLayout());
        setBackground(Theme.BG_LIGHT);
        setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Reports");
        title.setFont(Theme.FONT_DASHBOARD_TITLE);
        title.setForeground(Theme.TEXT_PRIMARY);
        add(title, BorderLayout.NORTH);

        // Report selector
        JPanel selectorPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        selectorPanel.setBackground(Theme.BG_LIGHT);

        selectorPanel.add(new JLabel("Select Report:"));

        JComboBox<String> reportCombo = new JComboBox<>(reportNames);
        reportCombo.setFont(Theme.FONT_BODY);
        reportCombo.setPreferredSize(new Dimension(220, 32));
        reportCombo.addActionListener(e -> generateReport(reportCombo.getSelectedItem().toString()));

        JButton printBtn = new JButton("Print Preview");
        printBtn.setBackground(Theme.PRIMARY_COLOR);
        printBtn.setForeground(Color.WHITE);
        printBtn.setFocusPainted(false);
        printBtn.setBorderPainted(false);
        printBtn.setPreferredSize(new Dimension(120, 32));
        printBtn.addActionListener(e -> printPreview());

        JButton exportBtn = new JButton("Export to Text");
        exportBtn.setBackground(Theme.SUCCESS_COLOR);
        exportBtn.setForeground(Color.WHITE);
        exportBtn.setFocusPainted(false);
        exportBtn.setBorderPainted(false);
        exportBtn.setPreferredSize(new Dimension(140, 32));
        exportBtn.addActionListener(e -> exportReport(reportCombo.getSelectedItem().toString()));

        selectorPanel.add(reportCombo);
        selectorPanel.add(printBtn);
        selectorPanel.add(exportBtn);

        add(selectorPanel, BorderLayout.NORTH);

        // Report display area
        JPanel displayPanel = new JPanel(new BorderLayout());
        displayPanel.setBackground(Color.WHITE);
        displayPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(10, 10, 10, 10)));

        reportTitle = new JLabel("Select a report from the dropdown");
        reportTitle.setFont(Theme.FONT_HEADING);
        reportTitle.setForeground(Theme.TEXT_GREEN);
        reportTitle.setBorder(new EmptyBorder(0, 0, 10, 0));
        displayPanel.add(reportTitle, BorderLayout.NORTH);

        reportArea = new JTextArea();
        reportArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        reportArea.setEditable(false);
        reportArea.setBackground(new Color(250, 250, 250));
        reportArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR),
            new EmptyBorder(10, 10, 10, 10)));

        JScrollPane scrollPane = new JScrollPane(reportArea);
        displayPanel.add(scrollPane, BorderLayout.CENTER);

        add(displayPanel, BorderLayout.CENTER);

        // Generate first report by default
        reportCombo.setSelectedIndex(0);
    }

    /**
     * Generates the selected report content.
     * 
     * @param reportName The name of the report to generate
     */
    private void generateReport(String reportName) {
        reportTitle.setText(reportName);
        switch (reportName) {
            case "Student Report":
                reportArea.setText(reportService.generateStudentReport());
                break;
            case "Teacher Report":
                reportArea.setText(reportService.generateTeacherReport());
                break;
            case "Department Report":
                reportArea.setText(reportService.generateDepartmentReport());
                break;
            case "Course Report":
                reportArea.setText(reportService.generateCourseReport());
                break;
            case "Attendance Report":
                reportArea.setText(reportService.generateAttendanceReport());
                break;
            case "Result Report":
                reportArea.setText(reportService.generateResultReport());
                break;
            case "Room Usage Report":
                reportArea.setText(reportService.generateRoomUsageReport());
                break;
            case "Routine Report":
                reportArea.setText(reportService.generateRoutineReport());
                break;
            case "Helping Zone Report":
                reportArea.setText(reportService.generateHelpingZoneReport());
                break;
            default:
                reportArea.setText("Report not available.");
        }
        reportArea.setCaretPosition(0);
    }

    /**
     * Exports the current report to a text file.
     */
    private void exportReport(String reportName) {
        String content = reportArea.getText();
        if (content.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Generate a report first.");
            return;
        }
        reportService.exportToTextFile(reportName.replace(" ", "_"), content);
        JOptionPane.showMessageDialog(this, 
            "Report exported to data/ folder as " + reportName.replace(" ", "_") + "_Report.txt",
            "Export Successful", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Shows a print preview style dialog.
     */
    private void printPreview() {
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), "Print Preview", Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setSize(700, 700);
        dialog.setLocationRelativeTo(this);

        JTextArea preview = new JTextArea(reportArea.getText());
        preview.setFont(new Font("Consolas", Font.PLAIN, 12));
        preview.setEditable(false);
        preview.setBorder(new EmptyBorder(20, 20, 20, 20));

        JButton closeBtn = new JButton("Close");
        closeBtn.setBackground(Theme.PRIMARY_COLOR);
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFocusPainted(false);
        closeBtn.setBorderPainted(false);
        closeBtn.addActionListener(e -> dialog.dispose());

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(closeBtn);

        dialog.setLayout(new BorderLayout());
        dialog.add(new JScrollPane(preview), BorderLayout.CENTER);
        dialog.add(btnPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }
}
