package view;

import javax.swing.JPanel;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.LayoutManager;

public class Gradient extends JPanel {

    public Gradient(LayoutManager layout) {
        super(layout);
    }

    @Override
    protected void paintComponent(Graphics g) {
        if (!UIStyle.USE_GRADIENT) {
            g.setColor(UIStyle.BACKGROUND);
            g.fillRect(0, 0, getWidth(), getHeight());
            return;
        }
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setPaint(new GradientPaint(0, 0, UIStyle.BACKGROUND_TOP, 0, getHeight(), UIStyle.BACKGROUND));
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.dispose();
    }
}