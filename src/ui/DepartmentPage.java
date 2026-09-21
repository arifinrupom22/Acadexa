/*
 * Acadexa – Smart University Management System (ACADEXA)
 * DepartmentPage.java - Public academic department detail page
 *
 * Renders the full Acadexa-style department page: breadcrumb, header banner
 * with stats, sub-navigation (Overview, Head's Message, Leadership, Faculty,
 * Study Leave, Staff, Research, Labs, Events, News), and all content sections
 * pulled from the DepartmentDetail model.
 *
 * OOP Concepts:
 * - Object Reference: Holds a DepartmentDetail object and the parent frame
 * - ArrayList Collections: Faculty / staff / leave lists are ArrayLists
 * - GUI: Java Swing with custom painted banner and animated scrolling
 */

package ui;

import model.DepartmentDetail;
import model.TeacherProfile;
import util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class DepartmentPage {

    private final LoginFrame frame;      // Parent frame (for navigation)
    private final DepartmentDetail dept; // Department data (object reference)

    private JScrollPane scroll;
    private JPanel content;
    private final java.util.Map<String, JComponent> sections = new java.util.LinkedHashMap<>();

    /**
     * Constructor receives the parent frame and the department object.
     * OOP Concept: Object Reference Passing - the same department object
     * is rendered here and shared with the rest of the application.
     */
    public DepartmentPage(LoginFrame frame, DepartmentDetail dept) {
        this.frame = frame;
        this.dept = dept;
    }

    /** Builds the full page inside a scrollable container. */
    public JScrollPane build() {
        content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(Color.WHITE);

        content.add(buildBanner());

        // Build every section first so the sub-navigation can reference them
        sections.put("overview", buildOverviewSection());
        sections.put("head", buildHeadMessageSection());
        sections.put("leadership", buildLeadershipSection());
        sections.put("faculty", buildMembersSection("Our Team", "Faculty Members",
                dept.getFaculty().size() + " members", dept.getFaculty(), true));

        if (!dept.getStudyLeave().isEmpty()) {
            sections.put("leave", buildMembersSection("Our Team", "Faculty Members on Study Leave",
                    dept.getStudyLeave().size() + " members", dept.getStudyLeave(), false));
        }
        if (!dept.getStaff().isEmpty()) {
            sections.put("staff", buildStaffSection());
        }
        sections.put("research", buildResearchSection());
        sections.put("labs", buildLabsSection());
        sections.put("events", buildEventsSection());
        sections.put("news", buildNewsSection());

        content.add(buildSubNav());
        for (JComponent s : sections.values()) {
            content.add(s);
        }
        content.add(buildFooterStrip());

        scroll = new JScrollPane(content);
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
                // Decorative buildings silhouette
                g2d.setColor(new Color(0, 51, 25, 120));
                g2d.fillRect(60, getHeight() - 140, 200, 140);
                g2d.fillRect(340, getHeight() - 190, 260, 190);
                g2d.fillRect(700, getHeight() - 160, 180, 160);
                g2d.fillRect(980, getHeight() - 120, 160, 120);
                g2d.setColor(new Color(227, 200, 125, 140));
                g2d.fillRect(90, getHeight() - 120, 14, 14);
                g2d.fillRect(380, getHeight() - 170, 14, 14);
                g2d.fillRect(430, getHeight() - 170, 14, 14);
                g2d.dispose();
            }
        };
        banner.setLayout(new BoxLayout(banner, BoxLayout.Y_AXIS));
        banner.setBorder(new EmptyBorder(40, 70, 40, 70));

        // Breadcrumb: Home > Departments > Department
        JPanel crumb = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        crumb.setOpaque(false);
        crumb.setAlignmentX(Component.LEFT_ALIGNMENT);
        crumb.add(crumbLink("Home", () -> frame.showLandingAndScroll("HOME")));
        crumb.add(new JLabel("›"));
        crumb.add(crumbLink("Departments", () -> frame.showLandingAndScroll("DEPARTMENTS")));
        crumb.add(new JLabel("›"));
        JLabel cur = new JLabel(dept.getName());
        cur.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cur.setForeground(new Color(0xBFE0CC));
        crumb.add(cur);
        banner.add(crumb);
        banner.add(Box.createVerticalStrut(16));

        JLabel badge = new JLabel("ACADEXA ACADEMIC DEPARTMENT");
        badge.setOpaque(true);
        badge.setBackground(Theme.SECONDARY_COLOR);
        badge.setForeground(Theme.PRIMARY_DARK);
        badge.setFont(new Font("Segoe UI", Font.BOLD, 11));
        badge.setBorder(new EmptyBorder(5, 14, 5, 14));
        badge.setAlignmentX(Component.LEFT_ALIGNMENT);
        banner.add(badge);
        banner.add(Box.createVerticalStrut(12));

        JLabel title = new JLabel(dept.getName());
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        banner.add(title);
        banner.add(Box.createVerticalStrut(8));

        JLabel tag = new JLabel("<html><div style='width:860px;color:#D5E6DA'>" + dept.getTagline() + "</div></html>");
        tag.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tag.setAlignmentX(Component.LEFT_ALIGNMENT);
        banner.add(tag);
        banner.add(Box.createVerticalStrut(20));

        // Stats chips
        JPanel chips = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        chips.setOpaque(false);
        chips.setAlignmentX(Component.LEFT_ALIGNMENT);
        chips.add(statChip(dept.getFaculty().size() + " Faculty Members"));
        chips.add(statChip(dept.getStaff().size() + " Academic Staff"));
        chips.add(statChip(dept.getLabs().length + " Lab Facilities"));
        chips.add(statChip(dept.getPublications().length + " Publications"));
        banner.add(chips);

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

    private JLabel statChip(String text) {
        JLabel l = new JLabel(text);
        l.setOpaque(true);
        l.setBackground(new Color(255, 255, 255, 235));
        l.setForeground(Theme.PRIMARY_DARK);
        l.setFont(new Font("Segoe UI", Font.BOLD, 12));
        l.setBorder(new EmptyBorder(8, 16, 8, 16));
        return l;
    }

    // ---------- Sub navigation (scrolls to each section) ----------

    private JPanel buildSubNav() {
        JPanel nav = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 0));
        nav.setBackground(Theme.PRIMARY_DARK);
        nav.setBorder(new EmptyBorder(0, 20, 0, 20));

        String[][] items = {
            {"overview", "Overview"}, {"head", "Head's Message"}, {"leadership", "Leadership"},
            {"faculty", "Faculty"}, {"leave", "Study Leave"}, {"staff", "Staff"},
            {"research", "Research"}, {"labs", "Labs"}, {"events", "Events"}, {"news", "News"}
        };
        for (String[] it : items) {
            if (!sections.containsKey(it[0])) {
                continue;
            }
            JButton b = new JButton(it[1]);
            b.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            b.setForeground(new Color(0xD7E7DC));
            b.setBackground(Theme.PRIMARY_DARK);
            b.setFocusPainted(false);
            b.setBorderPainted(false);
            b.setContentAreaFilled(false);
            b.setCursor(new Cursor(Cursor.HAND_CURSOR));
            b.setBorder(new EmptyBorder(13, 13, 13, 13));
            final String key = it[0];
            b.addActionListener(e -> scrollTo(key));
            b.addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) {
                    b.setForeground(Color.WHITE);
                    b.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 2, 0, Theme.SECONDARY_COLOR),
                        new EmptyBorder(13, 13, 11, 13)));
                }
                @Override public void mouseExited(MouseEvent e) {
                    b.setForeground(new Color(0xD7E7DC));
                    b.setBorder(new EmptyBorder(13, 13, 13, 13));
                }
            });
            nav.add(b);
        }
        return nav;
    }

    private void scrollTo(String key) {
        JComponent target = sections.get(key);
        if (target != null) {
            PublicPageKit.animateScroll(scroll, target);
        }
    }

    // ---------- Overview ----------

    private JPanel buildOverviewSection() {
        JPanel sec = PublicPageKit.sectionShell();
        JPanel h = PublicPageKit.sectionHeader("Overview", "Department Overview");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(26));

        JLabel para = PublicPageKit.wrap(dept.getOverview(), 860);
        para.setMaximumSize(new Dimension(880, 400));
        para.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(para);
        return sec;
    }

    // ---------- Head's Message ----------

    private JPanel buildHeadMessageSection() {
        JPanel sec = PublicPageKit.sectionShellSoft();
        JPanel h = PublicPageKit.sectionHeader("Leadership", "Message from the Head");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(26));

        JPanel quote = new JPanel();
        quote.setLayout(new BoxLayout(quote, BoxLayout.Y_AXIS));
        quote.setBackground(Color.WHITE);
        quote.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(24, 28, 24, 28)));
        quote.setMaximumSize(new Dimension(880, 560));
        quote.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel q = new JLabel("<html><div style='width:800px'><i>“" + dept.getHeadMessage() + "”</i></div></html>");
        q.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        q.setForeground(Theme.TEXT_SECONDARY);
        q.setAlignmentX(Component.LEFT_ALIGNMENT);
        quote.add(q);
        quote.add(Box.createVerticalStrut(14));
        JLabel sign = new JLabel("— " + dept.getHead().getName() + ", Assistant Professor and Head");
        sign.setFont(new Font("Segoe UI", Font.BOLD, 13));
        sign.setForeground(Theme.PRIMARY_DARK);
        sign.setAlignmentX(Component.LEFT_ALIGNMENT);
        quote.add(sign);

        sec.add(quote);
        return sec;
    }

    // ---------- Leadership (Head of the Department) ----------

    private JPanel buildLeadershipSection() {
        JPanel sec = PublicPageKit.sectionShell();
        JPanel h = PublicPageKit.sectionHeader("Leadership", "Head of the Department");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(26));

        TeacherProfile head = dept.getHead();
        JPanel card = new JPanel(new BorderLayout(24, 0));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(24, 26, 24, 26)));
        card.setMaximumSize(new Dimension(760, 200));
        card.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(PublicPageKit.avatar(head.getName(), 110), BorderLayout.WEST);

        JPanel txt = new JPanel();
        txt.setLayout(new BoxLayout(txt, BoxLayout.Y_AXIS));
        txt.setOpaque(false);
        JLabel nm = new JLabel(head.getName());
        nm.setFont(new Font("Segoe UI", Font.BOLD, 20));
        nm.setForeground(Theme.PRIMARY_DARK);
        JLabel des = new JLabel("Assistant Professor · & Head");
        des.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        des.setForeground(new Color(0xB8860B));
        des.setBorder(new EmptyBorder(4, 0, 8, 0));
        JLabel mail = new JLabel("✉️ " + (head.getEmail() == null ? "" : head.getEmail()));
        mail.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        mail.setForeground(Theme.TEXT_SECONDARY);
        txt.add(nm);
        txt.add(des);
        txt.add(mail);
        if (head.getPhone() != null && !head.getPhone().isEmpty()) {
            JLabel ph = new JLabel("📞 " + head.getPhone());
            ph.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            ph.setForeground(Theme.TEXT_SECONDARY);
            txt.add(ph);
        }
        JButton view = PublicPageKit.pill("View Profile", Theme.PRIMARY_COLOR, Color.WHITE);
        view.setAlignmentX(Component.LEFT_ALIGNMENT);
        view.setBorder(new EmptyBorder(10, 24, 10, 24));
        view.addActionListener(e -> frame.openTeacherProfilePage(head.getId()));
        txt.add(Box.createVerticalStrut(12));
        txt.add(view);

        card.add(txt, BorderLayout.CENTER);
        sec.add(card);
        return sec;
    }

    // ---------- Faculty / Study Leave members grid ----------

    private JPanel buildMembersSection(String eyebrow, String title, String count, java.util.List<TeacherProfile> members, boolean soft) {
        JPanel sec = soft ? PublicPageKit.sectionShellSoft() : PublicPageKit.sectionShell();
        JPanel h = PublicPageKit.sectionHeader(eyebrow, title + " · " + count);
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(26));

        int cols = 4;
        int rows = (int) Math.ceil(members.size() / (double) cols);
        JPanel grid = new JPanel(new GridLayout(rows, cols, 16, 16));
        grid.setOpaque(false);
        grid.setMaximumSize(new Dimension(1100, rows * 270));
        grid.setAlignmentX(Component.CENTER_ALIGNMENT);
        for (TeacherProfile m : members) {
            grid.add(PublicPageKit.memberCard(m, p -> frame.openTeacherProfilePage(p.getId())));
        }
        sec.add(grid);
        return sec;
    }

    // ---------- Academic staff ----------

    private JPanel buildStaffSection() {
        JPanel sec = PublicPageKit.sectionShellSoft();
        JPanel h = PublicPageKit.sectionHeader("Our Team", "Academic Staff · " + dept.getStaff().size() + " members");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(26));

        int cols = 3;
        int rows = (int) Math.ceil(dept.getStaff().size() / (double) cols);
        JPanel grid = new JPanel(new GridLayout(rows, cols, 16, 16));
        grid.setOpaque(false);
        grid.setMaximumSize(new Dimension(1100, rows * 260));
        grid.setAlignmentX(Component.CENTER_ALIGNMENT);
        for (TeacherProfile s : dept.getStaff()) {
            grid.add(PublicPageKit.memberCard(s, p -> frame.openTeacherProfilePage(p.getId())));
        }
        sec.add(grid);
        return sec;
    }

    // ---------- Research publications ----------

    private JPanel buildResearchSection() {
        JPanel sec = PublicPageKit.sectionShell();
        JPanel h = PublicPageKit.sectionHeader("Research", "Research Publications · Latest publications");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(26));

        String[][] pubs = dept.getPublications();
        for (int i = 0; i < pubs.length; i++) {
            JPanel row = new JPanel(new BorderLayout(14, 0));
            row.setBackground(Color.WHITE);
            row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
                new EmptyBorder(14, 18, 14, 18)));
            row.setMaximumSize(new Dimension(880, 140));
            row.setAlignmentX(Component.CENTER_ALIGNMENT);

            JPanel txt = new JPanel();
            txt.setLayout(new BoxLayout(txt, BoxLayout.Y_AXIS));
            txt.setOpaque(false);
            JLabel t = new JLabel("<html><body style='width:640px'><b>" + pubs[i][0] + "</b></body></html>");
            t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            t.setForeground(Theme.TEXT_PRIMARY);
            JLabel a = new JLabel("<html><body style='width:640px;color:#757575'>" + pubs[i][1] + "</body></html>");
            a.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            txt.add(t);
            txt.add(Box.createVerticalStrut(4));
            txt.add(a);
            row.add(txt, BorderLayout.CENTER);

            JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
            right.setOpaque(false);
            JLabel yr = new JLabel(pubs[i][2]);
            yr.setOpaque(true);
            yr.setBackground(Theme.BG_HOVER);
            yr.setForeground(Theme.PRIMARY_COLOR);
            yr.setFont(new Font("Segoe UI", Font.BOLD, 11));
            yr.setBorder(new EmptyBorder(4, 12, 4, 12));
            right.add(yr);
            row.add(right, BorderLayout.EAST);

            sec.add(row);
            if (i < pubs.length - 1) {
                sec.add(Box.createVerticalStrut(10));
            }
        }
        return sec;
    }

    // ---------- Lab facilities ----------

    private JPanel buildLabsSection() {
        JPanel sec = PublicPageKit.sectionShellSoft();
        JPanel h = PublicPageKit.sectionHeader("Facilities", "Lab Facilities · " + dept.getLabs().length + " facilities");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(26));

        int cols = 2;
        int rows = (int) Math.ceil(dept.getLabs().length / (double) cols);
        JPanel grid = new JPanel(new GridLayout(rows, cols, 18, 18));
        grid.setOpaque(false);
        grid.setMaximumSize(new Dimension(1100, rows * 150));
        grid.setAlignmentX(Component.CENTER_ALIGNMENT);

        String[][] labs = dept.getLabs();
        for (String[] lab : labs) {
            JPanel card = new JPanel();
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
                new EmptyBorder(16, 18, 16, 18)));
            card.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel nm = new JLabel("🔬 " + lab[0]);
            nm.setFont(new Font("Segoe UI", Font.BOLD, 13));
            nm.setForeground(Theme.PRIMARY_DARK);
            nm.setAlignmentX(Component.LEFT_ALIGNMENT);
            JLabel ds = new JLabel("<html><div style='width:430px;color:#616161'>" + lab[1] + "</div></html>");
            ds.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            ds.setAlignmentX(Component.LEFT_ALIGNMENT);
            ds.setBorder(new EmptyBorder(8, 0, 0, 0));
            card.add(nm);
            card.add(ds);
            grid.add(card);
        }
        sec.add(grid);
        return sec;
    }

    // ---------- Events ----------

    private JPanel buildEventsSection() {
        JPanel sec = PublicPageKit.sectionShell();
        JPanel h = PublicPageKit.sectionHeader("Mark Your Calendar", "Upcoming Events");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(26));

        String[][] events = {
            {"AUG", "15", "Acadexa Tech Fest 2026", "9:00 AM – 6:00 PM · Central Auditorium", "REGISTRATION OPEN"},
            {"SEP", "05", "Career Development Workshop", "2:30 PM – 5:00 PM · Seminar Hall", "REGISTRATION OPEN"},
            {"SEP", "18", "Textile Innovation Seminar", "11:00 AM – 1:00 PM · TEX Auditorium", "REGISTRATION OPEN"},
            {"OCT", "02", "Inter-Department Programming Contest", "10:00 AM – 4:00 PM · Computer Lab", "SEATS FULL"},
            {"OCT", "20", "Research and Project Exhibition", "10:00 AM – 5:00 PM · Main Gallery", "REGISTRATION OPEN"}
        };
        for (String[] ev : events) {
            sec.add(simpleEventRow(ev[0], ev[1], ev[2], ev[3], ev[4]));
            sec.add(Box.createVerticalStrut(10));
        }
        return sec;
    }

    private JPanel simpleEventRow(String month, String day, String title, String meta, String status) {
        JPanel row = new JPanel(new BorderLayout(14, 0));
        row.setBackground(Color.WHITE);
        row.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(12, 14, 12, 14)));
        row.setMaximumSize(new Dimension(880, 78));
        row.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel cal = new JPanel();
        cal.setLayout(new BoxLayout(cal, BoxLayout.Y_AXIS));
        cal.setBackground(Theme.PRIMARY_COLOR);
        cal.setPreferredSize(new Dimension(56, 56));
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
        me.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        me.setForeground(Theme.TEXT_SECONDARY);
        txt.add(t);
        txt.add(me);

        boolean full = status.contains("FULL");
        JLabel st = new JLabel(status);
        st.setOpaque(true);
        st.setFont(new Font("Segoe UI", Font.BOLD, 9));
        st.setForeground(full ? Theme.DANGER_COLOR : Theme.PRIMARY_LIGHT);
        st.setBackground(full ? new Color(0xFDE9E8) : new Color(0xE3F2EA));
        st.setBorder(new EmptyBorder(4, 12, 4, 12));

        row.add(cal, BorderLayout.WEST);
        row.add(txt, BorderLayout.CENTER);
        row.add(st, BorderLayout.EAST);
        return row;
    }

    // ---------- News ----------

    private JPanel buildNewsSection() {
        JPanel sec = PublicPageKit.sectionShellSoft();
        JPanel h = PublicPageKit.sectionHeader("Stay Informed", "Department News");
        h.setAlignmentX(Component.CENTER_ALIGNMENT);
        sec.add(h);
        sec.add(Box.createVerticalStrut(26));

        String[][] notices = {
            {"29", "Jul", "IMPORTANT · NEW", "Mid-term Examination Schedule Published",
             "The mid-term examination for all departments will begin next month. Students must collect their admit cards before the exam."},
            {"26", "Jul", "NEW", "OOP Lab Class Rescheduled for CSE-23",
             "The Object-Oriented Programming lab has been moved to Sunday 2:00 PM in Room 301 (Computer Lab)."},
            {"21", "Jul", "IMPORTANT", "Semester Registration Fee Deadline",
             "All students are requested to complete semester registration fee payments before the deadline."}
        };
        for (String[] n : notices) {
            sec.add(simpleNoticeRow(n[0], n[1], n[2], n[3], n[4]));
            sec.add(Box.createVerticalStrut(12));
        }
        return sec;
    }

    private JPanel simpleNoticeRow(String day, String month, String tags, String title, String desc) {
        JPanel row = new JPanel(new BorderLayout(16, 0));
        row.setBackground(Color.WHITE);
        row.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(15, 18, 15, 18)));
        row.setMaximumSize(new Dimension(880, 110));
        row.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel dateBox = new JPanel();
        dateBox.setLayout(new BoxLayout(dateBox, BoxLayout.Y_AXIS));
        dateBox.setBackground(Theme.BG_LIGHT);
        dateBox.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        JLabel dd = new JLabel(day);
        dd.setFont(new Font("Segoe UI", Font.BOLD, 20));
        dd.setForeground(Theme.PRIMARY_DARK);
        dd.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel mm = new JLabel(month.toUpperCase());
        mm.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        mm.setForeground(Theme.TEXT_SECONDARY);
        mm.setAlignmentX(Component.CENTER_ALIGNMENT);
        dateBox.add(dd);
        dateBox.add(mm);
        row.add(dateBox, BorderLayout.WEST);

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setOpaque(false);
        JLabel tg = new JLabel(tags);
        tg.setFont(new Font("Segoe UI", Font.BOLD, 10));
        tg.setForeground(Theme.PRIMARY_COLOR);
        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.BOLD, 14));
        t.setForeground(Theme.TEXT_PRIMARY);
        JLabel ds = new JLabel("<html><body style='width:600px;color:#616161'>" + desc + "</body></html>");
        ds.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        body.add(tg);
        body.add(t);
        body.add(Box.createVerticalStrut(4));
        body.add(ds);
        row.add(body, BorderLayout.CENTER);
        return row;
    }

    // ---------- Footer strip ----------

    private JPanel buildFooterStrip() {
        JPanel strip = new JPanel();
        strip.setBackground(Theme.PRIMARY_DARK);
        strip.setBorder(new EmptyBorder(26, 70, 26, 70));
        strip.setLayout(new BoxLayout(strip, BoxLayout.Y_AXIS));

        JPanel row = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        row.setOpaque(false);
        JButton back = PublicPageKit.pill("← Back to Home", Theme.SECONDARY_COLOR, Theme.PRIMARY_DARK);
        back.setBorder(new EmptyBorder(10, 26, 10, 26));
        back.addActionListener(e -> frame.showLandingAndScroll("HOME"));
        JButton depts = PublicPageKit.pill("All Departments", Theme.PRIMARY_DARK, Color.WHITE);
        depts.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0xBFE0CC), 1, true),
            new EmptyBorder(10, 26, 10, 26)));
        depts.addActionListener(e -> frame.showLandingAndScroll("DEPARTMENTS"));
        row.add(back);
        row.add(depts);
        strip.add(row);
        return strip;
    }
}
