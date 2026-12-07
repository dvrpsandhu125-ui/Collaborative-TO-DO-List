package view;

import javax.swing.BorderFactory;
import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.JColorChooser;
import javax.swing.text.JTextComponent;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;

/**
 * Here is a shared app UI file. Every screen can use these names instead of individually choosing colours.
 */

public final class UIStyle {

    public static final Color BACKGROUND = new Color(0xB0E3F5);
    public static final Color BACKGROUND_TOP = new Color(0xE3F5FC);
    public static final Color SURFACE = new Color(0xFFFFFF);
    public static final Color FIELD_BACKGROUND = new Color(0xFFFFFF);
    public static final Color FIELD_BORDER = new Color(0xADBEC4);
    public static final int FIELD_PADDING = 6;

    public static final boolean USE_GRADIENT = true;

    private UIStyle() {
    }

    public static void styleTextField(JTextField field) {
        styleTextBox(field);
    }

    public static void applyTo(Component component) {
        applyTo(component, false);
    }

    private static void applyTo(Component component, boolean onSurface) {
        if (component instanceof JColorChooser) {
            styleColorChooser((Container) component);
            return;
        }
        if (component instanceof JScrollPane) {
            onSurface = true;
            ((JScrollPane) component).getViewport().setBackground(SURFACE);
        }
        if (component instanceof JPanel) {
            JPanel panel = (JPanel) component;
            if (onSurface && isRow(panel)) {
                panel.setOpaque(true);
                panel.setBackground(SURFACE);
                panel.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 6, 0, BACKGROUND),
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(FIELD_BORDER, 1),
                                BorderFactory.createEmptyBorder(8, 8, 8, 8))));
                panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, panel.getPreferredSize().height));
            } else if (onSurface) {
                panel.setOpaque(true);
                panel.setBackground(SURFACE);
            } else if (USE_GRADIENT) {
                panel.setOpaque(false);
            } else {
                panel.setBackground(BACKGROUND);
            }
        } else if (component instanceof JTextComponent) {
            styleTextBox((JTextComponent) component);
        } else if (component instanceof JList) {
            component.setBackground(SURFACE);
        }
        if (component instanceof Container) {
            for (Component child : ((Container) component).getComponents()) {
                applyTo(child, onSurface);
            }
        }
    }

    private static void styleColorChooser(Container container) {
        container.setBackground(SURFACE);
        for (Component child : container.getComponents()) {
            if (child instanceof Container && ((Container) child).getComponentCount() > 0) {
                styleColorChooser((Container) child);
            }
        }
    }

    /** True if the panel is one item inside a list (its parent is the content of a scroll area). */
    private static boolean isRow(JPanel panel) {
        Container parent = panel.getParent();
        return parent != null && parent.getParent() instanceof JViewport
                && ((JViewport) parent.getParent()).getView() == parent;
    }

    private static void styleTextBox(JTextComponent field) {
        field.setBackground(FIELD_BACKGROUND);
        Border line = BorderFactory.createLineBorder(FIELD_BORDER, 1);
        Border inside = BorderFactory.createEmptyBorder(FIELD_PADDING, FIELD_PADDING, FIELD_PADDING, FIELD_PADDING);
        field.setBorder(BorderFactory.createCompoundBorder(line, inside));
    }
}
