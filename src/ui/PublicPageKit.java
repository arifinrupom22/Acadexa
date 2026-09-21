/*
 * Acadexa – Smart University Management System (ACADEXA)
 * PublicPageKit.java - Shared building blocks for the public website pages
 * (department pages and teacher profile pages)
 *
 * These helpers keep the public pages consistent with the landing page
 * design and avoid duplicating code across the new page builders.
 */

package ui;

import model.TeacherProfile;
import util.Theme;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.function.Consumer;

public final class PublicPageKit {

    private PublicPageKit() {
    }

    /** A white vertical section panel with standard padding. */
    public static JPanel sectionShell() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(Color.WHITE);
        p.setBorder(new EmptyBorder(46, 70, 46, 70));
        return p;
    }

    /** A light-gray vertical section panel (alternating background). */
    public static JPanel sectionShellSoft() {
        JPanel p = sectionShell();
        p.setBackground(Theme.BG_LIGHT);
        return p;
    }

    /** Section heading with eyebrow text, title and an amber underline. */
    public static JPanel sectionHeader(String eyebrow, String title) {
        JPanel head = new JPanel();
        head.setLayout(new BoxLayout(head, BoxLayout.Y_AXIS));
        head.setOpaque(false);
        head.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel e = new JLabel(eyebrow.toUpperCase());
        e.setFont(new Font("Segoe UI", Font.BOLD, 11));
        e.setForeground(Theme.PRIMARY_LIGHT);
        e.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.BOLD, 24));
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

    /** A paragraph label that wraps inside an HTML container. */
    public static JLabel wrap(String text, int width) {
        JLabel l = new JLabel("<html><body style='width:" + width + "px'>" + text + "</body></html>");
        l.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l.setForeground(Theme.TEXT_SECONDARY);
        return l;
    }

    /** A rounded pill button (outline or filled). */
    public static JButton pill(String text, Color bg, Color fg) {
        JButton b = new JButton(text);
        b.setFont(Theme.FONT_BUTTON);
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) {
                b.setBackground(bg == null ? Theme.BG_HOVER : Theme.darken(bg, 0.08f));
            }
            @Override public void mouseExited(MouseEvent e) {
                b.setBackground(bg);
            }
        });
        return b;
    }

    /** A white card with a rounded border (fixed maximum width). */
    public static JPanel card() {
        JPanel c = new JPanel();
        c.setLayout(new BoxLayout(c, BoxLayout.Y_AXIS));
        c.setBackground(Color.WHITE);
        c.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER_COLOR, 1, true),
            new EmptyBorder(18, 18, 18, 18)));
        c.setAlignmentX(Component.CENTER_ALIGNMENT);
        return c;
    }

    /** Circular initials avatar painted on a green gradient. */
    public static JPanel avatar(String name, int size) {
        // Skip honorific tokens (Dr., Engr., Mst., Md., Ms., Mr.) for nicer initials.
        // Mst comes before Ms so the longer token matches first.
        String clean = name.replaceAll("(?i)\\b(Dr|Engr|Mst|Md|Ms|Mr)\\.?", " ").trim()
                .replaceAll("\\s+", " ");
        String initials = "";
        String[] parts = clean.split(" ");
        for (String p : parts) {
            if (!p.isEmpty() && Character.isLetter(p.charAt(0))) {
                initials += Character.toUpperCase(p.charAt(0));
            }
            if (initials.length() >= 2) break;
        }
        if (initials.isEmpty()) initials = "N";
        final String ini = initials;

        JPanel a = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, Theme.PRIMARY_COLOR, getWidth(), getHeight(), Theme.PRIMARY_DARK);
                g2d.setPaint(gp);
                g2d.fillOval(0, 0, getWidth() - 1, getHeight() - 1);
                g2d.setColor(new Color(227, 200, 125));
                g2d.setFont(new Font("Segoe UI", Font.BOLD, size / 3));
                FontMetrics fm = g2d.getFontMetrics();
                g2d.drawString(ini, (getWidth() - fm.stringWidth(ini)) / 2,
                        (getHeight() + fm.getAscent() - fm.getDescent()) / 2);
                g2d.dispose();
            }
        };
        a.setPreferredSize(new Dimension(size, size));
        a.setMaximumSize(new Dimension(size, size));
        return a;
    }

    /** One label/value row used in the contact information card. */
    public static JPanel infoRow(String label, String value) {
        JPanel row = new JPanel(new BorderLayout(16, 0));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(760, 34));
        JLabel l = new JLabel(label);
        l.setFont(new Font("Segoe UI", Font.BOLD, 13));
        l.setForeground(Theme.PRIMARY_DARK);
        l.setPreferredSize(new Dimension(150, 26));
        JLabel v = new JLabel(value == null || value.isEmpty() ? "—" : value);
        v.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        v.setForeground(Theme.TEXT_SECONDARY);
        row.add(l, BorderLayout.WEST);
        row.add(v, BorderLayout.CENTER);
        return row;
    }

    /**
     * Builds a bordered table-like block with a header row.
     * header: column names; rows: data rows (same column count).
     */
    public static JPanel tableBlock(String[] header, String[][] rows) {
        int cols = header.length;
        int totalRows = rows.length + 1;
        JPanel table = new JPanel(new GridLayout(totalRows, cols, 8, 8));
        table.setOpaque(false);
        // Generous height cap: wrapped HTML text can make rows taller than 34px
        table.setMaximumSize(new Dimension(920, totalRows * 150));
        table.setAlignmentX(Component.CENTER_ALIGNMENT);

        for (int c = 0; c < cols; c++) {
            JLabel h = new JLabel("<html><b>" + header[c] + "</b></html>");
            h.setFont(new Font("Segoe UI", Font.BOLD, 12));
            h.setForeground(Color.WHITE);
            h.setOpaque(true);
            h.setBackground(Theme.PRIMARY_COLOR);
            h.setBorder(new EmptyBorder(7, 10, 7, 10));
            table.add(h);
        }
        for (int r = 0; r < rows.length; r++) {
            String[] row = rows[r];
            for (int c = 0; c < cols; c++) {
                String txt = (c < row.length ? row[c] : "");
                JLabel cell = new JLabel("<html>" + txt + "</html>");
                cell.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                cell.setForeground(Theme.TEXT_PRIMARY);
                cell.setBackground((r % 2 == 0) ? Theme.BG_LIGHT : Color.WHITE);
                cell.setOpaque(true);
                cell.setBorder(new EmptyBorder(6, 10, 6, 10));
                table.add(cell);
            }
        }
        return table;
    }

    /**
     * A faculty/staff member card: avatar, name, designation, email, and a
     * "View Profile" button. The onView callback opens the profile page.
     */
    public static JPanel memberCard(TeacherProfile p, Consumer<TeacherProfile> onView) {
        JPanel card = card();

        JPanel avatarWrap = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        avatarWrap.setOpaque(false);
        avatarWrap.add(avatar(p.getName(), 64));
        card.add(avatarWrap);
        card.add(Box.createVerticalStrut(10));

        JLabel name = new JLabel("<html><div style='width:170px;text-align:center'>" + p.getName() + "</div></html>");
        name.setFont(new Font("Segoe UI", Font.BOLD, 13));
        name.setForeground(Theme.PRIMARY_DARK);
        name.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(name);
        card.add(Box.createVerticalStrut(3));

        JLabel desig = new JLabel("<html><div style='width:180px;text-align:center'>" + p.getDesignation() + "</div></html>");
        desig.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        desig.setForeground(new Color(0xB8860B));
        desig.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(desig);
        card.add(Box.createVerticalStrut(5));

        if (p.getEmail() != null && !p.getEmail().isEmpty()) {
            JLabel mail = new JLabel("<html><div style='width:190px;text-align:center;color:#757575'>" + p.getEmail() + "</div></html>");
            mail.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            mail.setAlignmentX(Component.CENTER_ALIGNMENT);
            card.add(mail);
            card.add(Box.createVerticalStrut(10));
        } else {
            card.add(Box.createVerticalStrut(10));
        }

        JButton view = pill("View Profile", Color.WHITE, Theme.PRIMARY_COLOR);
        view.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.PRIMARY_COLOR, 1, true),
            new EmptyBorder(8, 20, 8, 20)));
        view.setAlignmentX(Component.CENTER_ALIGNMENT);
        view.addActionListener(e -> onView.accept(p));
        card.add(view);
        return card;
    }

    /**
     * Smoothly scrolls a JScrollPane so the target component becomes visible.
     * Uses a javax.swing.Timer with an ease-out curve (non-blocking animation).
     */
    public static void animateScroll(JScrollPane scroll, JComponent target) {
        JScrollBar bar = scroll.getVerticalScrollBar();
        int from = bar.getValue();
        final int[] targetValue = {-1};
        final long start = System.currentTimeMillis();
        Timer t = new Timer(16, null);
        t.addActionListener(e -> {
            if (targetValue[0] < 0) {
                Rectangle r = SwingUtilities.convertRectangle(
                    target, new Rectangle(0, 0, target.getWidth(), target.getHeight()),
                    scroll.getViewport().getView());
                targetValue[0] = Math.max(0, r.y - 12);
            }
            double p = Math.min(1.0, (System.currentTimeMillis() - start) / 380.0);
            double eased = 1 - Math.pow(1 - p, 3); // ease-out cubic
            bar.setValue((int) (from + (targetValue[0] - from) * eased));
            if (p >= 1.0) {
                t.stop();
            }
        });
        t.start();
    }
}
