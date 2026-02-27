package IO.CharacterIO;


import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import static GUI.UI_Items.Dialogs.showErrorDialog;

/**
 * This class implements basic character based Output operations.
 *
 * @author Abhisek Singh
 * @see Reader
 */

public class Writer {

   /** private  BufferedWriter to write to files. */
    private static BufferedWriter writer;
   /** Current file which is being written. */
    private static String outputFile;

    /**
     * @param fileName File to be written.
     */
    public static void createWriter(String fileName) {
        if (writer != null) {
            showErrorDialog("Already Writing to\n" + outputFile);
        }

        try {
            writer = new BufferedWriter(new FileWriter(fileName));
            outputFile = fileName;
        } catch (IOException ioe) {
            showErrorDialog("Cannot find file\n" + fileName);
        }
    }

    /**
     * @param line Content to be written to the destination file in a new line.
     */
    public static void writeLine(String line) {
        try {
            writer.write(line);
            writer.newLine();
        } catch (IOException e) {
            showErrorDialog("Some error ocurred while writing\n" + outputFile);
        }
    }

    /**
     * Releases the resources of the Writer.
     */
    public static void closeWriter() {
        if(writer == null){
            showErrorDialog("No file set to write");
        }

        try {
            writer.close();
            writer = null;
        } catch (IOException e) {
            showErrorDialog("Some error ocurred while closing the writer to\n" + outputFile);
        }
    }
}
