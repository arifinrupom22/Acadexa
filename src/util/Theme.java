/*
 * Acadexa – Smart University Management System (ACADEXA)
 * Theme.java - Contains all visual theme constants and styling utilities
 * 
 * OOP Concept: Encapsulation - Constants are public static final
 * Access Modifiers: public (accessible everywhere)
 */

package util;

import java.awt.Color;
import java.awt.Font;
import java.awt.Dimension;
import javax.swing.BorderFactory;
import javax.swing.border.Border;

public class Theme {

    // ============ Color Palette ============
    // Acadexa inspired color scheme - Green and White theme
    public static final Color PRIMARY_COLOR = new Color(0, 102, 51);      // Deep Green (Acadexa theme)
    public static final Color PRIMARY_DARK = new Color(0, 70, 35);        // Darker Green
    public static final Color PRIMARY_DARKER = new Color(0, 51, 25);      // Deepest Green
    public static final Color PRIMARY_LIGHT = new Color(0, 153, 76);      // Lighter Green
    public static final Color SECONDARY_COLOR = new Color(255, 193, 7);   // Amber/Gold accent
    public static final Color ACCENT_COLOR = new Color(33, 150, 243);     // Blue accent
    public static final Color SUCCESS_COLOR = new Color(76, 175, 80);     // Green success
    public static final Color WARNING_COLOR = new Color(255, 152, 0);     // Orange warning
    public static final Color DANGER_COLOR = new Color(244, 67, 54);      // Red danger
    public static final Color INFO_COLOR = new Color(0, 188, 212);        // Cyan info

    // Background colors
    public static final Color BG_DARK = new Color(33, 33, 33);           // Dark sidebar
    public static final Color BG_DARKER = new Color(25, 25, 25);         // Darker sidebar
    public static final Color BG_LIGHT = new Color(245, 245, 245);       // Light main background
    public static final Color BG_WHITE = new Color(255, 255, 255);       // Pure white
    public static final Color BG_CARD = new Color(255, 255, 255);        // Card background
    public static final Color BG_HOVER = new Color(232, 245, 233);       // Light green hover

    // Text colors
    public static final Color TEXT_PRIMARY = new Color(33, 33, 33);      // Dark text
    public static final Color TEXT_SECONDARY = new Color(117, 117, 117); // Gray text
    public static final Color TEXT_WHITE = new Color(255, 255, 255);     // White text
    public static final Color TEXT_LIGHT = new Color(200, 200, 200);     // Light gray text
    public static final Color TEXT_GREEN = new Color(0, 102, 51);        // Green text

    // Border colors
    public static final Color BORDER_COLOR = new Color(224, 224, 224);   // Light border
    public static final Color BORDER_DARK = new Color(200, 200, 200);    // Darker border

    // ============ Fonts ============
    public static final Font FONT_TITLE = new Font("Segoe UI", Font.BOLD, 28);
    public static final Font FONT_SUBTITLE = new Font("Segoe UI", Font.PLAIN, 18);
    public static final Font FONT_HEADING = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font FONT_SECTION = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_SMALL = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_BUTTON = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font FONT_MENU = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_CARD_NUMBER = new Font("Segoe UI", Font.BOLD, 32);
    public static final Font FONT_CARD_LABEL = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_DASHBOARD_TITLE = new Font("Segoe UI", Font.BOLD, 24);

    // ============ Dimensions ============
    public static final int SIDEBAR_WIDTH = 250;
    public static final int HEADER_HEIGHT = 60;
    public static final int CARD_WIDTH = 200;
    public static final int CARD_HEIGHT = 130;
    public static final int BUTTON_WIDTH = 120;
    public static final int BUTTON_HEIGHT = 38;
    public static final int TEXT_FIELD_HEIGHT = 38;
    public static final int TABLE_ROW_HEIGHT = 36;

    // ============ Border Radius ============
    public static final int BORDER_RADIUS_SMALL = 5;
    public static final int BORDER_RADIUS_MEDIUM = 10;
    public static final int BORDER_RADIUS_LARGE = 15;
    public static final int BORDER_RADIUS_CARD = 12;

    // ============ Animation Durations (milliseconds) ============
    public static final int ANIM_FAST = 150;
    public static final int ANIM_NORMAL = 300;
    public static final int ANIM_SLOW = 500;

    // ============ Utility Methods ============

    /**
     * Creates a rounded border with the specified color and radius.
     */
    public static Border createRoundedBorder(Color color, int radius) {
        return BorderFactory.createLineBorder(color, 1, true);
    }

    /**
     * Creates a shadow-like border for cards.
     */
    public static Border createCardBorder() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
    }

    /**
     * Creates an empty border with padding.
     */
    public static Border createPadding(int top, int left, int bottom, int right) {
        return BorderFactory.createEmptyBorder(top, left, bottom, right);
    }

    /**
     * Returns a lighter version of the given color.
     */
    public static Color lighten(Color color, float factor) {
        int r = Math.min(255, (int)(color.getRed() + (255 - color.getRed()) * factor));
        int g = Math.min(255, (int)(color.getGreen() + (255 - color.getGreen()) * factor));
        int b = Math.min(255, (int)(color.getBlue() + (255 - color.getBlue()) * factor));
        return new Color(r, g, b, color.getAlpha());
    }

    /**
     * Returns a darker version of the given color.
     */
    public static Color darken(Color color, float factor) {
        int r = Math.max(0, (int)(color.getRed() * (1 - factor)));
        int g = Math.max(0, (int)(color.getGreen() * (1 - factor)));
        int b = Math.max(0, (int)(color.getBlue() * (1 - factor)));
        return new Color(r, g, b, color.getAlpha());
    }
}
