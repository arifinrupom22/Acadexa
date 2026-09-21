/*
 * Acadexa – Smart University Management System (ACADEXA)
 * AnimationUtil.java - Utility class for smooth Swing animations
 * 
 * OOP Concept: Encapsulation - Methods for animation management
 * Uses javax.swing.Timer for non-blocking animations
 */

package util;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.Timer;

public class AnimationUtil {

    /**
     * Animates a component's background color transition.
     * 
     * @param component The component to animate
     * @param fromColor Starting color
     * @param toColor   Target color
     * @param duration  Animation duration in milliseconds
     */
    public static void animateBackground(final JComponent component, 
                                          final Color fromColor, 
                                          final Color toColor, 
                                          int duration) {
        final int steps = 20;
        final int delay = duration / steps;

        final float[] r = {fromColor.getRed()};
        final float[] g = {fromColor.getGreen()};
        final float[] b = {fromColor.getBlue()};
        final float dr = (toColor.getRed() - fromColor.getRed()) / (float) steps;
        final float dg = (toColor.getGreen() - fromColor.getGreen()) / (float) steps;
        final float db = (toColor.getBlue() - fromColor.getBlue()) / (float) steps;

        Timer timer = new Timer(delay, null);
        timer.addActionListener(new ActionListener() {
            int step = 0;

            @Override
            public void actionPerformed(ActionEvent e) {
                if (step >= steps) {
                    component.setBackground(toColor);
                    timer.stop();
                    return;
                }
                r[0] += dr;
                g[0] += dg;
                b[0] += db;
                component.setBackground(new Color(
                    Math.min(255, Math.max(0, (int) r[0])),
                    Math.min(255, Math.max(0, (int) g[0])),
                    Math.min(255, Math.max(0, (int) b[0]))
                ));
                step++;
            }
        });
        timer.start();
    }

    /**
     * Animates fade-in of a component by changing its opacity.
     * Note: Works best with custom painted components that support alpha.
     * 
     * @param component The component to fade in
     * @param duration  Animation duration in milliseconds
     */
    public static void fadeIn(final JComponent component, int duration) {
        component.setVisible(true);
        final int steps = 20;
        final int delay = duration / steps;

        Timer timer = new Timer(delay, null);
        timer.addActionListener(new ActionListener() {
            float alpha = 0;
            int step = 0;

            @Override
            public void actionPerformed(ActionEvent e) {
                if (step >= steps) {
                    component.setVisible(true);
                    timer.stop();
                    return;
                }
                alpha = Math.min(1.0f, alpha + 0.05f);
                component.repaint();
                step++;
            }
        });
        timer.start();
    }

    /**
     * Animated number counting for dashboard cards.
     * Counts from 0 to the target number.
     * 
     * @param label    The JLabel to display the number
     * @param target   Target number to count to
     * @param duration Animation duration in milliseconds
     */
    public static void animateNumberCount(final JLabel label, final int target, int duration) {
        final int steps = Math.min(target, 30);
        final int delay = duration / steps;
        final int increment = Math.max(1, target / steps);

        Timer timer = new Timer(delay, null);
        timer.addActionListener(new ActionListener() {
            int current = 0;

            @Override
            public void actionPerformed(ActionEvent e) {
                current += increment;
                if (current >= target) {
                    label.setText(String.valueOf(target));
                    timer.stop();
                    return;
                }
                label.setText(String.valueOf(current));
            }
        });
        timer.start();
    }

    /**
     * Slides a component from one position to another.
     * 
     * @param component  The component to move
     * @param startX     Starting X position
     * @param startY     Starting Y position
     * @param endX       Target X position
     * @param endY       Target Y position
     * @param duration   Animation duration in milliseconds
     */
    public static void slideComponent(final JComponent component,
                                       final int startX, final int startY,
                                       final int endX, final int endY,
                                       int duration) {
        final int steps = 20;
        final int delay = duration / steps;
        final float dx = (endX - startX) / (float) steps;
        final float dy = (endY - startY) / (float) steps;

        Timer timer = new Timer(delay, null);
        timer.addActionListener(new ActionListener() {
            int step = 0;
            float currentX = startX;
            float currentY = startY;

            @Override
            public void actionPerformed(ActionEvent e) {
                if (step >= steps) {
                    component.setLocation(endX, endY);
                    timer.stop();
                    return;
                }
                currentX += dx;
                currentY += dy;
                component.setLocation((int) currentX, (int) currentY);
                step++;
            }
        });
        timer.start();
    }

