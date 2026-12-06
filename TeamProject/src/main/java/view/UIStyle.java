package view;

import javax.swing.BorderFactory;
import javax.swing.JTextField;
import javax.swing.border.Border;
import java.awt.Color;

/**
 * Here is a shared app UI file. Every screen can use these names instead of individually choosing colours.
 */

public final class UIStyle {

    public static final Color BACKGROUND_TOP = new Color(0xE3F5FC);
    public static final Color BACKGROUND_BOTTOM = new Color(0xB0E3F5);

    public static final Color FIELD_BACKGROUND = new Color(0xFFFFFF);
    public static final Color FIELD_BORDER = new Color(0xADBEC4);

    public static final int FIELD_PADDING = 6;

    private UIStyle() {
    }

    /** A text box's light grey-blue stroke. */
    public static void styleTextField(JTextField field) {
        field.setBackground(FIELD_BACKGROUND);
        Border line = BorderFactory.createLineBorder(FIELD_BORDER, 1);
        Border inside = BorderFactory.createEmptyBorder(
                FIELD_PADDING, FIELD_PADDING, FIELD_PADDING, FIELD_PADDING);
        field.setBorder(BorderFactory.createCompoundBorder(line, inside));
    }
}
