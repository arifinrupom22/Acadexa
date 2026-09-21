/*
 * Acadexa – Smart University Management System (ACADEXA)
 * TeacherProfilePage.java - Public faculty profile detail page
 *
 * Renders the full Acadexa-style teacher profile: header banner with avatar,
 * biography, education, experience, research interests, supervisions,
 * projects, memberships, awards, publications and contact information.
 *
 * OOP Concepts:
 * - Object Reference: Holds a TeacherProfile object passed by reference
 * - Encapsulation: All data accessed through getters
 * - GUI: Java Swing with custom painted header and smooth scrolling
 */

package ui;

import model.TeacherProfile;
import util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TeacherProfilePage {

    private final LoginFrame frame;        // Parent frame (for navigation)
    private final TeacherProfile profile;  // Profile data (object reference)

    /**
     * Constructor receives the parent frame and the TeacherProfile object.
     * OOP Concept: Object Reference Passing - the same profile object is
     * shared between the department page and this profile page.
     */
    public TeacherProfilePage(LoginFrame frame, TeacherProfile profile) {
        this.frame = frame;
        this.profile = profile;
    }

    /** Builds the full profile page inside a scrollable container. */
    public JScrollPane build() {
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(Color.WHITE);

        content.add(buildBanner());

        if (profile.getBiography() != null && !profile.getBiography().isEmpty()) {
            content.add(section("About", "Biography", profile.getBiography()));
        }
        if (profile.getEducation() != null) {
            content.add(tableSectionSoft("Academic Background", "Education", 
                new String[]{"Degree", "Major", "Institute", "Country", "Year"}, profile.getEducation()));
        }
        if (profile.getExperience() != null) {
            content.add(tableSection("Career Journey", "Experience",
                new String[]{"Title", "Organization", "Location", "From", "To"}, profile.getExperience()));
        }
        if (profile.getInterests() != null) {
            content.add(interestsSection());
        }
        if (profile.getSupervisions() != null) {
            content.add(tableSectionSoft("Mentorship", "Research Supervisions",
                new String[]{"Level", "Title", "Student", "Research Area", "Status"}, profile.getSupervisions()));
        }
        if (profile.getProjects() != null) {
            content.add(tableSection("Innovation", "Research Projects",
                new String[]{"Project", "Subject", "Source of Fund", "From", "To", "Status", "Collaboration"}, profile.getProjects()));
        }
        if (profile.getMemberships() != null) {
            content.add(tableSectionSoft("Affiliations", "Memberships",
                new String[]{"Name", "Type", "From", "Expires"}, profile.getMemberships()));
        }
        if (profile.getAwards() != null) {
            content.add(tableSection("Recognition", "Awards & Scholarships",
                new String[]{"Type", "Title", "Year", "Country", "Description"}, profile.getAwards()));
        }
        if (profile.getPublications() != null) {
            content.add(publicationsSection());
        }

        content.add(buildContactSection());
        content.add(buildFooterStrip());

        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getVerticalScrollBar().setPreferredSize(new Dimension(10, 0));
        return scroll;
    }

    // ---------- Header banner ----------

    private JPanel buildBanner() {
        JPanel banner = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, Theme.PRIMARY_COLOR, getWidth(), getHeight(), Theme.PRIMARY_DARKER);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                g2d.setColor(new Color(0, 51, 25, 120));
                g2d.fillRect(60, getHeight() - 130, 200, 130);
                g2d.fillRect(380, getHeight() - 180, 240, 180);
                g2d.fillRect(760, getHeight() - 150, 180, 150);
                g2d.setColor(new Color(227, 200, 125, 140));
                g2d.fillRect(420, getHeight() - 160, 14, 14);
                g2d.fillRect(470, getHeight() - 160, 14, 14);
                g2d.dispose();
            }
        };
        banner.setLayout(new BoxLayout(banner, BoxLayout.Y_AXIS));
        banner.setBorder(new EmptyBorder(36, 70, 36, 70));

        // Breadcrumb
        JPanel crumb = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        crumb.setOpaque(false);
        crumb.setAlignmentX(Component.LEFT_ALIGNMENT);
        crumb.add(crumbLink("Home", () -> frame.showLandingAndScroll("HOME")));
        crumb.add(new JLabel("›"));
        crumb.add(crumbLink("Departments", () -> frame.showLandingAndScroll("DEPARTMENTS")));
        crumb.add(new JLabel("›"));
        crumb.add(crumbLink(profile.getDepartment(), () -> frame.openDepartmentPage(profile.getDepartmentKey())));
        crumb.add(new JLabel("›"));
        JLabel cur = new JLabel("Profile");
        cur.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cur.setForeground(new Color(0xBFE0CC));
        crumb.add(cur);
        banner.add(crumb);
        banner.add(Box.createVerticalStrut(20));

        // Avatar + name
        JPanel head = new JPanel(new BorderLayout(24, 0));
        head.setOpaque(false);
        head.setAlignmentX(Component.LEFT_ALIGNMENT);
        head.setMaximumSize(new Dimension(900, 140));
        head.add(PublicPageKit.avatar(profile.getName(), 116), BorderLayout.WEST);

        JPanel txt = new JPanel();
        txt.setLayout(new BoxLayout(txt, BoxLayout.Y_AXIS));
        txt.setOpaque(false);
        JLabel nm = new JLabel(profile.getName());
        nm.setFont(new Font("Segoe UI", Font.BOLD, 26));
        nm.setForeground(Color.WHITE);
        JLabel des = new JLabel(profile.getDesignation());
        des.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        des.setForeground(new Color(0xE3C87D));
        des.setBorder(new EmptyBorder(4, 0, 6, 0));
        JLabel dept = new JLabel("Department of " + profile.getDepartment());
        dept.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        dept.setForeground(new Color(0xCFE9D8));
        txt.add(nm);
        txt.add(des);
        txt.add(dept);

        // Contact chips
        JPanel chips = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        chips.setOpaque(false);
        chips.setBorder(new EmptyBorder(14, 0, 0, 0));
        if (profile.getEmail() != null && !profile.getEmail().isEmpty()) {
            chips.add(contactChip("✉️ " + profile.getEmail()));
        }
        if (profile.getPhone() != null && !profile.getPhone().isEmpty()) {
            chips.add(contactChip("📞 " + profile.getPhone()));
        }
        if (profile.getWorkstation() != null && !profile.getWorkstation().isEmpty()) {
            chips.add(contactChip("🪑 " + profile.getWorkstation()));
        }
        if (profile.getJoiningDate() != null && !profile.getJoiningDate().isEmpty()) {
            chips.add(contactChip("📅 Joining: " + profile.getJoiningDate()));
        }
        if (chips.getComponentCount() > 0) {
            txt.add(chips);
        }
        head.add(txt, BorderLayout.CENTER);

        banner.add(head);
        return banner;
    }

    private JLabel crumbLink(String text, Runnable action) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.BOLD, 12));
        l.setForeground(new Color(0xE3C87D));
        l.setCursor(new Cursor(Cursor.HAND_CURSOR));
        l.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { l.setForeground(Color.WHITE); }
            @Override public void mouseExited(MouseEvent e) { l.setForeground(new Color(0xE3C87D)); }
            @Override public void mouseClicked(MouseEvent e) { action.run(); }
        });
        return l;
    }

    private JLabel contactChip(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        l.setForeground(Color.WHITE);
        l.setOpaque(true);
        l.setBackground(new Color(255, 255, 255, 40));
        l.setBorder(new EmptyBorder(6, 12, 6, 12));
        return l;
    }

    // ---------- Section helpers ----------

    private JPanel section(String eyebrow, String title, String paragraph) {
        JPanel sec = PublicPageKit.sectionShell();
        JPanel h = PublicPageKit.sectionHeader(eyebrow, title);
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(24));
        JLabel para = PublicPageKit.wrap(paragraph, 840);
        para.setMaximumSize(new Dimension(880, 400));
        para.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(para);
        return sec;
    }

    private JPanel tableSection(String eyebrow, String title, String[] headers, String[][] rows) {
        return tableSection(eyebrow, title, headers, rows, false);
    }

    private JPanel tableSectionSoft(String eyebrow, String title, String[] headers, String[][] rows) {
        return tableSection(eyebrow, title, headers, rows, true);
    }

    private JPanel tableSection(String eyebrow, String title, String[] headers, String[][] rows, boolean soft) {
        JPanel sec = soft ? PublicPageKit.sectionShellSoft() : PublicPageKit.sectionShell();
        JPanel h = PublicPageKit.sectionHeader(eyebrow, title);
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(24));
        JPanel table = PublicPageKit.tableBlock(headers, rows);
        table.setMaximumSize(new Dimension(920, (rows.length + 1) * 150));
        sec.add(table);
        return sec;
    }

    // ---------- Research Interests (subject cards) ----------

    private JPanel interestsSection() {
        JPanel sec = PublicPageKit.sectionShell();
        JPanel h = PublicPageKit.sectionHeader("Research Areas", "Research Interests");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(24));

        String[][] rows = profile.getInterests();
        for (int i = 0; i < rows.length; i++) {
            JPanel card = new JPanel();
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
                new EmptyBorder(16, 20, 16, 20)));
            card.setMaximumSize(new Dimension(880, 260));
            card.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel t = new JLabel("🔬 " + rows[i][0]);
            t.setFont(new Font("Segoe UI", Font.BOLD, 14));
            t.setForeground(Theme.PRIMARY_DARK);
            t.setAlignmentX(Component.LEFT_ALIGNMENT);
            card.add(t);
            card.add(Box.createVerticalStrut(6));

            if (rows[i].length > 1 && !rows[i][1].isEmpty()) {
                JLabel d = new JLabel("<html><div style='width:800px;color:#616161'>" + rows[i][1] + "</div></html>");
                d.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                d.setAlignmentX(Component.LEFT_ALIGNMENT);
                card.add(d);
            }
            if (rows[i].length > 2 && !rows[i][2].isEmpty() && !rows[i][2].equalsIgnoreCase(rows[i][1])) {
                JLabel g = new JLabel("<html><div style='width:800px;color:#0a9d58'><b>Goal:</b> " + rows[i][2] + "</div></html>");
                g.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                g.setAlignmentX(Component.LEFT_ALIGNMENT);
                g.setBorder(new EmptyBorder(6, 0, 0, 0));
                card.add(g);
            }
            sec.add(card);
            if (i < rows.length - 1) {
                sec.add(Box.createVerticalStrut(12));
            }
        }
        return sec;
    }

    // ---------- Publications ----------

    private JPanel publicationsSection() {
        JPanel sec = PublicPageKit.sectionShellSoft();
        JPanel h = PublicPageKit.sectionHeader("Scholarship", "Publications");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(24));

        String[][] rows = profile.getPublications();
        for (int i = 0; i < rows.length; i++) {
            JPanel row = new JPanel(new BorderLayout(14, 0));
            row.setBackground(Color.WHITE);
            row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
                new EmptyBorder(12, 16, 12, 16)));
            row.setMaximumSize(new Dimension(880, 110));
            row.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel type = new JLabel(rows[i][0]);
            type.setOpaque(true);
            type.setFont(new Font("Segoe UI", Font.BOLD, 9));
            type.setForeground(Theme.PRIMARY_COLOR);
            type.setBackground(Theme.BG_HOVER);
            type.setBorder(new EmptyBorder(4, 12, 4, 12));
            type.setPreferredSize(new Dimension(150, 24));
            row.add(type, BorderLayout.WEST);

            JLabel t = new JLabel("<html><body style='width:620px'>" + rows[i][1] + "</body></html>");
            t.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            t.setForeground(Theme.TEXT_PRIMARY);
            row.add(t, BorderLayout.CENTER);

            sec.add(row);
            if (i < rows.length - 1) {
                sec.add(Box.createVerticalStrut(10));
            }
        }
        return sec;
    }

    // ---------- Contact information ----------

    private JPanel buildContactSection() {
        JPanel sec = PublicPageKit.sectionShell();
        JPanel h = PublicPageKit.sectionHeader("Reach Out", "Contact & Professional Information");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(24));

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(20, 26, 20, 26)));
        card.setMaximumSize(new Dimension(700, 260));
        card.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(PublicPageKit.infoRow("Department", profile.getDepartment()));
        card.add(PublicPageKit.infoRow("Designation", profile.getDesignation()));
        card.add(PublicPageKit.infoRow("Email", profile.getEmail()));
        card.add(PublicPageKit.infoRow("Mobile", profile.getPhone()));
        card.add(PublicPageKit.infoRow("Workstation", profile.getWorkstation()));
        card.add(PublicPageKit.infoRow("Joining Date", profile.getJoiningDate()));

        sec.add(card);
        return sec;
    }

    // ---------- Footer strip ----------

    private JPanel buildFooterStrip() {
        JPanel strip = new JPanel();
        strip.setBackground(Theme.PRIMARY_DARK);
        strip.setBorder(new EmptyBorder(26, 70, 26, 70));
        strip.setLayout(new BoxLayout(strip, BoxLayout.Y_AXIS));

        JPanel row = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        row.setOpaque(false);
        JButton back = PublicPageKit.pill("← Back to Department", Theme.SECONDARY_COLOR, Theme.PRIMARY_DARK);
        back.setBorder(new EmptyBorder(10, 26, 10, 26));
        back.addActionListener(e -> frame.openDepartmentPage(profile.getDepartmentKey()));
        JButton home = PublicPageKit.pill("Back to Home", Theme.PRIMARY_DARK, Color.WHITE);
        home.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0xBFE0CC), 1, true),
            new EmptyBorder(10, 26, 10, 26)));
        home.addActionListener(e -> frame.showLandingAndScroll("HOME"));
        row.add(back);
        row.add(home);
        strip.add(row);
        return strip;
    }
}
