package IO.CharacterIO;

import java.io.FileInputStream;
import java.io.BufferedInputStream;
import java.io.IOException;
import static GUI.UI_Items.Dialogs.showErrorDialog;

/**
 * This class implements basic character based Input operations.
 *
 * @author Abhisek Singh
 * @see Writer
 */
public class Reader {

    /** private BufferedInputStream to read files. */
    private static BufferedInputStream reader;
    /** Current file which is being read. */
    private static String inputFile;

    /**
     * @param fileName Relative path to the file.
     * @see #nextInt()
     * @see #nextLong()
     * @see #nextDouble()
     * @see #next()
     * @see #nextLine()
     * @see #closeReader()
     */
    public static void createReader(String fileName) {
        if (reader != null) {
            showErrorDialog("Already reading from\n" + inputFile);
        }

        try {
            reader = new BufferedInputStream(new FileInputStream(fileName), 1 << 16);
            inputFile = fileName;
            read();
        } catch (IOException ioe) {
            showErrorDialog("Cannot find file\n" + fileName);
        }
    }

    /** To store next byte in buffer for Operations. */
    private static int c;
    /** To store if a integer type data is negative or not. */
    private static boolean neg;

    /**
     * @return The next Integer data from the input data
     */
    public static int nextInt() {
        int temp = 0;
        skipSpace();

        neg = (c == '-');
        if (neg) {
            read();
        }

        do {
            if (!isDigit()) {
                showErrorDialog("Invalid Integer in\n" + inputFile);
            }

            temp = temp * 10 + c - '0';
            read();
        } while (!(c == '\n' || c == ' ' || c == '\r') && (c != -1));

        return neg ? -temp : temp;
    }

    /**
     * @return The next Long data in the input data
     */
    public static long nextLong() {
        long temp = 0;
        skipSpace();

        neg = (c == '-');
        if (neg) {
            read();
        }

        do {
            if (!isDigit()) {
                showErrorDialog("Invalid Long in\n" + inputFile);
            }

            temp = temp * 10L + c - '0';
            read();
        } while (!(c == '\n' || c == ' ' || c == '\r') && (c != -1));

        return neg ? -temp : temp;
    }

    /**
     * @return The next Double data in the input stream.
     */
    public static double nextDouble() {
        double temp = 0.0d;
        skipSpace();

        neg = (c == '-');
        if (neg) {
            read();
        }

        if (c != '.') {
            do {
                if (!isDigit()) {
                    showErrorDialog("Invalid Double in\n" + inputFile);
                }

                temp = temp * 10.0d + c - '0';
                read();
            } while (c != '.' && !(c == '\n' || c == ' ' || c == '\r') && (c != -1));
        }

        if (c == '.') {
            double div = 1.0d;
            read();

            do {
                if (!isDigit()) {
                    showErrorDialog("Invalid Double in\n" + inputFile);
                }

                temp = temp * 10.0d + c - '0';
                div *= 10.0d;
                read();
            } while (!(c == '\n' || c == ' ' || c == '\r') && (c != -1));

            temp /= div;
        }

        return neg ? -temp : temp;
    }

    /**
     * Checks if a byte is number or not.
     */
    private static boolean isDigit() {
        return (c >= '0' && c <= '9');
    }

    /** StringBuilder to store the String. */
    private static StringBuilder sb = new StringBuilder();

    /**
     * @return The next line in the input Data.
     */
    public static String nextLine() {
        skipSpace();
        sb.setLength(0);

        while (c != -1) {
            if (c == '\n' || c == '\r') {
                break;
            }

            sb.append((char) c);
            read();
        }

        if (sb.length() == 0) {
            showErrorDialog("No String found in\n" + inputFile);
        }

        return sb.toString();
    }

    /**
     * @return The next word in the input Data.
     */
    public static String next() {
        skipSpace();
        sb.setLength(0);

        while (c != -1) {
            if (c == ' ' || c == '\n' || c == '\r') {
                break;
            }

            sb.append((char) c);
            read();
        }

        if (sb.length() == 0) {
            showErrorDialog("No String found in\n" + inputFile);
        }

        return sb.toString();
    }

    /**
     * Skips any prevailing space or new line before reading data.
     */
    private static void skipSpace() {
        while ((c == '\n' || c == ' ' || c == '\r') && (c != -1)) {
            read();
        }
    }

    /**
     * Skips a line from the input stream
     */
    public static void skipLine() {
        do {
            read();
        } while (c != '\n' && c != -1 && c != '\r');

        skipSpace();
    }

    /**
     * Reads the next byte from the input data and stores it in {@link c}
     */
    private static void read() {
        try {
            c = reader.read();
        } catch (IOException ioe) {
            showErrorDialog("Some error ocurred while reading from\n" + inputFile);
        }
    }

    /**
     * Releases the resources of the reader.
     */
    public static void closeReader() {
        if (reader == null) {
            showErrorDialog("No File set to read.");
        }

        try {
            reader.close();
            reader = null;
            sb.setLength(0);
        } catch (IOException ioe) {
            showErrorDialog("Some error ocurred while closing the reader from\n" + inputFile);
        }
    }
}
