/*
 * Acadexa – Smart University Management System (ACADEXA)
 * MainDashboard.java - Main application dashboard with sidebar navigation
 * 
 * OOP Concepts:
 * - Polymorphism: Uses Person reference for different user roles
 * - Encapsulation: Private UI components with controlled access
 * - GUI: Java Swing with custom painting and animations
 */

package ui;

import model.*;
import service.*;
import util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class MainDashboard extends JFrame {

    // Person data
    private Person currentPerson;
    private String userRole;

    // Services
    private StudentService studentService;
    private TeacherService teacherService;
    private DepartmentService departmentService;
    private CourseService courseService;
    private BatchService batchService;
    private RoutineService routineService;
    private RoomService roomService;
    private AttendanceService attendanceService;
    private ResultService resultService;
    private NoticeService noticeService;
    private HelpingZoneService helpingZoneService;
    private ReportService reportService;

    // UI Components
    private JPanel sidebarPanel;
    private JPanel contentPanel;
    private CardLayout contentLayout;
    private JLabel[] menuItems;
    private int selectedMenuIndex = 0;

    // Menu items based on role
    private String[] menuLabels;
    private String[] menuIcons;

    // Panel references
    private JPanel[] panelInstances;
    private static final String[] PANEL_NAMES = {
        "Dashboard", "Student Management", "Teacher Management", 
        "Department Management", "Batch Management", "Batch CC Management",
        "Course Management", "Routine Management", "Smart Room Management",
        "Attendance", "Result Management", "Notice Board",
        "Helping Zone", "Reports"
    };

    /**
     * Constructor for MainDashboard.
     * 
     * @param person The authenticated person
     * @param role The user role
     */
    public MainDashboard(Person person, String role) {
        this.currentPerson = person;
        this.userRole = role;

        // Initialize services
        initializeServices();

        // Setup frame
        initializeFrame();
        
        // Build the UI
        buildUI();
        
        // Set visible
        setVisible(true);
    }

    /**
     * Initializes all service classes.
     */
    private void initializeServices() {
        studentService = new StudentService();
        teacherService = new TeacherService();
        departmentService = new DepartmentService();
        courseService = new CourseService();
        batchService = new BatchService();
        routineService = new RoutineService();
        roomService = new RoomService();
        attendanceService = new AttendanceService();
        resultService = new ResultService();
        noticeService = new NoticeService();
        helpingZoneService = new HelpingZoneService();
        reportService = new ReportService();
    }

    /**
     * Sets up the main frame.
     */
    private void initializeFrame() {
        setTitle("ACADEXA - " + userRole + " Portal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1366, 768);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1024, 600));

        // Set application icon or look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Builds the complete dashboard UI.
     */
    private void buildUI() {
        setLayout(new BorderLayout(0, 0));

        // Create sidebar
        sidebarPanel = createSidebar();
        add(sidebarPanel, BorderLayout.WEST);

        // Create content area with CardLayout
        contentLayout = new CardLayout();
        contentPanel = new JPanel(contentLayout);
        contentPanel.setBackground(Theme.BG_LIGHT);
        
        // Add all panel screens
        addContentPanels();
        
        add(contentPanel, BorderLayout.CENTER);

        // Select first menu item
        selectMenu(0);
    }

    /**
     * Creates the animated sidebar with navigation.
     */
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                
                // Dark gradient background
                GradientPaint gp = new GradientPaint(0, 0, Theme.BG_DARKER, 
                    getWidth(), 0, Theme.BG_DARK);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.dispose();
            }
        };
        sidebar.setPreferredSize(new Dimension(Theme.SIDEBAR_WIDTH, 0));
        sidebar.setLayout(new BorderLayout());
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Theme.BORDER_DARK));

        // Header section
        JPanel headerPanel = new JPanel(new GridBagLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(new EmptyBorder(20, 10, 20, 10));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 5, 0);

        // Logo
        JLabel logoLabel = new JLabel("ACADEXA");
        logoLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        logoLabel.setForeground(Theme.PRIMARY_LIGHT);
        headerPanel.add(logoLabel, gbc);

        gbc.gridy = 1;
        JLabel nameLabel = new JLabel(currentPerson.getName());
        nameLabel.setFont(Theme.FONT_SECTION);
        nameLabel.setForeground(Theme.TEXT_WHITE);
        headerPanel.add(nameLabel, gbc);

        gbc.gridy = 2;
        JLabel roleLabel = new JLabel(userRole);
        roleLabel.setFont(Theme.FONT_SMALL);
        roleLabel.setForeground(Theme.TEXT_LIGHT);
        roleLabel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.PRIMARY_COLOR, 1, true),
            BorderFactory.createEmptyBorder(2, 8, 2, 8)
        ));
        headerPanel.add(roleLabel, gbc);

        sidebar.add(headerPanel, BorderLayout.NORTH);

        // Menu items
        setupMenuItems();
        JPanel menuPanel = new JPanel(new GridBagLayout());
        menuPanel.setOpaque(false);
        GridBagConstraints mgbc = new GridBagConstraints();
        mgbc.gridx = 0;
        mgbc.gridy = 0;
        mgbc.fill = GridBagConstraints.HORIZONTAL;
        mgbc.weightx = 1.0;
        mgbc.insets = new Insets(0, 0, 0, 0);

        menuItems = new JLabel[menuLabels.length];
        for (int i = 0; i < menuLabels.length; i++) {
            menuItems[i] = createMenuItem(menuIcons[i], menuLabels[i], i);
            mgbc.gridy = i;
            menuPanel.add(menuItems[i], mgbc);
        }

        // Add spacing at bottom
        mgbc.gridy = menuLabels.length;
        mgbc.weighty = 1.0;
        menuPanel.add(Box.createVerticalGlue(), mgbc);

        JScrollPane menuScroll = new JScrollPane(menuPanel);
        menuScroll.setOpaque(false);
        menuScroll.getViewport().setOpaque(false);
        menuScroll.setBorder(null);
        menuScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);

        sidebar.add(menuScroll, BorderLayout.CENTER);

        // Logout button at bottom
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(new EmptyBorder(10, 10, 15, 10));

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(Theme.FONT_BUTTON);
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setBackground(Theme.DANGER_COLOR);
        logoutBtn.setFocusPainted(false);
        logoutBtn.setBorderPainted(false);
        logoutBtn.setPreferredSize(new Dimension(200, 40));
        logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutBtn.addActionListener(e -> logout());
        logoutBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                logoutBtn.setBackground(Theme.DANGER_COLOR.darker());
            }
            @Override
            public void mouseExited(MouseEvent e) {
                logoutBtn.setBackground(Theme.DANGER_COLOR);
            }
        });

        bottomPanel.add(logoutBtn);
        sidebar.add(bottomPanel, BorderLayout.SOUTH);

        return sidebar;
    }

    /**
     * Sets up menu items based on user role.
     */
    private void setupMenuItems() {
        List<String> labels = new ArrayList<>();
        List<String> icons = new ArrayList<>();

        // Base menu items everyone sees
        labels.add("Dashboard");
        icons.add("\uD83C\uDFE0"); // Home icon

        // Role-specific menus
        if (userRole.equals("Admin")) {
            labels.add("Student Management");
            icons.add("\uD83D\uDC65");
            labels.add("Teacher Management");
            icons.add("\uD83D\uDC68\u200D\uD83C\uDFEB");
            labels.add("Department Management");
            icons.add("\uD83C\uDFE2");
            labels.add("Batch Management");
            icons.add("\uD83D\uDCCA");
            labels.add("Batch CC Management");
            icons.add("\uD83D\uDC69\u200D\uD83C\uDFEB");
            labels.add("Course Management");
            icons.add("\uD83D\uDCD6");
            labels.add("Routine Management");
            icons.add("\uD83D\uDCC5");
            labels.add("Smart Room Management");
            icons.add("\uD83C\uDFE2");
            labels.add("Attendance");
            icons.add("\u2705");
            labels.add("Result Management");
            icons.add("\uD83D\uDCCA");
            labels.add("Notice Board");
            icons.add("\uD83D\uDCE2");
            labels.add("Helping Zone");
            icons.add("\uD83C\uDF81");
            labels.add("Reports");
            icons.add("\uD83D\uDCC4");
        } else if (userRole.equals("Teacher")) {
            labels.add("Attendance");
            icons.add("\u2705");
            labels.add("Result Management");
            icons.add("\uD83D\uDCCA");
            labels.add("Notice Board");
            icons.add("\uD83D\uDCE2");
            labels.add("Helping Zone");
            icons.add("\uD83C\uDF81");
        } else if (userRole.equals("Student")) {
            labels.add("Attendance");
            icons.add("\u2705");
            labels.add("Result Management");
            icons.add("\uD83D\uDCCA");
            labels.add("Notice Board");
            icons.add("\uD83D\uDCE2");
            labels.add("Helping Zone");
            icons.add("\uD83C\uDF81");
        }

        menuLabels = labels.toArray(new String[0]);
        menuIcons = icons.toArray(new String[0]);
    }

    /**
     * Creates a single sidebar menu item with hover animation.
     */
    private JLabel createMenuItem(String icon, String text, final int index) {
        final JLabel item = new JLabel(icon + "  " + text);
        item.setFont(Theme.FONT_MENU);
        item.setForeground(Theme.TEXT_LIGHT);
        item.setOpaque(false);
        item.setBorder(new EmptyBorder(12, 18, 12, 18));
        item.setCursor(new Cursor(Cursor.HAND_CURSOR));

        item.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (selectedMenuIndex != index) {
                    item.setForeground(Color.WHITE);
                    item.setOpaque(true);
                    item.setBackground(new Color(255, 255, 255, 20));
                    item.repaint();
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (selectedMenuIndex != index) {
                    item.setForeground(Theme.TEXT_LIGHT);
                    item.setOpaque(false);
                    item.repaint();
                }
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                selectMenu(index);
            }
        });

        return item;
    }

    /**
     * Selects a menu item and shows the corresponding panel.
     * 
     * @param index The menu index to select
     */
    private void selectMenu(int index) {
        // Update selection state
        int prevIndex = selectedMenuIndex;
        selectedMenuIndex = index;

        // Reset previous item style
        if (prevIndex >= 0 && prevIndex < menuItems.length) {
            menuItems[prevIndex].setForeground(Theme.TEXT_LIGHT);
            menuItems[prevIndex].setOpaque(false);
        }

        // Highlight selected item
        if (index >= 0 && index < menuItems.length) {
            menuItems[index].setForeground(Theme.PRIMARY_LIGHT);
            menuItems[index].setOpaque(true);
            menuItems[index].setBackground(new Color(0, 153, 76, 30));
        }

        // Show corresponding panel
        String panelName = menuLabels[index];
        contentLayout.show(contentPanel, panelName);
    }

    /**
     * Adds all content panels to the CardLayout container.
     */
    private void addContentPanels() {
        // Dashboard panel is always present
        contentPanel.add(createDashboardPanel(), "Dashboard");

        // Add panels based on role
        for (String name : menuLabels) {
            if (name.equals("Dashboard")) continue;

            JPanel panel = createPanelForName(name);
            if (panel != null) {
                contentPanel.add(panel, name);
            }
        }
    }

    /**
     * Creates the appropriate panel based on the name.
     */
    private JPanel createPanelForName(String name) {
        switch (name) {
            case "Student Management":
                return new StudentPanel(studentService, departmentService, batchService);
            case "Teacher Management":
                return new TeacherPanel(teacherService, departmentService);
            case "Department Management":
                return new DepartmentPanel(departmentService, studentService, teacherService, courseService);
            case "Batch Management":
                return new BatchPanel(batchService, departmentService);
            case "Batch CC Management":
                return new BatchCCPanel(batchService, teacherService);
            case "Course Management":
                return new CoursePanel(courseService, departmentService, teacherService);
            case "Routine Management":
                return new RoutinePanel(routineService, courseService, teacherService, roomService, batchService);
            case "Smart Room Management":
                return new RoomPanel(roomService);
            case "Attendance":
                if (userRole.equals("Student")) {
                    return new AttendancePanel(attendanceService, studentService, courseService, 
                                               currentPerson.getId(), userRole);
                }
                return new AttendancePanel(attendanceService, studentService, courseService, 
                                           currentPerson.getId(), userRole);
            case "Result Management":
                if (userRole.equals("Student")) {
                    return new ResultPanel(resultService, studentService, courseService,
                                           currentPerson.getId(), userRole);
                }
                return new ResultPanel(resultService, studentService, courseService,
                                       currentPerson.getId(), userRole);
            case "Notice Board":
                return new NoticePanel(noticeService, currentPerson.getId(), userRole);
            case "Helping Zone":
                return new HelpingZonePanel(helpingZoneService, currentPerson.getId(), userRole);
            case "Reports":
                return new ReportPanel(reportService);
            default:
                return createDashboardPanel();
        }
    }

    /**
     * Creates the main dashboard panel with summary cards.
     */
    private JPanel createDashboardPanel() {
        JPanel dashboard = new JPanel(new BorderLayout());
        dashboard.setBackground(Theme.BG_LIGHT);
        dashboard.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Title
        JLabel titleLabel = new JLabel("Dashboard Overview");
        titleLabel.setFont(Theme.FONT_DASHBOARD_TITLE);
        titleLabel.setForeground(Theme.TEXT_PRIMARY);
        titleLabel.setBorder(new EmptyBorder(0, 0, 15, 0));
        dashboard.add(titleLabel, BorderLayout.NORTH);

        // Stats cards panel
        JPanel cardsPanel = new JPanel(new GridLayout(2, 4, 15, 15));
        cardsPanel.setOpaque(false);

        // Add summary cards based on available data
        addSummaryCard(cardsPanel, "Total Students", 
                       String.valueOf(studentService.getStudentCount()), 
                       "\uD83C\uDF93", new Color(33, 150, 243));
        addSummaryCard(cardsPanel, "Total Teachers", 
                       String.valueOf(teacherService.getTeacherCount()), 
                       "\uD83D\uDC68\u200D\uD83C\uDFEB", new Color(76, 175, 80));
        addSummaryCard(cardsPanel, "Total Departments", 
                       String.valueOf(departmentService.getDepartmentCount()), 
                       "\uD83C\uDFE2", new Color(255, 152, 0));
        addSummaryCard(cardsPanel, "Total Courses", 
                       String.valueOf(courseService.getCourseCount()), 
                       "\uD83D\uDCD6", new Color(156, 39, 176));
        addSummaryCard(cardsPanel, "Total Batches", 
                       String.valueOf(batchService.getBatchCount()), 
                       "\uD83D\uDCCA", new Color(0, 188, 212));
        addSummaryCard(cardsPanel, "Available Rooms", 
                       String.valueOf(roomService.getAvailableRoomCount() + "/" + roomService.getRoomCount()), 
                       "\uD83C\uDFE2", new Color(233, 30, 99));
        addSummaryCard(cardsPanel, "Active Notices", 
                       String.valueOf(noticeService.getNoticeCount()), 
                       "\uD83D\uDCE2", new Color(63, 81, 181));
        addSummaryCard(cardsPanel, "Pending Requests", 
                       String.valueOf(helpingZoneService.getPendingCount()), 
                       "\uD83C\uDF81", new Color(244, 67, 54));

        dashboard.add(cardsPanel, BorderLayout.CENTER);

        // Recent activity panel
        JPanel activityPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        activityPanel.setOpaque(false);
        activityPanel.setBorder(new EmptyBorder(15, 0, 0, 0));

        // Recent notices
        JPanel recentNotices = createInfoPanel("Recent Notices", 
            noticeService.getRecentNotices(3).stream()
                .map(n -> "\u2022 " + n.getTitle())
                .reduce((a, b) -> a + "\n" + b)
                .orElse("No notices available"));
        activityPanel.add(recentNotices);

        // Helping Zone summary
        JPanel helpingSummary = createInfoPanel("Helping Zone Summary",
            "Total: " + helpingZoneService.getTotalRequests() +
            " | Pending: " + helpingZoneService.getPendingCount() +
            " | Resolved: " + helpingZoneService.getResolvedCount());
        activityPanel.add(helpingSummary);

        dashboard.add(activityPanel, BorderLayout.SOUTH);

        return dashboard;
    }

    /**
     * Creates a summary card with icon and count.
     */
    private void addSummaryCard(JPanel parent, String title, String value, 
                                 String icon, Color accentColor) {
        JPanel card = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Shadow
                g2d.setColor(new Color(0, 0, 0, 20));
                g2d.fillRoundRect(3, 3, getWidth() - 6, getHeight() - 6, 15, 15);
                
                // Background
                g2d.setColor(Color.WHITE);
                g2d.fillRoundRect(0, 0, getWidth() - 6, getHeight() - 6, 15, 15);
                
                // Accent left bar
                g2d.setColor(accentColor);
                g2d.fillRoundRect(0, 15, 5, getHeight() - 45, 3, 3);
                
                g2d.dispose();
            }
        };
        card.setPreferredSize(new Dimension(Theme.CARD_WIDTH, Theme.CARD_HEIGHT));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(2, 15, 2, 15);
        gbc.anchor = GridBagConstraints.WEST;

        // Icon
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        card.add(iconLabel, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 15, 0, 15);

        // Value
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(Theme.FONT_CARD_NUMBER);
        valueLabel.setForeground(accentColor);
        card.add(valueLabel, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(2, 15, 10, 15);

        // Title
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(Theme.FONT_CARD_LABEL);
        titleLabel.setForeground(Theme.TEXT_SECONDARY);
        card.add(titleLabel, gbc);

        // Hover effect
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                card.setPreferredSize(new Dimension(Theme.CARD_WIDTH + 5, Theme.CARD_HEIGHT + 5));
                card.revalidate();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                card.setPreferredSize(new Dimension(Theme.CARD_WIDTH, Theme.CARD_HEIGHT));
                card.revalidate();
            }
        });

        parent.add(card);
    }

    /**
     * Creates an information panel for the dashboard.
     */
    private JPanel createInfoPanel(String title, String content) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(12, 15, 12, 15)
        ));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(Theme.FONT_SECTION);
        titleLabel.setForeground(Theme.TEXT_PRIMARY);
        panel.add(titleLabel, BorderLayout.NORTH);

        JTextArea contentArea = new JTextArea(content);
        contentArea.setFont(Theme.FONT_BODY);
        contentArea.setForeground(Theme.TEXT_SECONDARY);
        contentArea.setEditable(false);
        contentArea.setBackground(Color.WHITE);
        contentArea.setBorder(new EmptyBorder(8, 5, 5, 5));
        contentArea.setLineWrap(true);
        contentArea.setWrapStyleWord(true);
        panel.add(contentArea, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Handles logout with confirmation.
     */
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to logout?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            SwingUtilities.invokeLater(() -> new LoginFrame());
        }
    }
}
