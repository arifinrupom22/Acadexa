/*
 * Acadexa – Smart University Management System (ACADEXA)
 * LoginFrame.java - University website-style landing page with portal access
 * 
 * The application now opens as a premium Acadexa university website.
 * Student/Teacher/Admin portals are accessed through the animated
 * "PORTAL" dropdown in the navigation bar - not large cards on the home page.
 *
 * OOP Concepts:
 * - Exception Handling: try-catch with custom InvalidLoginException
 * - Polymorphism: Person reference holds different role objects
 * - Encapsulation: Private components with controlled access
 * - GUI: Java Swing with custom painting and javax.swing.Timer animations
 */

package ui;

import exception.InvalidLoginException;
import model.DepartmentDetail;
import model.Person;
import model.TeacherProfile;
import service.AuthenticationService;
import util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import javax.imageio.ImageIO;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.*;

public class LoginFrame extends JFrame {

    // ============ Services ============
    private AuthenticationService authService;

    // ============ Layout containers ============
    private CardLayout rootLayout;
    private JPanel rootPanel;
    private JPanel landingPanel;      // The university website
    private JPanel loginPanel;        // Role-fixed login page

    // ============ Public sub-page navigation ============
    private final Map<String, JComponent> sectionRefs = new LinkedHashMap<>();
    private final Map<String, JScrollPane> deptPages = new HashMap<>();
    private final Map<String, JScrollPane> profilePages = new HashMap<>();
    private javax.swing.Timer navHideTimer;
    private JPopupMenu lastNavMenu;

    // ============ Landing page components ============
    private JLabel clockLabel;
    private JLabel heroTitle, heroKicker, heroDesc;
    private JPanel heroPanel;
    private javax.swing.Timer heroTimer;
    private javax.swing.Timer clockTimer;
    private int heroIndex = 0;
    private JButton[] heroDots;
    private Image[] heroPhotos;      // Optional photos loaded from the photos/ folder
    private float heroZoom = 1.0f;   // Slow Ken Burns zoom factor for hero photos
    private boolean zoomIn = true;   // Direction of the zoom oscillation
    private javax.swing.Timer zoomTimer;
    private JPopupMenu portalMenu;
    private JButton portalTrigger;

    // ============ Login components ============
    private JTextField userIdField;
    private JPasswordField passwordField;
    private JLabel loginTitle, loginSideTitle, loginMsg, loginHint;
    private JPanel loginSidePoints;
    private String selectedRole = "";
    private Person authenticatedPerson = null;

    // Hero slide content
    private final String[][] heroSlides = {
        {"ACADEXA", "Empowering Education, Innovation and Excellence",
         "An integrated digital platform connecting students, teachers, departments, and campus administration."},
        {"ENGINEERING THE FUTURE", "Building Future Leaders Through Engineering and Technology",
         "Hands-on laboratories, industry collaboration, and research-driven learning across five departments."},
        {"SMART CAMPUS", "Smart Learning, Connected Campus",
         "One platform for attendance, results, routines, notices, and student support - campus life, simplified."},
        {"RESEARCH & INNOVATION", "Innovation, Research and Sustainable Development",
         "Advancing textile and engineering research with modern laboratories and industry partnerships."}
    };

    private final Color[] heroColors = {
        new Color(0x1a5c3a), new Color(0x123c6e),
        new Color(0x0e5f52), new Color(0x4a3a6e)
    };

    // Portal metadata
    private final String[][] portalMeta = {
        {"Student", "\uD83C\uDF93", "Access courses, routine, attendance, results, notices, and Helping Zone.",
         "View profile, courses & class routine", "Check attendance & semester results", "Read notices & batch information", "Submit questions to the Helping Zone"},
        {"Teacher", "\uD83D\uDC68\u200D\uD83C\uDFEB", "Manage courses, attendance, marks, routine, and student support.",
         "Take & update attendance", "Upload student marks", "View class routine & room availability", "Reply to student Helping Zone requests"},
        {"Admin", "\uD83D\uDC64", "Manage academic information, users, courses, rooms, routines, notices, and reports.",
         "Manage students, teachers & departments", "Create routines & publish notices", "Assign Batch CC-1 and CC-2", "View reports & manage Helping Zone"}
    };

    /**
     * Constructor - opens the university landing page.
     */
    public LoginFrame() {
        authService = new AuthenticationService();
        initializeFrame();
        buildRoot();
        startClock();
        startHeroTimer();
        setVisible(true);
    }

    // ================= FRAME SETUP =================

