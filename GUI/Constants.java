package GUI;

import javax.swing.JFrame;

import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.RenderingHints;
import java.awt.BasicStroke;
import java.awt.image.BufferedImage;
import java.awt.geom.AffineTransform;

/**
 * This class contains all the constants which are needed repeatedly during a program.
 *
 * @author Abhisek Singh
 */

public final class Constants {
    /**
     * No Objects can be formed of this class.
     */
    private Constants(){
    }

    /**
     * Sets the Icon Image for the Program.
     */
    public static void setIconImage() {
        icon = new BufferedImage(170, 170, BufferedImage.TYPE_INT_ARGB);
        Graphics g = icon.getGraphics();
        Graphics2D g2d = (Graphics2D) g;

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(12));
        g2d.drawOval(15, 15, 140, 140);
        g2d.setColor(Color.red);
        g2d.setFont(new Font("Algerian", Font.BOLD, 120));
        g2d.setStroke(new BasicStroke(2));
        AffineTransform at = new AffineTransform();
        at.setToTranslation(100.0, 100.0);
        at.rotate(-Math.PI / 6.0);
        g2d.setTransform(at);
        g2d.drawString("AS", -90, 20);

        g2d.dispose();
        g.dispose();
    }

    public static BufferedImage icon;
    
    public static JFrame mainFrame;
    
    public static final Color labelGreen = new Color(87, 200, 40);
}