    /**
     * Animates a component's height for expand/collapse effects.
     * 
     * @param component The component to resize
     * @param targetHeight Target height
     * @param duration  Animation duration in milliseconds
     */
    public static void animateHeight(final JComponent component, 
                                      final int targetHeight, 
                                      int duration) {
        final int startHeight = component.getHeight();
        final int steps = 15;
        final int delay = duration / steps;
        final float dh = (targetHeight - startHeight) / (float) steps;

        Timer timer = new Timer(delay, null);
        timer.addActionListener(new ActionListener() {
            int step = 0;
            float currentHeight = startHeight;

            @Override
            public void actionPerformed(ActionEvent e) {
                if (step >= steps) {
                    component.setSize(component.getWidth(), targetHeight);
                    component.revalidate();
                    timer.stop();
                    return;
                }
                currentHeight += dh;
                component.setSize(component.getWidth(), (int) currentHeight);
                component.revalidate();
                step++;
            }
        });
        timer.start();
    }

    /**
     * Creates a hover scale effect by changing component size temporarily.
     * 
     * @param component The component to apply hover effect
     * @param scale     Scale factor (e.g., 1.05 for 5% increase)
     */
    public static void applyHoverEffect(final JComponent component, final float scale) {
        final int originalWidth = component.getWidth();
        final int originalHeight = component.getHeight();
        final int scaledWidth = (int) (originalWidth * scale);
        final int scaledHeight = (int) (originalHeight * scale);
        final int steps = 5;
        final int delay = 10;

        component.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Timer timer = new Timer(delay, null);
                timer.addActionListener(new ActionListener() {
                    int step = 0;
                    int currentWidth = originalWidth;
                    int currentHeight = originalHeight;
                    final float dw = (scaledWidth - originalWidth) / (float) steps;
                    final float dh = (scaledHeight - originalHeight) / (float) steps;

                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (step >= steps) {
                            component.setSize(scaledWidth, scaledHeight);
                            timer.stop();
                            return;
                        }
                        currentWidth += dw;
                        currentHeight += dh;
                        component.setSize((int) currentWidth, (int) currentHeight);
                        step++;
                    }
                });
                timer.start();
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                Timer timer = new Timer(delay, null);
                timer.addActionListener(new ActionListener() {
                    int step = 0;
                    int currentWidth = scaledWidth;
                    int currentHeight = scaledHeight;
                    final float dw = (originalWidth - scaledWidth) / (float) steps;
                    final float dh = (originalHeight - scaledHeight) / (float) steps;

                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (step >= steps) {
                            component.setSize(originalWidth, originalHeight);
                            timer.stop();
                            return;
                        }
                        currentWidth += dw;
                        currentHeight += dh;
                        component.setSize((int) currentWidth, (int) currentHeight);
                        step++;
                    }
                });
                timer.start();
            }
        });
    }

    /**
     * Pulsing animation for attention-grabbing effects.
     * 
     * @param component The component to pulse
     * @param duration  Duration of one pulse cycle
     */
    public static void pulseAnimation(final JComponent component, int duration) {
        final int steps = 10;
        final int delay = duration / (steps * 2);

        Timer timer = new Timer(delay, null);
        timer.addActionListener(new ActionListener() {
            int step = 0;
            boolean growing = true;

            @Override
            public void actionPerformed(ActionEvent e) {
                if (step >= steps * 2) {
                    timer.stop();
                    return;
                }
                if (growing) {
                    component.setSize(
                        component.getWidth() + 1,
                        component.getHeight() + 1
                    );
                } else {
                    component.setSize(
                        component.getWidth() - 1,
                        component.getHeight() - 1
                    );
                }
                step++;
                if (step == steps) {
                    growing = false;
                }
            }
        });
        timer.start();
    }
}
