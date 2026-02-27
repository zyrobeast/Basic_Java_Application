package GUI.UI_Items;

import GUI.Constants;
import static GUI.Constants.mainFrame;
import javax.swing.JDialog;
import javax.swing.JTextPane;
import java.awt.Color;

import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;

/**
 * This class provides basic dialog boxes for a user convenience.
 *
 * @author Abhisek Singh
 */

public class Dialogs {
    /**
     * This closes the program after showing the reason for the error.
     *
     * @param cause Minimally detailed reason on why the error occurred.
     */
    public static void showErrorDialog(String cause) {
        JDialog errorD = createMessageModalDialog(cause, Color.red);
        errorD.setTitle("Error !!");
        errorD.setVisible(true);
        System.exit(0);
    }

    /**
     * @param message Text to be viewed to user.
     */
    public static JDialog createMessageModalDialog(String message, Color textColor) {
        JDialog dialog = new JDialog();
        dialog.setIconImage(Constants.icon);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setModalityType(java.awt.Dialog.ModalityType.APPLICATION_MODAL);
        dialog.setLayout(null);

        JTextPane textPane = new JTextPane();
        textPane.setForeground(textColor);
        textPane.setText(message);
        textPane.setBackground(null);
        textPane.setEditable(false);
        textPane.setBorder(null);
        textPane.setFocusable(false);
        // Centering the text for textPane.
        SimpleAttributeSet centerA = new SimpleAttributeSet();
        StyleConstants.setAlignment(centerA, StyleConstants.ALIGN_CENTER);
        StyledDocument documentStyle = textPane.getStyledDocument();
        documentStyle.setParagraphAttributes(0, documentStyle.getLength(), centerA, false);

        dialog.add(textPane);
        textPane.setBounds(20, 10, textPane.getPreferredSize().width, textPane.getPreferredSize().height);
        dialog.pack(); // Needs to be called to get Border Measurements
        dialog.setSize(textPane.getWidth() + 40 + dialog.getInsets().right + dialog.getInsets().left, textPane.getHeight() + 15 + dialog.getInsets().top + dialog.getInsets().bottom);

        dialog.setResizable(false);
        dialog.setLocation(mainFrame.getX() + ((mainFrame.getWidth() - dialog.getWidth()) >> 1), mainFrame.getY() + ((mainFrame.getHeight() - dialog.getHeight()) >> 1));

        return dialog;
    }
}
