package Utility;

import java.io.File;
import java.io.IOException;
import static GUI.UI_Items.Dialogs.showErrorDialog;

/**
 * This Class provides all methods related to File Management.
 *
 * @author Abhisek Singh
 */

public class FileSystem {
    /**
     * @param name Name of the file to check.
     * @return Returns {@code true} if a file with given name can exists.
     */
    public static boolean canFileExist(String name) {
        try {
            File file = new File(name);
            file.createNewFile();
            file.delete();
        } catch (IOException e) {
            return false;
        }

        return true;
    }

    /**
     * Checks if the given file can exist and then creates the file.
     *
     * @param fileName Name of the file or directory to create.
     * @param isDirectory {@code true} if a directory is to be created else {@code false}.
     */
    public static void createFile(String fileName, boolean isDirectory) {
        if(!canFileExist(fileName)) {
            showErrorDialog("Could not be create file\n" + fileName);
        }

        try {
            if (isDirectory) {
                new File(fileName).mkdirs();
            } else {
                new File(fileName).createNewFile();
            }
        } catch (IOException e) {
            if(isDirectory) {
                showErrorDialog("Some Error occurred while creating the directory\n" + fileName);
            } else {
                showErrorDialog("Some Error occurred while creating the file\n" + fileName);
            }
        }
    }

    /**
     * @param folder The folder to check for files.
     * @return Array of files in the specified folder.
     */
    public static File[] getFiles(String folder) {
        return new File(folder).listFiles();
    }

    /**
     * @param folder The folder to check.
     * @return Number of files in the specified folder.
     */
    public static int countFiles(String folder) {
        return getFiles(folder).length;
    }

    /**
     * @param fileName File or folder to delete.
     */
    public static void deleteFile(String fileName) {
        File file = new File(fileName);
        if (file.isDirectory()) {
            File[] files = getFiles(fileName);
            for (File f : files) {
                if (f.isDirectory()) {
                    deleteFile(fileName + "//" + f.getName());
                } else {
                    f.delete();
                }
            }
        }

        file.delete();
    }

    /**
     * Hides or shows the file.
     *
     * @param fullFileName Full path to the file.
     * @param hidden {@code true} to hide the file.
     */
    public static void setHidden(String fullFileName, boolean hidden) {
        char c = '+';
        if (!hidden) {
            c = '-';
        }
        try {
            Process p = Runtime.getRuntime().exec("attrib " + c + "H " + fullFileName);
            p.waitFor();
        } catch (IOException | InterruptedException e) {
        }
    }
}