    private void initializeFrame() {
        setTitle("Acadexa - Acadexa");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 800);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1100, 700));

        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        rootLayout = new CardLayout();
        rootPanel = new JPanel(rootLayout);
        rootPanel.setBackground(Color.WHITE);
        setContentPane(rootPanel);
    }

    private void buildRoot() {
        landingPanel = buildLandingPage();
        loginPanel = buildLoginPage();
        rootPanel.add(landingPanel, "landing");
        rootPanel.add(loginPanel, "login");
        rootLayout.show(rootPanel, "landing");
    }

    // ================= LANDING PAGE =================

    private JPanel buildLandingPage() {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(Color.WHITE);

        // Main scrollable content
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(Color.WHITE);

        content.add(buildTopBar());
        content.add(buildMasthead());
        content.add(buildNavBar());
        content.add(buildHero());

        // Register every section so navigation can scroll to it smoothly
        JComponent quick = buildQuickAccess();
        sectionRefs.put("QUICK_ACCESS", quick);
        content.add(quick);

        JComponent notices = buildNoticesSection();
        sectionRefs.put("NOTICES", notices);
        content.add(notices);

        JComponent news = buildNewsEventsSection();
        sectionRefs.put("NEWS", news);
        content.add(news);

        JComponent about = buildAboutSection();
        sectionRefs.put("ABOUT", about);
        content.add(about);

        JComponent depts = buildDepartmentsSection();
        sectionRefs.put("DEPARTMENTS", depts);
        content.add(depts);

        JComponent stats = buildStatsBand();
        sectionRefs.put("STATS", stats);
        content.add(stats);

        JComponent director = buildDirectorSection();
        sectionRefs.put("DIRECTOR", director);
        content.add(director);

        JComponent events = buildUpcomingEventsSection();
        sectionRefs.put("EVENTS", events);
        content.add(events);

        JComponent gallery = buildGallerySection();
        sectionRefs.put("GALLERY", gallery);
        content.add(gallery);

        JComponent services = buildServicesSection();
        sectionRefs.put("SERVICES", services);
        content.add(services);

        JComponent footer = buildFooter();
        sectionRefs.put("CONTACT", footer);
        content.add(footer);

        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getVerticalScrollBar().setPreferredSize(new Dimension(10, 0));

        page.add(scroll, BorderLayout.CENTER);
        return page;
    }

    // ---------- Top Information Bar ----------

    private JPanel buildTopBar() {
        JPanel bar = new JPanel(new BorderLayout(16, 0));
        bar.setBackground(Theme.PRIMARY_DARK);
        bar.setBorder(new EmptyBorder(6, 24, 6, 24));

        JLabel left = new JLabel("🎓 Acadexa   "
                + "“Excellence in Textile and Engineering Education”");
        left.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        left.setForeground(new Color(0xE3C87D));
        bar.add(left, BorderLayout.WEST);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 14, 0));
        right.setOpaque(false);
        addTopText(right, "✉️ info@acadexa.edu");
        addTopText(right, "📞 +880-2-7710970");
        addTopText(right, "📍 Acadexa Avenue, University Town");
        addTopText(right, "🔍");

        clockLabel = new JLabel();
        clockLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        clockLabel.setForeground(new Color(0xE3C87D));
        right.add(clockLabel);

        bar.add(right, BorderLayout.EAST);
        return bar;
    }

    private void addTopText(JPanel panel, String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        l.setForeground(new Color(0xD7E7DC));
        panel.add(l);
    }

    // ---------- Main University Header ----------

    private JPanel buildMasthead() {
        JPanel head = new JPanel(new BorderLayout(18, 0));
        head.setBackground(Color.WHITE);
        head.setBorder(new EmptyBorder(14, 24, 14, 24));

        // Logo + name
        JPanel brand = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 0));
        brand.setOpaque(false);

        JLabel logo = new JLabel("Acadexa");
        logo.setOpaque(true);
        logo.setBackground(Theme.PRIMARY_COLOR);
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        logo.setHorizontalAlignment(SwingConstants.CENTER);
        logo.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        brand.add(logo);

        JPanel nameBox = new JPanel();
        nameBox.setLayout(new BoxLayout(nameBox, BoxLayout.Y_AXIS));
        nameBox.setOpaque(false);

        JLabel name = new JLabel("NATIONAL INSTITUTE OF TEXTILE ENGINEERING AND RESEARCH");
        name.setFont(new Font("Segoe UI", Font.BOLD, 17));
        name.setForeground(Theme.PRIMARY_DARK);

        JLabel sub = new JLabel("S M A R T   C A M P U S   M A N A G E M E N T   S Y S T E M");
        sub.setFont(new Font("Segoe UI", Font.BOLD, 11));
        sub.setForeground(Theme.TEXT_SECONDARY);
        sub.setBorder(new EmptyBorder(3, 0, 0, 0));

        nameBox.add(name);
        nameBox.add(sub);
        brand.add(nameBox);

        head.add(brand, BorderLayout.WEST);

        // Right actions
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        actions.add(roundIconButton("🔍"));
        actions.add(roundIconButton("🔔"));

        JButton quickBtn = new JButton("Quick Access");
        quickBtn.setFont(Theme.FONT_BUTTON);
        quickBtn.setBackground(Theme.PRIMARY_COLOR);
        quickBtn.setForeground(Color.WHITE);
        quickBtn.setFocusPainted(false);
        quickBtn.setBorderPainted(false);
        quickBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        quickBtn.addActionListener(e -> scrollLandingTo("QUICK_ACCESS"));
        actions.add(quickBtn);

        head.add(actions, BorderLayout.EAST);
        return head;
    }

    private JButton roundIconButton(String icon) {
        JButton b = new JButton(icon);
        b.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 15));
        b.setBackground(Color.WHITE);
        b.setBorder(BorderFactory.createLineBorder(Theme.BORDER_COLOR));
        b.setFocusPainted(false);
        b.setPreferredSize(new Dimension(40, 40));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                b.setBackground(Theme.PRIMARY_COLOR); b.setForeground(Color.WHITE);
            }
            @Override public void mouseExited(MouseEvent e) {
                b.setBackground(Color.WHITE); b.setForeground(Color.BLACK);
            }
        });
        return b;
    }

    // ---------- Navigation Bar with PORTAL dropdown ----------

    private JPanel buildNavBar() {
        JPanel nav = new JPanel(new BorderLayout());
        nav.setBackground(Theme.PRIMARY_COLOR);
        nav.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, Theme.PRIMARY_DARK));

        // Left menu links
        JPanel links = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        links.setOpaque(false);
        String[] items = {"Home", "About Acadexa", "Academics", "Departments", "Admissions",
                          "Research", "Notices", "News & Events", "Campus Life", "Student Services", "Contact"};
        for (String it : items) {
            JButton link = navLink(it);
            wireNavLink(link, it);
            links.add(link);
        }
        nav.add(links, BorderLayout.CENTER);

        // PORTAL trigger on the right
        portalTrigger = new JButton("PORTAL  ▼");
        portalTrigger.setFont(new Font("Segoe UI", Font.BOLD, 13));
        portalTrigger.setForeground(Theme.PRIMARY_DARK);
        portalTrigger.setBackground(Theme.SECONDARY_COLOR);
        portalTrigger.setFocusPainted(false);
        portalTrigger.setBorderPainted(false);
        portalTrigger.setCursor(new Cursor(Cursor.HAND_CURSOR));
        portalTrigger.addActionListener(e -> showPortalMenu());

        JPanel portalWrap = new JPanel(new BorderLayout());
        portalWrap.setOpaque(false);
        portalWrap.add(portalTrigger, BorderLayout.CENTER);
        nav.add(portalWrap, BorderLayout.EAST);

        buildPortalMenu();
        return nav;
    }

    private JButton navLink(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        b.setForeground(new Color(0xE2F0E6));
        b.setBackground(Theme.PRIMARY_COLOR);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setContentAreaFilled(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setBorder(new EmptyBorder(13, 15, 13, 15));
        b.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                b.setForeground(Color.WHITE);
                b.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 2, 0, Theme.SECONDARY_COLOR),
                    new EmptyBorder(13, 15, 11, 15)));
            }
            @Override public void mouseExited(MouseEvent e) {
                b.setForeground(new Color(0xE2F0E6));
                b.setBorder(new EmptyBorder(13, 15, 13, 15));
            }
        });
        return b;
    }

    /**
     * Wires a navigation link to a page/section action.
     * "About Acadexa" and "Departments" also open animated hover dropdowns.
     */
    private void wireNavLink(JButton link, String item) {
        switch (item) {
            case "Home":
                link.addActionListener(e -> scrollLandingTo("HOME"));
                break;
            case "About Acadexa":
                link.addActionListener(e -> {
                    if (lastNavMenu != null) lastNavMenu.setVisible(false);
                    scrollLandingTo("ABOUT");
                });
                attachHoverDropdown(link, buildAboutMenu());
                break;
            case "Academics":
                link.addActionListener(e -> scrollLandingTo("DEPARTMENTS"));
                break;
            case "Departments":
                link.addActionListener(e -> {
                    if (lastNavMenu != null) lastNavMenu.setVisible(false);
                    scrollLandingTo("DEPARTMENTS");
                });
                attachHoverDropdown(link, buildDepartmentsMenu());
                break;
            case "Admissions":
                link.addActionListener(e -> scrollLandingTo("SERVICES"));
                break;
            case "Research":
                link.addActionListener(e -> scrollLandingTo("STATS"));
                break;
            case "Notices":
                link.addActionListener(e -> scrollLandingTo("NOTICES"));
                break;
            case "News & Events":
                link.addActionListener(e -> scrollLandingTo("NEWS"));
                break;
            case "Campus Life":
                link.addActionListener(e -> scrollLandingTo("GALLERY"));
                break;
            case "Student Services":
                link.addActionListener(e -> scrollLandingTo("SERVICES"));
                break;
            case "Contact":
                link.addActionListener(e -> scrollLandingTo("CONTACT"));
                break;
            default:
                break;
        }
    }

    /**
     * Builds the "About Acadexa" hover dropdown menu.
     */
    private JPopupMenu buildAboutMenu() {
        JPopupMenu menu = new JPopupMenu();
        menu.setBorder(BorderFactory.createLineBorder(Theme.BORDER_COLOR));
        menu.setBackground(Color.WHITE);
        menu.add(dropdownOption("🏛️", "About Acadexa", "Institute overview, mission & vision", () -> scrollLandingTo("ABOUT")));
        menu.add(dropdownOption("🎯", "Mission & Vision", "Our mission, vision and core values", () -> scrollLandingTo("ABOUT")));
        menu.add(dropdownOption("👤", "Message from the Director", "Leadership message from the Director, Acadexa", () -> scrollLandingTo("DIRECTOR")));
        menu.add(dropdownOption("🏞️", "Campus Life", "Campus gallery and student activities", () -> scrollLandingTo("GALLERY")));
        menu.add(dropdownOption("📞", "Contact Us", "Campus address and contact details", () -> scrollLandingTo("CONTACT")));
        return menu;
    }

    /**
     * Builds the "Departments" hover dropdown with the five departments.
     */
    private JPopupMenu buildDepartmentsMenu() {
        JPopupMenu menu = new JPopupMenu();
        menu.setBorder(BorderFactory.createLineBorder(Theme.BORDER_COLOR));
        menu.setBackground(Color.WHITE);
        Map<String, String> icons = new HashMap<>();
        icons.put("CSE", "💻");
        icons.put("EEE", "⚡");
        icons.put("TEX", "🧵");
        icons.put("FDAE", "👗");
        icons.put("IPE", "🏭");
        for (DepartmentDetail d : WebsiteContent.allDepartments()) {
            String icon = icons.getOrDefault(d.getKey(), "🎓");
            menu.add(dropdownOption(icon, d.getName(), "Department of " + d.getShortName(),
                    () -> openDepartmentPage(d.getKey())));
        }
        return menu;
    }

    /**
     * A single dropdown menu option with icon, title and description.
     */
    private JPanel dropdownOption(String icon, String title, String desc, Runnable action) {
        JPanel opt = new JPanel(new BorderLayout(12, 0));
        opt.setBackground(Color.WHITE);
        opt.setBorder(new EmptyBorder(10, 14, 10, 14));
        opt.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel ic = new JLabel(icon);
        ic.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
        ic.setHorizontalAlignment(SwingConstants.CENTER);
        ic.setPreferredSize(new Dimension(40, 40));

        JPanel txt = new JPanel();
        txt.setLayout(new BoxLayout(txt, BoxLayout.Y_AXIS));
        txt.setOpaque(false);
        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.BOLD, 13));
        t.setForeground(Theme.PRIMARY_DARK);
        JLabel d = new JLabel("<html><body style='width:230px'>" + desc + "</body></html>");
        d.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        d.setForeground(Theme.TEXT_SECONDARY);
        txt.add(t);
        txt.add(d);

        opt.add(ic, BorderLayout.WEST);
        opt.add(txt, BorderLayout.CENTER);

        opt.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { opt.setBackground(Theme.BG_HOVER); }
            @Override public void mouseExited(MouseEvent e) { opt.setBackground(Color.WHITE); }
            @Override public void mouseClicked(MouseEvent e) {
                JPopupMenu menu = (JPopupMenu) SwingUtilities.getAncestorOfClass(JPopupMenu.class, opt);
                if (menu != null) menu.setVisible(false);
                action.run();
            }
        });
        return opt;
    }

    /**
     * Shows a dropdown when the mouse hovers over the trigger button.
     */
    private void attachHoverDropdown(JButton trigger, JPopupMenu menu) {
        MouseAdapter hover = new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                if (navHideTimer != null) navHideTimer.stop();
                // Close the PORTAL dropdown too, so only one menu is ever open
                if (portalMenu != null && portalMenu.isShowing()) {
                    portalMenu.setVisible(false);
                }
                // Avoid two dropdowns overlapping: close any other open one
                if (lastNavMenu != null && lastNavMenu != menu) {
                    lastNavMenu.setVisible(false);
                }
                lastNavMenu = menu;
                menu.show(trigger, 0, trigger.getHeight());
            }
            @Override public void mouseExited(MouseEvent e) {
                scheduleNavHide(menu);
            }
        };
        trigger.addMouseListener(hover);
        menu.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                if (navHideTimer != null) navHideTimer.stop();
            }
            @Override public void mouseExited(MouseEvent e) {
                scheduleNavHide(menu);
            }
        });
    }

    /**
     * Hides the dropdown shortly after the mouse leaves it.
     */
    private void scheduleNavHide(JPopupMenu menu) {
        if (navHideTimer != null) navHideTimer.stop();
        navHideTimer = new javax.swing.Timer(250, e -> {
            if (menu.isShowing()) menu.setVisible(false);
        });
        navHideTimer.setRepeats(false);
        navHideTimer.start();
    }

    /**
     * Builds the animated PORTAL dropdown menu with the three role options.
     */
    private void buildPortalMenu() {
        portalMenu = new JPopupMenu();
        portalMenu.setBorder(BorderFactory.createLineBorder(Theme.BORDER_COLOR));
        portalMenu.setBackground(Color.WHITE);

        JPanel head = new JPanel(new BorderLayout());
        head.setBackground(Theme.PRIMARY_COLOR);
        head.setBorder(new EmptyBorder(10, 14, 10, 14));
        JLabel h = new JLabel("🔐 ACADEXA PORTALS - SELECT YOUR ACCESS");
        h.setFont(new Font("Segoe UI", Font.BOLD, 12));
        h.setForeground(Color.WHITE);
        head.add(h, BorderLayout.CENTER);
        portalMenu.add(head);

        for (String[] meta : portalMeta) {
            portalMenu.add(portalOption(meta[0], meta[1], meta[2]));
        }
    }

    private JPanel portalOption(String role, String icon, String desc) {
        JPanel opt = new JPanel(new BorderLayout(12, 0));
        opt.setBackground(Color.WHITE);
        opt.setBorder(new EmptyBorder(12, 14, 12, 14));
        opt.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel ic = new JLabel(icon);
        ic.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        ic.setHorizontalAlignment(SwingConstants.CENTER);
        ic.setPreferredSize(new Dimension(46, 46));

        JPanel txt = new JPanel();
        txt.setLayout(new BoxLayout(txt, BoxLayout.Y_AXIS));
        txt.setOpaque(false);
        JLabel t = new JLabel(role + " Portal");
        t.setFont(new Font("Segoe UI", Font.BOLD, 14));
        t.setForeground(Theme.PRIMARY_DARK);
        JLabel d = new JLabel("<html><body style='width:230px'>" + desc + "</body></html>");
        d.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        d.setForeground(Theme.TEXT_SECONDARY);
        txt.add(t);
        txt.add(d);

        opt.add(ic, BorderLayout.WEST);
        opt.add(txt, BorderLayout.CENTER);

        opt.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                opt.setBackground(Theme.BG_HOVER);
            }
            @Override public void mouseExited(MouseEvent e) {
                opt.setBackground(Color.WHITE);
            }
            @Override public void mouseClicked(MouseEvent e) {
                portalMenu.setVisible(false);
                openRoleLogin(role);
            }
        });
        return opt;
    }

    private void showPortalMenu() {
        portalMenu.show(portalTrigger, 0, portalTrigger.getHeight());
    }

    // ---------- Hero Banner ----------

    private JPanel buildHero() {
        heroPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = getWidth(), h = getHeight();

                // If a real photo exists for this slide, draw it (cover-fit + slow zoom).
                // Otherwise fall back to the painted campus scene below.
                Image photo = (heroPhotos != null && heroIndex >= 0 && heroIndex < heroPhotos.length)
                        ? heroPhotos[heroIndex] : null;
                boolean hasPhoto = photo != null && photo.getWidth(null) > 0;

                if (hasPhoto) {
                    // Cover-fit the photo and apply the slow Ken Burns zoom
                    int iw = photo.getWidth(null), ih = photo.getHeight(null);
                    if (iw > 0 && ih > 0) {
                        double scale = Math.max((double) w / iw, (double) h / ih) * heroZoom;
                        int dw = (int) (iw * scale), dh = (int) (ih * scale);
                        g2d.drawImage(photo, (w - dw) / 2, (h - dh) / 2, dw, dh, null);
                    }
                } else {
                    // Slide background (animated gradient representing the campus scene)
                    Color c1 = heroColors[heroIndex];
                    Color c2 = c1.darker();
                    GradientPaint gp = new GradientPaint(0, 0, c1, w, h, c2);
                    g2d.setPaint(gp);
                    g2d.fillRect(0, 0, w, h);

                    // Decorative sun
                    g2d.setColor(new Color(0xE3C87D));
                    g2d.fillOval(w - 180, 40, 90, 90);

                    // Campus building silhouettes (original illustration)
                    g2d.setColor(new Color(0, 0, 0, 55));
                    // Buildings row
                    g2d.setColor(new Color(10, 74, 42, 180));
                    g2d.fillRect(60, h - 260, 200, 260);
                    g2d.fillRect(340, h - 320, 280, 320);
                    g2d.fillRect(720, h - 280, 220, 280);
                    g2d.fillRect(1020, h - 240, 180, 240);
                    // Windows
                    g2d.setColor(new Color(227, 200, 125, 160));
                    g2d.fillRect(90, h - 240, 18, 18);
                    g2d.fillRect(130, h - 240, 18, 18);
                    g2d.fillRect(90, h - 205, 18, 18);
                    g2d.fillRect(380, h - 300, 18, 18);
                    g2d.fillRect(430, h - 300, 18, 18);
                    g2d.fillRect(480, h - 300, 18, 18);
                    g2d.fillRect(750, h - 260, 18, 18);
                    g2d.fillRect(800, h - 260, 18, 18);
                    // Trees
                    g2d.setColor(new Color(26, 122, 72, 220));
                    g2d.fillRect(40, h - 130, 12, 40);
                    g2d.fillOval(18, h - 160, 56, 56);
                    g2d.fillRect(280, h - 110, 10, 30);
                    g2d.fillOval(262, h - 135, 46, 46);
                } // end painted-scene fallback

                // Dark overlay for readability
                g2d.setColor(new Color(0, 33, 17, 200));
                g2d.fillRect(0, 0, (int)(w * 0.62), h);
                g2d.setColor(new Color(0, 33, 17, 120));
                g2d.fillRect((int)(w * 0.62), 0, w - (int)(w * 0.62), h);

                g2d.dispose();
            }
        };
        heroPanel.setPreferredSize(new Dimension(0, 520));
        heroPanel.setLayout(new BorderLayout());
        heroPanel.setBorder(new EmptyBorder(70, 60, 70, 60));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        heroKicker = new JLabel("ACADEXA");
        heroKicker.setFont(new Font("Segoe UI", Font.BOLD, 12));
        heroKicker.setForeground(Theme.PRIMARY_DARK);
        heroKicker.setOpaque(true);
        heroKicker.setBackground(Theme.SECONDARY_COLOR);
        heroKicker.setBorder(new EmptyBorder(5, 14, 5, 14));

        heroTitle = new JLabel(" ");
        heroTitle.setFont(new Font("Segoe UI", Font.BOLD, 38));
        heroTitle.setForeground(Color.WHITE);
        heroTitle.setBorder(new EmptyBorder(18, 0, 12, 0));

        heroDesc = new JLabel(" ");
        heroDesc.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        heroDesc.setForeground(new Color(0xD5E6DA));
        heroDesc.setBorder(new EmptyBorder(0, 0, 20, 0));

        JPanel ctas = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        ctas.setOpaque(false);
        JButton explore = new JButton("Explore Acadexa");
        explore.setFont(Theme.FONT_BUTTON);
        explore.setBackground(Theme.SECONDARY_COLOR);
        explore.setForeground(Theme.PRIMARY_DARK);
        explore.setFocusPainted(false);
        explore.setBorderPainted(false);
        explore.setPreferredSize(new Dimension(170, 42));
        explore.setCursor(new Cursor(Cursor.HAND_CURSOR));
        explore.addActionListener(e -> scrollLandingTo("ABOUT"));

        JButton access = new JButton("Access Portal");
        access.setFont(Theme.FONT_BUTTON);
        access.setBackground(new Color(0, 0, 0, 0));
        access.setForeground(Color.WHITE);
        access.setFocusPainted(false);
        access.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        access.setPreferredSize(new Dimension(170, 42));
        access.setCursor(new Cursor(Cursor.HAND_CURSOR));
        access.addActionListener(e -> showPortalMenu());

        ctas.add(explore);
        ctas.add(access);
        textPanel.add(heroKicker);
        textPanel.add(heroTitle);
        textPanel.add(heroDesc);
        textPanel.add(ctas);
        heroPanel.add(textPanel, BorderLayout.WEST);

        // Slide controls
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        controls.setOpaque(false);
        controls.setBorder(new EmptyBorder(0, 0, 14, 0));

        JButton prev = arrowButton("❮");
        prev.addActionListener(e -> { heroIndex = (heroIndex - 1 + heroSlides.length) % heroSlides.length; renderHeroSlide(); restartHero(); });
        JButton next = arrowButton("❯");
        next.addActionListener(e -> { heroIndex = (heroIndex + 1) % heroSlides.length; renderHeroSlide(); restartHero(); });

        controls.add(prev);
        heroDots = new JButton[heroSlides.length];
        for (int i = 0; i < heroSlides.length; i++) {
            final int idx = i;
            heroDots[i] = new JButton();
            heroDots[i].setPreferredSize(new Dimension(12, 12));
            heroDots[i].setBorderPainted(false);
            heroDots[i].setFocusPainted(false);
            heroDots[i].setCursor(new Cursor(Cursor.HAND_CURSOR));
            heroDots[i].addActionListener(e -> { heroIndex = idx; renderHeroSlide(); restartHero(); });
            controls.add(heroDots[i]);
        }
        controls.add(next);

        heroPanel.add(controls, BorderLayout.SOUTH);
        loadHeroPhotos();
        startHeroZoom();
        renderHeroSlide();
        return heroPanel;
    }

    /**
     * Loads the four optional hero photos from the photos/ folder.
     * Missing photos are handled gracefully - the painted scene is used instead.
     */
    private void loadHeroPhotos() {
        heroPhotos = new Image[heroSlides.length];
        for (int i = 0; i < heroSlides.length; i++) {
            // ImageIO.read loads synchronously, so photos appear from the first frame.
            // Missing or corrupted files throw IOException and keep the painted scene.
            try {
                File f = new File("photos/hero-" + (i + 1) + ".jpg");
                if (f.exists()) {
                    heroPhotos[i] = ImageIO.read(f);
                }
            } catch (Exception e) {
                heroPhotos[i] = null; // photo unavailable - keep painted scene
            }
        }
    }

    /**
     * Runs a slow, smooth Ken Burns zoom on the hero photos using a Swing Timer.
     * The zoom oscillates between 1.0 and 1.12 instead of jumping back.
     */
    private void startHeroZoom() {
        zoomTimer = new javax.swing.Timer(60, e -> {
            heroZoom += zoomIn ? 0.0012f : -0.0012f;
            if (heroZoom >= 1.12f) {
                zoomIn = false;
            }
            if (heroZoom <= 1.0f) {
                zoomIn = true;
            }
            if (heroPhotos != null && heroPanel != null
                    && heroPhotos[heroIndex] != null) {
                heroPanel.repaint();
            }
        });
        zoomTimer.start();
    }

    private JButton arrowButton(String icon) {
        JButton b = new JButton(icon);
        b.setFont(new Font("Segoe UI", Font.BOLD, 17));
        b.setForeground(Color.WHITE);
        b.setBackground(new Color(255, 255, 255, 40));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setPreferredSize(new Dimension(44, 44));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void renderHeroSlide() {
        String[] slide = heroSlides[heroIndex];
        heroKicker.setText(slide[0]);
        heroTitle.setText("<html><div style='width:640px'>" + slide[1] + "</div></html>");
        heroDesc.setText("<html><div style='width:580px'>" + slide[2] + "</div></html>");
        for (int i = 0; i < heroDots.length; i++) {
            heroDots[i].setBackground(i == heroIndex ? Theme.SECONDARY_COLOR : new Color(255, 255, 255, 90));
        }
        heroPanel.repaint();
    }

    private void startHeroTimer() {
        heroTimer = new javax.swing.Timer(6000, e -> {
            heroIndex = (heroIndex + 1) % heroSlides.length;
            renderHeroSlide();
        });
        heroTimer.start();
    }

    private void restartHero() {
        if (heroTimer != null) {
            heroTimer.restart();
        }
    }

    private void startClock() {
        clockTimer = new javax.swing.Timer(1000, e -> {
            if (clockLabel != null) {
                clockLabel.setText(new SimpleDateFormat("EEE d MMM yyyy · HH:mm:ss").format(new Date()));
            }
        });
        clockTimer.start();
    }

    // ---------- Section helpers ----------

    private JPanel sectionHeader(String eyebrow, String title) {
        JPanel head = new JPanel();
        head.setLayout(new BoxLayout(head, BoxLayout.Y_AXIS));
        head.setOpaque(false);
        head.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel e = new JLabel(eyebrow.toUpperCase());
        e.setFont(new Font("Segoe UI", Font.BOLD, 11));
        e.setForeground(Theme.PRIMARY_LIGHT);
        e.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.BOLD, 28));
        t.setForeground(Theme.PRIMARY_DARK);
        t.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel rule = new JLabel();
        rule.setOpaque(true);
        rule.setBackground(Theme.SECONDARY_COLOR);
        rule.setPreferredSize(new Dimension(62, 3));
        rule.setMaximumSize(new Dimension(62, 3));
        rule.setAlignmentX(Component.CENTER_ALIGNMENT);

        head.add(e);
        head.add(t);
        head.add(Box.createVerticalStrut(10));
        head.add(rule);
        return head;
    }

    private JPanel sectionPanel() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(Color.WHITE);
        p.setBorder(new EmptyBorder(56, 70, 56, 70));
        return p;
    }

    private JPanel sectionPanelSoft() {
        JPanel p = sectionPanel();
        p.setBackground(Theme.BG_LIGHT);
        return p;
    }

    // ---------- Quick Access ----------

    private JPanel buildQuickAccess() {
        JPanel sec = sectionPanel();
        JPanel h = sectionHeader("Quick Access", "Everything You Need, One Step Away");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(34));

        JPanel grid = new JPanel(new GridLayout(2, 3, 20, 20));
        grid.setOpaque(false);
        grid.setMaximumSize(new Dimension(1120, 320));
        grid.setAlignmentX(Component.CENTER_ALIGNMENT);

        addQuickCard(grid, "📅", "Academic Calendar", "Semester schedules, exam dates, holidays, and important academic deadlines.", new Color(0x1F6FB2));
        addQuickCard(grid, "🗓️", "Class Routine", "Daily and weekly class schedules for every department, batch, and section.", new Color(0x2E8B57));
        addQuickCard(grid, "📢", "Notice Board", "Official announcements, circulars, and important campus updates.", new Color(0xB8860B));
        addQuickCard(grid, "📚", "Course Information", "Course catalog with credits, types, and assigned faculty for each program.", new Color(0x7D3C98));
        addQuickCard(grid, "🚪", "Room Availability", "Live availability of theory rooms and laboratories across the campus.", new Color(0x00838F));
        addQuickCard(grid, "🎁", "Student Helping Zone", "Submit academic questions, requests, and get support from faculty.", new Color(0xC0392B));

        sec.add(grid);
        return sec;
    }

    private void addQuickCard(JPanel grid, String icon, String title, String desc, Color color) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(22, 20, 22, 20)));
        card.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel ic = new JLabel(icon);
        ic.setOpaque(true);
        ic.setBackground(color);
        ic.setForeground(Color.WHITE);
        ic.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
        ic.setHorizontalAlignment(SwingConstants.CENTER);
        ic.setPreferredSize(new Dimension(52, 52));
        ic.setMaximumSize(new Dimension(52, 52));
        ic.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.BOLD, 15));
        t.setForeground(Theme.PRIMARY_DARK);
        t.setAlignmentX(Component.CENTER_ALIGNMENT);
        t.setBorder(new EmptyBorder(12, 0, 4, 0));

        JLabel d = new JLabel("<html><div style='width:220px;text-align:center'>" + desc + "</div></html>");
        d.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        d.setForeground(Theme.TEXT_SECONDARY);
        d.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(ic);
        card.add(t);
        card.add(d);

        card.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(color, 1, true),
                    new EmptyBorder(22, 20, 22, 20)));
                card.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
            @Override public void mouseExited(MouseEvent e) {
                card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
                    new EmptyBorder(22, 20, 22, 20)));
            }
        });
        grid.add(card);
    }

    // ---------- Notices ----------

    private JPanel buildNoticesSection() {
        JPanel sec = sectionPanelSoft();
        JPanel h = sectionHeader("Official Announcements", "Latest Notices");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(30));

        String[][] notices = {
            {"29", "Jul", "IMPORTANT · NEW", "Mid-term Examination Schedule Published",
             "The mid-term examination for all departments will begin next month. Students must collect their admit cards from the department office before the exam."},
            {"26", "Jul", "NEW", "OOP Lab Class Rescheduled for CSE-23",
             "The Object-Oriented Programming lab has been moved to Sunday 2:00 PM in Room 301 (Computer Lab)."},
            {"21", "Jul", "IMPORTANT", "Semester Registration Fee Deadline",
             "All students are requested to complete semester registration fee payments before the deadline. Late payment will incur a fine."}
        };

        for (String[] n : notices) {
            sec.add(noticeRow(n[0], n[1], n[2], n[3], n[4]));
            sec.add(Box.createVerticalStrut(12));
        }

        JPanel center = new JPanel(new FlowLayout(FlowLayout.CENTER));
        center.setOpaque(false);
        JButton viewAll = new JButton("View All Notices");
        viewAll.setFont(Theme.FONT_BUTTON);
        viewAll.setForeground(Theme.PRIMARY_COLOR);
        viewAll.setBackground(Color.WHITE);
        viewAll.setFocusPainted(false);
        viewAll.setBorder(BorderFactory.createLineBorder(Theme.PRIMARY_COLOR, 2));
        viewAll.setPreferredSize(new Dimension(190, 42));
        viewAll.setCursor(new Cursor(Cursor.HAND_CURSOR));
        center.add(viewAll);
        sec.add(center);
        return sec;
    }

    private JPanel noticeRow(String day, String month, String tags, String title, String desc) {
        JPanel row = new JPanel(new BorderLayout(16, 0));
        row.setBackground(Color.WHITE);
        row.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(16, 18, 16, 18)));
        row.setMaximumSize(new Dimension(980, 130));
        row.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel dateBox = new JPanel();
        dateBox.setLayout(new BoxLayout(dateBox, BoxLayout.Y_AXIS));
        dateBox.setBackground(Theme.BG_LIGHT);
        dateBox.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        JLabel dd = new JLabel(day);
        dd.setFont(new Font("Segoe UI", Font.BOLD, 22));
        dd.setForeground(Theme.PRIMARY_DARK);
        dd.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel mm = new JLabel(month.toUpperCase());
        mm.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        mm.setForeground(Theme.TEXT_SECONDARY);
        mm.setAlignmentX(Component.CENTER_ALIGNMENT);
        dateBox.add(dd);
        dateBox.add(mm);
        row.add(dateBox, BorderLayout.WEST);

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setOpaque(false);
        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.BOLD, 14).deriveFont(14.5f));
        t.setForeground(Theme.TEXT_PRIMARY);
        JLabel tg = new JLabel(tags);
        tg.setFont(new Font("Segoe UI", Font.BOLD, 10).deriveFont(10.5f));
        tg.setForeground(Theme.PRIMARY_COLOR);
        JLabel d = new JLabel("<html><body style='width:700px'>" + desc + "</body></html>");
        d.setFont(new Font("Segoe UI", Font.PLAIN, 12).deriveFont(12.5f));
        d.setForeground(Theme.TEXT_SECONDARY);
        body.add(tg);
        body.add(Box.createVerticalStrut(3));
        body.add(t);
        body.add(Box.createVerticalStrut(4));
        body.add(d);
        row.add(body, BorderLayout.CENTER);

        return row;
    }

    // ---------- News & Events ----------

    private JPanel buildNewsEventsSection() {
        JPanel sec = sectionPanel();
        JPanel h = sectionHeader("Stay Informed", "Latest News & Events");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(30));

        JPanel columns = new JPanel(new BorderLayout(34, 0));
        columns.setOpaque(false);
        columns.setMaximumSize(new Dimension(1120, 360));
        columns.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Left: Latest News
        JPanel newsCol = new JPanel();
        newsCol.setLayout(new BoxLayout(newsCol, BoxLayout.Y_AXIS));
        newsCol.setOpaque(false);

        newsCol.add(newsCard("Acadexa Delegation Wins National Innovation Award",
            "25 July 2026", "Our students' smart-textile project earned first place at the national innovation competition.", new Color(0x1A7A48)));
        newsCol.add(Box.createVerticalStrut(14));
        newsCol.add(newsCard("New Textile Research Laboratory Inaugurated",
            "18 July 2026", "A state-of-the-art textile research laboratory is now open for student and faculty research.", new Color(0x123C6E)));

        // Right: Upcoming Events
        JPanel eventsCol = new JPanel();
        eventsCol.setLayout(new BoxLayout(eventsCol, BoxLayout.Y_AXIS));
        eventsCol.setOpaque(false);

        eventsCol.add(eventRow("AUG", "15", "Acadexa Tech Fest 2026", "9:00 AM · Central Auditorium · Technology", "OPEN"));
        eventsCol.add(Box.createVerticalStrut(10));
        eventsCol.add(eventRow("SEP", "05", "Career Development Workshop", "2:30 PM · Seminar Hall · Career", "OPEN"));
        eventsCol.add(Box.createVerticalStrut(10));
        eventsCol.add(eventRow("SEP", "18", "Textile Innovation Seminar", "11:00 AM · TEX Auditorium · Seminar", "OPEN"));
        eventsCol.add(Box.createVerticalStrut(10));
        eventsCol.add(eventRow("OCT", "02", "Inter-Department Programming Contest", "10:00 AM · Computer Lab · Contest", "FULL"));

        columns.add(newsCol, BorderLayout.WEST);
        columns.add(eventsCol, BorderLayout.CENTER);
        sec.add(columns);
        return sec;
    }

    private JPanel newsCard(String title, String date, String desc, Color color) {
        JPanel card = new JPanel(new BorderLayout(14, 0));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(14, 14, 14, 14)));
        card.setMaximumSize(new Dimension(560, 150));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel thumb = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setColor(color);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2d.setColor(new Color(0xE3C87D));
                g2d.fillOval(getWidth() - 40, 10, 24, 24);
                g2d.setColor(new Color(0, 0, 0, 60));
                g2d.fillRect(8, getHeight() - 40, 40, 40);
                g2d.dispose();
            }
        };
        thumb.setPreferredSize(new Dimension(150, 100));
        thumb.setMaximumSize(new Dimension(150, 100));

        JPanel txt = new JPanel();
        txt.setLayout(new BoxLayout(txt, BoxLayout.Y_AXIS));
        txt.setOpaque(false);
        JLabel t = new JLabel("<html><body style='width:340px'><b>" + title + "</b></body></html>");
        t.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        t.setForeground(Theme.TEXT_PRIMARY);
        JLabel d = new JLabel(date);
        d.setFont(new Font("Segoe UI", Font.BOLD, 11).deriveFont(11.5f));
        d.setForeground(new Color(0xB8860B));
        d.setBorder(new EmptyBorder(4, 0, 4, 0));
        JLabel ds = new JLabel("<html><body style='width:340px'>" + desc + "</body></html>");
        ds.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        ds.setForeground(Theme.TEXT_SECONDARY);
        txt.add(d);
        txt.add(t);
        txt.add(ds);

        card.add(thumb, BorderLayout.WEST);
        card.add(txt, BorderLayout.CENTER);
        return card;
    }

    private JPanel eventRow(String month, String day, String title, String meta, String status) {
        JPanel row = new JPanel(new BorderLayout(14, 0));
        row.setBackground(Color.WHITE);
        row.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(11, 12, 11, 12)));
        row.setMaximumSize(new Dimension(560, 74));
        row.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel cal = new JPanel();
        cal.setLayout(new BoxLayout(cal, BoxLayout.Y_AXIS));
        cal.setBackground(Theme.PRIMARY_COLOR);
        cal.setPreferredSize(new Dimension(56, 56));
        cal.setMaximumSize(new Dimension(56, 56));
        JLabel m = new JLabel(month);
        m.setFont(new Font("Segoe UI", Font.BOLD, 9));
        m.setForeground(Color.WHITE);
        m.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel d = new JLabel(day);
        d.setFont(new Font("Segoe UI", Font.BOLD, 19));
        d.setForeground(Color.WHITE);
        d.setAlignmentX(Component.CENTER_ALIGNMENT);
        cal.add(Box.createVerticalStrut(6));
        cal.add(m);
        cal.add(d);

        JPanel txt = new JPanel();
        txt.setLayout(new BoxLayout(txt, BoxLayout.Y_AXIS));
        txt.setOpaque(false);
        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.BOLD, 13));
        t.setForeground(Theme.TEXT_PRIMARY);
        JLabel me = new JLabel(meta);
        me.setFont(new Font("Segoe UI", Font.PLAIN, 11).deriveFont(11.5f));
        me.setForeground(Theme.TEXT_SECONDARY);
        txt.add(t);
        txt.add(me);

        // Registration status badge
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        right.setOpaque(false);
        JLabel st = new JLabel(status.equals("FULL") ? "SEATS FULL" : "REGISTRATION OPEN");
        st.setFont(new Font("Segoe UI", Font.BOLD, 9).deriveFont(9.5f));
        st.setForeground(status.equals("FULL") ? Theme.DANGER_COLOR : Theme.PRIMARY_LIGHT);
        right.add(st);
        row.add(right, BorderLayout.EAST);

        row.add(cal, BorderLayout.WEST);
        row.add(txt, BorderLayout.CENTER);
        return row;
    }

    // ---------- About ----------

    private JPanel buildAboutSection() {
        JPanel sec = sectionPanel();
        JPanel h = sectionHeader("About Acadexa", "Shaping Engineers & Innovators");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(30));

        JPanel grid = new JPanel(new GridLayout(2, 3, 18, 18));
        grid.setOpaque(false);
        grid.setMaximumSize(new Dimension(1120, 320));
        grid.setAlignmentX(Component.CENTER_ALIGNMENT);

        addValueCard(grid, "🎯", "Our Mission", "Produce skilled engineers through quality education and practical training.");
        addValueCard(grid, "🔭", "Our Vision", "Be a leading institute in textile and engineering education in the region.");
        addValueCard(grid, "🏆", "Academic Excellence", "Rigorous curricula and distinguished faculty across five departments.");
        addValueCard(grid, "💡", "Innovation", "A culture of creativity, problem-solving, and applied engineering.");
        addValueCard(grid, "🔬", "Research", "Modern laboratories and research collaboration with industry.");
        addValueCard(grid, "🤝", "Industry Collaboration", "Partnerships that connect students to real-world opportunities.");

        sec.add(grid);
        sec.add(Box.createVerticalStrut(34));

        // Animated counters
        JPanel counters = new JPanel(new GridLayout(1, 5, 14, 0));
        counters.setOpaque(false);
        counters.setMaximumSize(new Dimension(1120, 110));
        counters.setAlignmentX(Component.CENTER_ALIGNMENT);
        addCounter(counters, "5", "Academic Departments");
        addCounter(counters, "5000", "Students");
        addCounter(counters, "150", "Faculty Members");
        addCounter(counters, "100", "Courses");
        addCounter(counters, "20", "Modern Laboratories");
        sec.add(counters);

        return sec;
    }

    private void addValueCard(JPanel grid, String icon, String title, String desc) {
        JPanel card = new JPanel(new BorderLayout(12, 0));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(16, 16, 16, 16)));

        JLabel ic = new JLabel(icon);
        ic.setOpaque(true);
        ic.setBackground(Theme.BG_HOVER);
        ic.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
        ic.setHorizontalAlignment(SwingConstants.CENTER);
        ic.setPreferredSize(new Dimension(48, 48));

        JPanel txt = new JPanel();
        txt.setLayout(new BoxLayout(txt, BoxLayout.Y_AXIS));
        txt.setOpaque(false);
        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.BOLD, 13).deriveFont(13.5f));
        t.setForeground(Theme.PRIMARY_DARK);
        JLabel d = new JLabel("<html><body style='width:200px'>" + desc + "</body></html>");
        d.setFont(new Font("Segoe UI", Font.PLAIN, 11).deriveFont(11.5f));
        d.setForeground(Theme.TEXT_SECONDARY);
        txt.add(t);
        txt.add(Box.createVerticalStrut(3));
        txt.add(d);

        card.add(ic, BorderLayout.WEST);
        card.add(txt, BorderLayout.CENTER);
        grid.add(card);
    }

    private void addCounter(JPanel parent, String number, String label) {
        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBackground(Color.WHITE);
        box.setBorder(BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true));
        box.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel n = new JLabel(number);
        n.setFont(new Font("Segoe UI", Font.BOLD, 24));
        n.setForeground(Theme.PRIMARY_COLOR);
        n.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel l = new JLabel(label);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        l.setForeground(Theme.TEXT_SECONDARY);
        l.setAlignmentX(Component.CENTER_ALIGNMENT);

        box.add(Box.createVerticalStrut(10));
        box.add(n);
        box.add(l);
        box.add(Box.createVerticalStrut(10));
        parent.add(box);
    }

    // ---------- Departments ----------

    private JPanel buildDepartmentsSection() {
        JPanel sec = sectionPanelSoft();
        JPanel h = sectionHeader("Academics", "Explore Our Departments");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(30));

        JPanel grid = new JPanel(new GridLayout(2, 3, 20, 20));
        grid.setOpaque(false);
        grid.setMaximumSize(new Dimension(1120, 470));
        grid.setAlignmentX(Component.CENTER_ALIGNMENT);

        addDeptCard(grid, "💻", "Computer Science & Engineering", "CSE", "Advancing software, computing, artificial intelligence, and digital innovation.", "CSE");
        addDeptCard(grid, "⚡", "Electrical & Electronic Engineering", "EEE", "Developing future engineers in electronics, power, communication, and automation.", "EEE");
        addDeptCard(grid, "🧵", "Textile Engineering", "TEX", "Leading education and innovation in textile technology and manufacturing.", "TEX");
        addDeptCard(grid, "👗", "Fashion Design & Apparel Engineering", "FDAE", "Combining creativity, technology, design, and apparel engineering.", "FDAE");
        addDeptCard(grid, "🏭", "Industrial & Production Engineering", "IPE", "Improving industrial systems, productivity, quality, and operations.", "IPE");
        addDeptCard(grid, "🎓", "Admissions & Programs", "ADMISSIONS", "Undergraduate programs, admission requirements, and scholarship opportunities.", null);

        sec.add(grid);
        return sec;
    }

    private void addDeptCard(JPanel grid, String icon, String title, String code, String desc, String deptKey) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(20, 20, 20, 20)));
        card.setAlignmentX(Component.CENTER_ALIGNMENT);
        if (deptKey != null) {
            card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        top.setOpaque(false);
        top.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel ic = new JLabel(icon);
        ic.setOpaque(true);
        ic.setBackground(Theme.PRIMARY_COLOR);
        ic.setForeground(Color.WHITE);
        ic.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
        ic.setHorizontalAlignment(SwingConstants.CENTER);
        ic.setPreferredSize(new Dimension(50, 50));

        JPanel tt = new JPanel();
        tt.setLayout(new BoxLayout(tt, BoxLayout.Y_AXIS));
        tt.setOpaque(false);
        JLabel t = new JLabel("<html><body style='width:170px'>" + title + "</body></html>");
        t.setFont(new Font("Segoe UI", Font.BOLD, 13).deriveFont(13.5f));
        t.setForeground(Theme.PRIMARY_DARK);
        JLabel c = new JLabel(code);
        c.setFont(new Font("Segoe UI", Font.BOLD, 10).deriveFont(10.5f));
        c.setForeground(new Color(0xB8860B));
        tt.add(t);
        tt.add(c);
        top.add(ic);
        top.add(tt);

        JLabel d = new JLabel("<html><body style='width:260px'>" + desc + "</body></html>");
        d.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        d.setForeground(Theme.TEXT_SECONDARY);
        d.setAlignmentX(Component.LEFT_ALIGNMENT);
        d.setBorder(new EmptyBorder(10, 0, 0, 0));

        JButton btn = new JButton(deptKey == null ? "View Programs" : "Explore Department");
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setForeground(Theme.PRIMARY_COLOR);
        btn.setBackground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(Theme.PRIMARY_COLOR, 1, true));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 18, 8, 18));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        if (deptKey == null) {
            btn.addActionListener(e -> scrollLandingTo("SERVICES"));
        } else {
            btn.addActionListener(e -> openDepartmentPage(deptKey));
        }
        btn.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                btn.setBackground(Theme.PRIMARY_COLOR);
                btn.setForeground(Color.WHITE);
            }
            @Override public void mouseExited(MouseEvent e) {
                btn.setBackground(Color.WHITE);
                btn.setForeground(Theme.PRIMARY_COLOR);
            }
        });

        card.add(top);
        card.add(d);
        card.add(Box.createVerticalStrut(14));
        card.add(btn);
        if (deptKey != null) {
            card.addMouseListener(new MouseAdapter() {
                @Override public void mouseClicked(MouseEvent e) { openDepartmentPage(deptKey); }
                @Override public void mouseEntered(MouseEvent e) {
                    card.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Theme.PRIMARY_LIGHT, 1, true),
                        new EmptyBorder(20, 20, 20, 20)));
                }
                @Override public void mouseExited(MouseEvent e) {
                    card.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
                        new EmptyBorder(20, 20, 20, 20)));
                }
            });
        }
        grid.add(card);
    }

    // ---------- Stats Band ----------

    private JPanel buildStatsBand() {
        JPanel band = new JPanel();
        band.setBackground(Theme.PRIMARY_DARK);
        band.setBorder(new EmptyBorder(50, 70, 50, 70));
        band.setLayout(new BoxLayout(band, BoxLayout.Y_AXIS));
        band.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel grid = new JPanel(new GridLayout(1, 6, 24, 0));
        grid.setOpaque(false);
        grid.setMaximumSize(new Dimension(1160, 110));
        grid.setAlignmentX(Component.CENTER_ALIGNMENT);

        String[][] stats = {
            {"🎓", "5000", "Total Students"},
            {"👨‍🏫", "150", "Total Teachers"},
            {"🏛️", "5", "Academic Departments"},
            {"📚", "100", "Active Courses"},
            {"🔬", "20", "Modern Laboratories"},
            {"🎭", "15", "Campus Clubs"}
        };
        for (String[] s : stats) {
            JPanel box = new JPanel();
            box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
            box.setOpaque(false);
            JLabel ic = new JLabel(s[0]);
            ic.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 26));
            ic.setAlignmentX(Component.CENTER_ALIGNMENT);
            JLabel n = new JLabel(s[1]);
            n.setFont(new Font("Segoe UI", Font.BOLD, 30));
            n.setForeground(Color.WHITE);
            n.setAlignmentX(Component.CENTER_ALIGNMENT);
            JLabel l = new JLabel(s[2]);
            l.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            l.setForeground(new Color(0xBFE0CC));
            l.setAlignmentX(Component.CENTER_ALIGNMENT);
            box.add(ic);
            box.add(Box.createVerticalStrut(4));
            box.add(n);
            box.add(l);
            grid.add(box);
        }

        band.add(grid);
        return band;
    }

    // ---------- Director ----------

    private JPanel buildDirectorSection() {
        JPanel sec = sectionPanel();
        JPanel h = sectionHeader("Leadership", "Message from the Director");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(30));

        JPanel row = new JPanel(new BorderLayout(40, 0));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(1040, 320));
        row.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Photograph placeholder
        JPanel photo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, Theme.PRIMARY_COLOR, getWidth(), getHeight(), Theme.PRIMARY_DARK);
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);
                g2d.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 90));
                g2d.setColor(new Color(255, 255, 255, 220));
                g2d.drawString("👤", getWidth()/2 - 42, getHeight()/2 + 20);
                g2d.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                g2d.setColor(new Color(0xCFE9D8));
                g2d.drawString("Photograph", getWidth()/2 - 32, getHeight() - 26);
                g2d.dispose();
            }
        };
        photo.setPreferredSize(new Dimension(260, 330));
        photo.setMaximumSize(new Dimension(260, 330));
        row.add(photo, BorderLayout.WEST);

        JPanel txt = new JPanel();
        txt.setLayout(new BoxLayout(txt, BoxLayout.Y_AXIS));
        txt.setOpaque(false);
        JLabel quote = new JLabel("<html><body style='width:640px'><i>“Welcome to the Acadexa — a campus where academic excellence, research, and innovation come together. Our Smart Campus platform reflects our commitment to a connected, modern learning environment. I invite every student and faculty member to make the most of what Acadexa offers.”</i></body></html>");
        quote.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        quote.setForeground(Theme.TEXT_SECONDARY);
        JLabel nm = new JLabel("Director, Acadexa");
        nm.setFont(new Font("Segoe UI", Font.BOLD, 17));
        nm.setForeground(Theme.PRIMARY_DARK);
        nm.setBorder(new EmptyBorder(18, 0, 2, 0));
        JLabel ds = new JLabel("Acadexa");
        ds.setFont(new Font("Segoe UI", Font.PLAIN, 12).deriveFont(12.5f));
        ds.setForeground(Theme.TEXT_SECONDARY);

        txt.add(quote);
        txt.add(nm);
        txt.add(ds);
        row.add(txt, BorderLayout.CENTER);

        sec.add(row);
        return sec;
    }

    // ---------- Upcoming Events ----------

    private JPanel buildUpcomingEventsSection() {
        JPanel sec = sectionPanelSoft();
        JPanel h = sectionHeader("Mark Your Calendar", "Upcoming Events");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(30));

        String[][] events = {
            {"AUG", "15", "Acadexa Tech Fest 2026", "9:00 AM – 6:00 PM", "Central Auditorium", "Technology", "REGISTRATION OPEN"},
            {"SEP", "05", "Career Development Workshop", "2:30 PM – 5:00 PM", "Seminar Hall", "Career", "REGISTRATION OPEN"},
            {"SEP", "18", "Textile Innovation Seminar", "11:00 AM – 1:00 PM", "TEX Auditorium", "Seminar", "REGISTRATION OPEN"},
            {"OCT", "02", "Inter-Department Programming Contest", "10:00 AM – 4:00 PM", "Computer Lab", "Contest", "SEATS FULL"},
            {"OCT", "20", "Research and Project Exhibition", "10:00 AM – 5:00 PM", "Main Gallery", "Research", "REGISTRATION OPEN"}
        };

        for (String[] ev : events) {
            sec.add(eventTimelineRow(ev[0], ev[1], ev[2], ev[3], ev[4], ev[5], ev[6]));
            sec.add(Box.createVerticalStrut(12));
        }

        JPanel center = new JPanel(new FlowLayout(FlowLayout.CENTER));
        center.setOpaque(false);
        JButton viewAll = new JButton("View All Events");
        viewAll.setFont(Theme.FONT_BUTTON);
        viewAll.setForeground(Theme.PRIMARY_COLOR);
        viewAll.setBackground(Color.WHITE);
        viewAll.setFocusPainted(false);
        viewAll.setBorder(BorderFactory.createLineBorder(Theme.PRIMARY_COLOR, 2));
        viewAll.setPreferredSize(new Dimension(190, 42));
        viewAll.setCursor(new Cursor(Cursor.HAND_CURSOR));
        center.add(viewAll);
        sec.add(center);
        return sec;
    }

    private JPanel eventTimelineRow(String month, String day, String title, String time, String location, String category, String status) {
        JPanel row = new JPanel(new BorderLayout(16, 0));
        row.setBackground(Color.WHITE);
        row.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(13, 16, 13, 16)));
        row.setMaximumSize(new Dimension(980, 84));
        row.setAlignmentX(Component.CENTER_ALIGNMENT);
        row.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Calendar block
        JPanel cal = new JPanel();
        cal.setLayout(new BoxLayout(cal, BoxLayout.Y_AXIS));
        cal.setBackground(Theme.PRIMARY_COLOR);
        cal.setPreferredSize(new Dimension(58, 60));
        cal.setMaximumSize(new Dimension(58, 60));
        JLabel m = new JLabel(month);
        m.setFont(new Font("Segoe UI", Font.BOLD, 9));
        m.setForeground(Color.WHITE);
        m.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel d = new JLabel(day);
        d.setFont(new Font("Segoe UI", Font.BOLD, 21));
        d.setForeground(Color.WHITE);
        d.setAlignmentX(Component.CENTER_ALIGNMENT);
        cal.add(Box.createVerticalStrut(7));
        cal.add(m);
        cal.add(d);

        JPanel txt = new JPanel();
        txt.setLayout(new BoxLayout(txt, BoxLayout.Y_AXIS));
        txt.setOpaque(false);
        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.BOLD, 14).deriveFont(14.5f));
        t.setForeground(Theme.TEXT_PRIMARY);
        JLabel me = new JLabel("🕒 " + time + "   📍 " + location + "   🏷️ " + category);
        me.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        me.setForeground(Theme.TEXT_SECONDARY);
        txt.add(t);
        txt.add(Box.createVerticalStrut(3));
        txt.add(me);

        // Registration status badge
        boolean full = status.contains("FULL");
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        right.setOpaque(false);
        JLabel st = new JLabel(status);
        st.setFont(new Font("Segoe UI", Font.BOLD, 10));
        st.setOpaque(true);
        st.setForeground(full ? Theme.DANGER_COLOR : Theme.PRIMARY_LIGHT);
        st.setBackground(full ? new Color(0xFDE9E8) : new Color(0xE3F2EA));
        st.setBorder(new EmptyBorder(4, 12, 4, 12));
        right.add(st);

        row.add(cal, BorderLayout.WEST);
        row.add(txt, BorderLayout.CENTER);
        row.add(right, BorderLayout.EAST);
        return row;
    }

    // ---------- Campus Life Gallery ----------

    private JPanel buildGallerySection() {
        JPanel sec = sectionPanel();
        JPanel h = sectionHeader("Life at Acadexa", "Campus Life Gallery");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(30));

        JPanel grid = new JPanel(new GridLayout(0, 4, 14, 14));
        grid.setOpaque(false);
        grid.setMaximumSize(new Dimension(1120, 460));
        grid.setAlignmentX(Component.CENTER_ALIGNMENT);

        String[][] items = {
            {"\uD83C\uDF93", "ACADEMIC", "Academic Activities", "Seminars, workshops, and classroom learning across the campus.", "#1F6FB2", "#123C6E"},
            {"\uD83D\uDD2C", "RESEARCH", "Laboratories", "Modern textile, electrical, and computer laboratories.", "#1A7A48", "#0E3A22"},
            {"\uD83C\uDFB2", "CLUBS", "Student Clubs", "Programming, robotics, cultural, and sports clubs.", "#B8860B", "#7A5206"},
            {"\uD83C\uDFAD", "CULTURE", "Cultural Programs", "Festivals, performances, and cultural celebrations.", "#8E44AD", "#5B2C6F"},
            {"\u26BD", "SPORTS", "Sports", "Inter-department tournaments and athletic events.", "#C0392B", "#7B241C"},
            {"\uD83C\uDF89", "EVENTS", "Campus Events", "Tech fest, exhibitions, and annual celebrations.", "#00838F", "#004D52"},
            {"\uD83C\uDFD9️", "CAMPUS", "Campus Panorama", "Green campus, academic blocks, and student life.", "#2E8B57", "#145A32"}
        };

        for (String[] it : items) {
            grid.add(galleryTile(it[0], it[1], it[2], it[3], Color.decode(it[4]), Color.decode(it[5])));
        }
        sec.add(grid);
        return sec;
    }

    private JPanel galleryTile(String icon, String category, String title, String desc, Color c1, Color c2) {
        JPanel tile = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, c1, getWidth(), getHeight(), c2);
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 13, 13);

                // Emoji icon
                g2d.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 44));
                g2d.setColor(new Color(255, 255, 255, 235));
                g2d.drawString(icon, 18, 58);

                // Category badge
                g2d.setFont(new Font("Segoe UI", Font.BOLD, 10));
                g2d.setColor(new Color(227, 200, 125, 235));
                g2d.fillRoundRect(18, 82, g2d.getFontMetrics().stringWidth(category) + 18, 20, 20, 20);
                g2d.setColor(Theme.PRIMARY_DARK);
                g2d.drawString(category, 27, 96);

                // Title overlay at bottom
                g2d.setFont(new Font("Segoe UI", Font.BOLD, 14));
                g2d.setColor(Color.WHITE);
                g2d.drawString(title, 18, getHeight() - 22);

                g2d.dispose();
            }
        };
        tile.setPreferredSize(new Dimension(0, 148));
        tile.setOpaque(false);
        tile.setCursor(new Cursor(Cursor.HAND_CURSOR));
        tile.setToolTipText(title + " - " + desc);
        tile.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                tile.setBorder(BorderFactory.createLineBorder(Theme.SECONDARY_COLOR, 3, true));
            }
            @Override public void mouseExited(MouseEvent e) {
                tile.setBorder(null);
            }
            @Override public void mouseClicked(MouseEvent e) {
                showGalleryPreview(icon, category, title, desc, c1, c2);
            }
        });
        return tile;
    }

    private void showGalleryPreview(String icon, String category, String title, String desc, Color c1, Color c2) {
        JDialog dlg = new JDialog(this, "Campus Life - " + title, true);
        dlg.setSize(430, 380);
        dlg.setLocationRelativeTo(this);

        JPanel art = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                GradientPaint gp = new GradientPaint(0, 0, c1, getWidth(), getHeight(), c2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 110));
                g2d.setColor(new Color(255, 255, 255, 235));
                g2d.drawString(icon, getWidth() / 2 - 50, getHeight() / 2 + 35);
                g2d.setFont(new Font("Segoe UI", Font.BOLD, 11));
                g2d.setColor(Theme.SECONDARY_COLOR);
                g2d.fillRoundRect(getWidth() / 2 - 45, 24, 90, 22, 22, 22);
                g2d.setColor(Theme.PRIMARY_DARK);
                g2d.drawString(category, getWidth() / 2 - 28, 40);
                g2d.dispose();
            }
        };
        art.setPreferredSize(new Dimension(0, 220));

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(Color.WHITE);
        body.setBorder(new EmptyBorder(18, 24, 22, 24));
        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.BOLD, 18));
        t.setForeground(Theme.PRIMARY_DARK);
        t.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel ds = new JLabel("<html><div style='width:330px;text-align:center'>" + desc + "</div></html>");
        ds.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        ds.setForeground(Theme.TEXT_SECONDARY);
        ds.setAlignmentX(Component.CENTER_ALIGNMENT);
        ds.setBorder(new EmptyBorder(10, 0, 0, 0));
        JButton close = new JButton("Close");
        close.setFont(Theme.FONT_BUTTON);
        close.setBackground(Theme.PRIMARY_COLOR);
        close.setForeground(Color.WHITE);
        close.setFocusPainted(false);
        close.setBorderPainted(false);
        close.setAlignmentX(Component.CENTER_ALIGNMENT);
        close.setPreferredSize(new Dimension(120, 36));
        close.setCursor(new Cursor(Cursor.HAND_CURSOR));
        close.addActionListener(e -> dlg.dispose());
        body.add(t);
        body.add(ds);
        body.add(Box.createVerticalStrut(14));
        body.add(close);

        dlg.setLayout(new BorderLayout());
        dlg.add(art, BorderLayout.CENTER);
        dlg.add(body, BorderLayout.SOUTH);
        dlg.setVisible(true);
    }

    // ---------- Student Services ----------

    private JPanel buildServicesSection() {
        JPanel sec = sectionPanelSoft();
        JPanel h = sectionHeader("Student Life", "Student Services");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(30));

        JPanel grid = new JPanel(new GridLayout(2, 4, 18, 18));
        grid.setOpaque(false);
        grid.setMaximumSize(new Dimension(1120, 380));
        grid.setAlignmentX(Component.CENTER_ALIGNMENT);

        addServiceCard(grid, "🎁", "Student Helping Zone", "Submit questions, report problems, and track support requests.");
        addServiceCard(grid, "📘", "Academic Support", "Advising, tutoring, and academic guidance services.");
        addServiceCard(grid, "👩‍🏫", "Batch Course Coordinator", "Connect with your batch coordinators (CC-1 & CC-2).");
        addServiceCard(grid, "🗓️", "Teacher Meeting Request", "Request meetings with faculty members online.");
        addServiceCard(grid, "🎓", "Scholarship Information", "Scholarship programs, criteria, and application guidance.");
        addServiceCard(grid, "💼", "Career Support", "Internships, placements, and career development workshops.");
        addServiceCard(grid, "🎭", "Club Activities", "Join programming, robotics, cultural, and sports clubs.");
        addServiceCard(grid, "🏛️", "Campus Facilities", "Library, labs, cafeterias, transport, and hostels.");

        sec.add(grid);
        return sec;
    }

    private void addServiceCard(JPanel grid, String icon, String title, String desc) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(18, 16, 18, 16)));
        card.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel ic = new JLabel(icon);
        ic.setOpaque(true);
        ic.setBackground(Theme.BG_HOVER);
        ic.setForeground(Theme.PRIMARY_COLOR);
        ic.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
        ic.setHorizontalAlignment(SwingConstants.CENTER);
        ic.setPreferredSize(new Dimension(52, 52));
        ic.setMaximumSize(new Dimension(52, 52));
        ic.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.BOLD, 13).deriveFont(13.5f));
        t.setForeground(Theme.PRIMARY_DARK);
        t.setAlignmentX(Component.CENTER_ALIGNMENT);
        t.setBorder(new EmptyBorder(10, 0, 4, 0));

        JLabel d = new JLabel("<html><div style='width:190px;text-align:center'>" + desc + "</div></html>");
        d.setFont(new Font("Segoe UI", Font.PLAIN, 11).deriveFont(11.5f));
        d.setForeground(Theme.TEXT_SECONDARY);
        d.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(ic);
        card.add(t);
        card.add(d);
        grid.add(card);
    }

    // ---------- Footer ----------

    private JPanel buildFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(Theme.PRIMARY_DARKER);
        footer.setBorder(new EmptyBorder(40, 70, 18, 70));

        JPanel grid = new JPanel(new GridLayout(1, 4, 40, 0));
        grid.setOpaque(false);

        // Info
        JPanel c1 = new JPanel();
        c1.setLayout(new BoxLayout(c1, BoxLayout.Y_AXIS));
        c1.setOpaque(false);
        footerTitle(c1, "Acadexa – Smart University Management System");
        footerText(c1, "Acadexa");
        footerText(c1, "Acadexa Avenue, University Town, Bangladesh");

        // Quick links
        JPanel c2 = new JPanel();
        c2.setLayout(new BoxLayout(c2, BoxLayout.Y_AXIS));
        c2.setOpaque(false);
        footerTitle(c2, "Quick Links");
        footerLink(c2, "About Acadexa", () -> scrollLandingTo("ABOUT"));
        footerLink(c2, "Academic Programs", () -> scrollLandingTo("DEPARTMENTS"));
        footerLink(c2, "Departments", () -> scrollLandingTo("DEPARTMENTS"));
        footerLink(c2, "Notices", () -> scrollLandingTo("NOTICES"));
        footerLink(c2, "News and Events", () -> scrollLandingTo("NEWS"));
        footerLink(c2, "Student Services", () -> scrollLandingTo("SERVICES"));

        // Portal links
        JPanel c3 = new JPanel();
        c3.setLayout(new BoxLayout(c3, BoxLayout.Y_AXIS));
        c3.setOpaque(false);
        footerTitle(c3, "Portal Links");
        footerPortalLink(c3, "Student Portal", "Student");
        footerPortalLink(c3, "Teacher Portal", "Teacher");
        footerPortalLink(c3, "Admin Portal", "Admin");

        // Contact
        JPanel c4 = new JPanel();
        c4.setLayout(new BoxLayout(c4, BoxLayout.Y_AXIS));
        c4.setOpaque(false);
        footerTitle(c4, "Contact");
        footerText(c4, "✉️ info@acadexa.edu");
        footerText(c4, "📞 +880-2-7710970");
        footerText(c4, "📍 Acadexa Avenue, University Town");

        grid.add(c1); grid.add(c2); grid.add(c3); grid.add(c4);
        footer.add(grid, BorderLayout.CENTER);

        JLabel bottom = new JLabel("© 2026 Acadexa – Smart University Management System. All Rights Reserved.", SwingConstants.CENTER);
        bottom.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        bottom.setForeground(new Color(0x9DBCAB));
        bottom.setBorder(new EmptyBorder(24, 0, 0, 0));
        footer.add(bottom, BorderLayout.SOUTH);

        return footer;
    }

    private void footerTitle(JPanel panel, String text) {
        JLabel t = new JLabel(text);
        t.setFont(new Font("Segoe UI", Font.BOLD, 13).deriveFont(13.5f));
        t.setForeground(Color.WHITE);
        t.setBorder(new EmptyBorder(0, 0, 10, 0));
        panel.add(t);
    }

    private void footerText(JPanel panel, String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        l.setForeground(new Color(0xC8DDD0));
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        l.setBorder(new EmptyBorder(0, 0, 6, 0));
        panel.add(l);
    }

    private void footerLink(JPanel panel, String text, Runnable action) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        l.setForeground(new Color(0xC8DDD0));
        l.setCursor(new Cursor(Cursor.HAND_CURSOR));
        l.setBorder(new EmptyBorder(0, 0, 7, 0));
        l.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { l.setForeground(new Color(0xE3C87D)); }
            @Override public void mouseExited(MouseEvent e) { l.setForeground(new Color(0xC8DDD0)); }
            @Override public void mouseClicked(MouseEvent e) { action.run(); }
        });
        panel.add(l);
    }

    private void footerPortalLink(JPanel panel, String text, String role) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        l.setForeground(new Color(0xC8DDD0));
        l.setCursor(new Cursor(Cursor.HAND_CURSOR));
        l.setBorder(new EmptyBorder(0, 0, 7, 0));
        l.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { l.setForeground(new Color(0xE3C87D)); }
            @Override public void mouseExited(MouseEvent e) { l.setForeground(new Color(0xC8DDD0)); }
        });
        l.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) { openRoleLogin(role); }
        });
        panel.add(l);
    }

    private void scrollLandingTo(String target) {
        // Anchor behavior - each landing page section is registered in sectionRefs
        JScrollPane scroll = findScrollPane(landingPanel);
        if (scroll == null) return;
        JComponent section = sectionRefs.get(target);
        if (section == null) {
            scroll.getVerticalScrollBar().setValue(0);
            return;
        }
        PublicPageKit.animateScroll(scroll, section);
    }

    private JScrollPane findScrollPane(Component c) {
        if (c instanceof JScrollPane) return (JScrollPane) c;
        if (c instanceof Container) {
            for (Component child : ((Container) c).getComponents()) {
                JScrollPane found = findScrollPane(child);
                if (found != null) return found;
            }
        }
        return null;
    }

    // ================= PUBLIC SUB-PAGES =================

    /**
     * Opens a department detail page (built lazily and cached).
     * The page is added as a new card in the root CardLayout.
     */
    public void openDepartmentPage(String key) {
        JScrollPane page = deptPages.get(key);
        if (page == null) {
            DepartmentDetail d = WebsiteContent.department(key);
            if (d == null) return;
            page = new DepartmentPage(this, d).build();
            deptPages.put(key, page);
            rootPanel.add(page, "dept-" + key);
        }
        rootLayout.show(rootPanel, "dept-" + key);
    }

    /**
     * Opens a teacher profile page (built lazily and cached).
     * The page is added as a new card in the root CardLayout.
     */
    public void openTeacherProfilePage(String id) {
        JScrollPane page = profilePages.get(id);
        if (page == null) {
            TeacherProfile p = WebsiteContent.findProfile(id);
            if (p == null) return;
            page = new TeacherProfilePage(this, p).build();
            profilePages.put(id, page);
            rootPanel.add(page, "profile-" + id);
        }
        rootLayout.show(rootPanel, "profile-" + id);
    }

    /**
     * Returns to the landing page and optionally scrolls to a section.
     */
    public void showLandingAndScroll(String section) {
        rootLayout.show(rootPanel, "landing");
        if (section != null && !section.isEmpty()) {
            scrollLandingTo(section);
        }
    }

    // ================= LOGIN PAGE =================

    private JPanel buildLoginPage() {
        JPanel page = new JPanel(new GridBagLayout());
        page.setBackground(Theme.BG_LIGHT);

        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.gridy = 0;

        // Outer shell
        JPanel shell = new JPanel(new BorderLayout(0, 0));
        shell.setMaximumSize(new Dimension(960, 520));
        shell.setPreferredSize(new Dimension(960, 520));

        // Left gradient side
        JPanel left = new JPanel() {
            @Override
            protected void paintComponent(Graphics g2) {
                super.paintComponent(g2);
                Graphics2D gd = (Graphics2D) g2.create();
                GradientPaint gp = new GradientPaint(0, 0, Theme.PRIMARY_DARK, getWidth(), getHeight(), Theme.PRIMARY_COLOR);
                gd.setPaint(gp);
                gd.fillRect(0, 0, getWidth(), getHeight());
                gd.dispose();
            }
        };
        left.setPreferredSize(new Dimension(430, 0));
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBorder(new EmptyBorder(50, 40, 40, 40));

        JLabel kicker = new JLabel("ACADEXA");
        kicker.setFont(new Font("Segoe UI", Font.BOLD, 12));
        kicker.setForeground(new Color(0xE3C87D));
        kicker.setAlignmentX(Component.LEFT_ALIGNMENT);

        loginSideTitle = new JLabel("Student Portal");
        loginSideTitle.setFont(new Font("Segoe UI", Font.BOLD, 27));
        loginSideTitle.setForeground(Color.WHITE);
        loginSideTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginSideTitle.setBorder(new EmptyBorder(10, 0, 6, 0));

        JLabel sideSub = new JLabel(" ");
        sideSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sideSub.setForeground(new Color(0xBFE0CC));
        sideSub.setAlignmentX(Component.LEFT_ALIGNMENT);

        loginSidePoints = new JPanel();
        loginSidePoints.setLayout(new BoxLayout(loginSidePoints, BoxLayout.Y_AXIS));
        loginSidePoints.setOpaque(false);
        loginSidePoints.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginSidePoints.setBorder(new EmptyBorder(20, 0, 0, 0));

        left.add(kicker);
        left.add(loginSideTitle);
        left.add(sideSub);
        left.add(loginSidePoints);

        // Right form
        JPanel right = new JPanel(new GridBagLayout());
        right.setBackground(Color.WHITE);
        GridBagConstraints fg = new GridBagConstraints();
        fg.gridx = 0; fg.gridy = 0;
        fg.insets = new Insets(4, 0, 4, 0);
        fg.fill = GridBagConstraints.HORIZONTAL;
        fg.weightx = 1.0;

        loginTitle = new JLabel("Student Portal Login");
        loginTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        loginTitle.setForeground(Theme.PRIMARY_DARK);

        JLabel sub = new JLabel("Enter your credentials to access your portal.");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sub.setForeground(Theme.TEXT_SECONDARY);

        userIdField = new JTextField(20);
        userIdField.setFont(Theme.FONT_BODY);
        userIdField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)));

        passwordField = new JPasswordField(20);
        passwordField.setFont(Theme.FONT_BODY);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)));
        passwordField.addActionListener(e -> performLogin());

        JButton showPw = new JButton("Show");
        showPw.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        showPw.setFocusPainted(false);
        showPw.setCursor(new Cursor(Cursor.HAND_CURSOR));
        showPw.addActionListener(e -> {
            if (passwordField.getEchoChar() == (char) 0) {
                passwordField.setEchoChar('•');
                showPw.setText("Show");
            } else {
                passwordField.setEchoChar((char) 0);
                showPw.setText("Hide");
            }
        });

        JPanel pwRow = new JPanel(new BorderLayout(6, 0));
        pwRow.setBackground(Color.WHITE);
        pwRow.add(passwordField, BorderLayout.CENTER);
        pwRow.add(showPw, BorderLayout.EAST);

        loginMsg = new JLabel(" ");
        loginMsg.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        loginMsg.setForeground(Theme.DANGER_COLOR);

        JPanel btnRow = new JPanel(new GridLayout(1, 2, 12, 0));
        btnRow.setBackground(Color.WHITE);

        JButton loginBtn = new JButton("Login →");
        loginBtn.setFont(Theme.FONT_BUTTON);
        loginBtn.setBackground(Theme.PRIMARY_COLOR);
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setPreferredSize(new Dimension(200, 42));
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginBtn.addActionListener(e -> performLogin());

        JButton homeBtn = new JButton("← Back to Home");
        homeBtn.setFont(Theme.FONT_BUTTON);
        homeBtn.setBackground(new Color(0x8A97A3));
        homeBtn.setForeground(Color.WHITE);
        homeBtn.setFocusPainted(false);
        homeBtn.setBorderPainted(false);
        homeBtn.setPreferredSize(new Dimension(200, 42));
        homeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        homeBtn.addActionListener(e -> backToLanding());

        btnRow.add(loginBtn);
        btnRow.add(homeBtn);

        loginHint = new JLabel(" ");
        loginHint.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        loginHint.setForeground(new Color(0x3D6B4F));

        right.add(loginTitle, fg); fg.gridy++;
        right.add(sub, fg); fg.gridy++;
        fg.insets = new Insets(16, 0, 4, 0);
        right.add(fieldLabel("User ID"), fg); fg.gridy++;
        fg.insets = new Insets(2, 0, 4, 0);
        right.add(userIdField, fg); fg.gridy++;
        right.add(fieldLabel("Password"), fg); fg.gridy++;
        right.add(pwRow, fg); fg.gridy++;
        fg.insets = new Insets(4, 0, 4, 0);
        right.add(loginMsg, fg); fg.gridy++;
        fg.insets = new Insets(8, 0, 4, 0);
        right.add(btnRow, fg); fg.gridy++;
        fg.insets = new Insets(12, 0, 0, 0);
        right.add(loginHint, fg);

        shell.add(left, BorderLayout.WEST);
        shell.add(right, BorderLayout.CENTER);
        page.add(shell, g);

        return page;
    }

    private JLabel fieldLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 12));
        l.setForeground(Theme.TEXT_PRIMARY);
        return l;
    }

    // ================= PORTAL → LOGIN FLOW =================

    /**
     * Opens the role-specific login page (role is fixed, not re-selected).
     */
    private void openRoleLogin(String role) {
        selectedRole = role;
        String[] meta = null;
        for (String[] m : portalMeta) {
            if (m[0].equals(role)) { meta = m; break; }
        }

        loginSideTitle.setText(role + " Portal");
        loginTitle.setText(role + " Portal Login");

        loginSidePoints.removeAll();
        for (int i = 3; i < meta.length; i++) {
            JLabel p = new JLabel("✓  " + meta[i]);
            p.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            p.setForeground(new Color(0xD5EAD9));
            p.setAlignmentX(Component.LEFT_ALIGNMENT);
            p.setBorder(new EmptyBorder(0, 0, 10, 0));
            loginSidePoints.add(p);
        }
        loginSidePoints.revalidate();
        loginSidePoints.repaint();

        userIdField.setText("");
        passwordField.setText("");
        loginMsg.setText(" ");
        loginHint.setText("<html><b>Demo credentials:</b> " + role + " → <b>" + demoId(role) + "</b> / " + demoPass(role) + "</html>");

        rootLayout.show(rootPanel, "login");
        userIdField.requestFocusInWindow();
    }

    private String demoId(String role) {
        if (role.equals("Admin")) return "admin";
        if (role.equals("Teacher")) return "T001";
        return "2023001";
    }

    private String demoPass(String role) {
        if (role.equals("Admin")) return "admin123";
        if (role.equals("Teacher")) return "teacher123";
        return "student123";
    }

    private void backToLanding() {
        selectedRole = "";
        userIdField.setText("");
        passwordField.setText("");
        loginMsg.setText(" ");
        rootLayout.show(rootPanel, "landing");
    }

    // ================= AUTHENTICATION =================

    /**
     * Handles the login authentication.
     * OOP Concept: Exception Handling - try-catch with custom exception
     * OOP Concept: Polymorphism - Person reference holding different role objects
     */
    private void performLogin() {
        String userId = userIdField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (userId.isEmpty() || password.isEmpty()) {
            loginMsg.setForeground(Theme.DANGER_COLOR);
            loginMsg.setText("Please enter both User ID and Password.");
            return;
        }

        try {
            // May throw InvalidLoginException
            authenticatedPerson = authService.authenticate(userId, password, selectedRole);
            loginMsg.setForeground(Theme.SUCCESS_COLOR);
            loginMsg.setText("Login Successful! Opening Dashboard…");

            javax.swing.Timer successTimer = new javax.swing.Timer(650, e -> {
                dispose();
                SwingUtilities.invokeLater(() -> new MainDashboard(authenticatedPerson, selectedRole));
            });
            successTimer.setRepeats(false);
            successTimer.start();

        } catch (InvalidLoginException e) {
            loginMsg.setForeground(Theme.DANGER_COLOR);
            loginMsg.setText(e.getMessage());
            passwordField.setText("");
        } catch (Exception e) {
            loginMsg.setForeground(Theme.DANGER_COLOR);
            loginMsg.setText("An unexpected error occurred. Please try again.");
            e.printStackTrace();
        }
    }

    /**
     * Standalone test entry point.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginFrame::new);
    }
}
