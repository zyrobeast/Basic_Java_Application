package GUI;

import javax.swing.JFrame;
import static GUI.Constants.mainFrame;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

/**
 * Creates the GUI for the program.
 *
 * @author Abhisek Singh
 */

public class MainGUI {
    public static void createGUI() {
        try {
            if (System.getProperty("os.name").toLowerCase().startsWith("windows")) {
                UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
            } else {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            }
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | UnsupportedLookAndFeelException e) {
        }

        mainFrame = new JFrame("Stock Management 2.1");
        mainFrame.setUndecorated(false);
        mainFrame.setIconImage(GUI.Constants.icon);
        mainFrame.setSize(200, 200);
        mainFrame.setResizable(false);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setVisible(true);
    }
}
