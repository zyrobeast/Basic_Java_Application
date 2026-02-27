package Utility;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * This Class helps to check Time and Date of the Underlying System.
 *
 * @author Abhisek Singh
 */

public class DateTime {
   /** Stores the year. */
    public static int YEAR;
   /** Stores the month. */
    public static int MONTH;
   /** Stores the day. */
    public static int DAY;

    /**
     * Updates the date of the System.<br>
     *
     * After the Call, Year's value is stored in {@code DateTime.YEAR},<br>
     * Month's value is stored in {@code DateTime.MONTH} and<br>
     * Day's value is stored in {@code DateTime.DAY}.
     */
    public static void setDate() {
        LocalDate dt = LocalDate.now();
        YEAR = dt.getYear();
        MONTH = dt.getMonthValue();
        DAY = dt.getDayOfMonth();
    }

   /** Stores the hour in 24 Hour format. */
    public static int HOUR;
   /** Store the minutes. */
    public static int MINUTES;

    /**
     * Updates the time of the System.<br>
     *
     * After the call, Hour's value is stored in {@code DateTime.HOUR} and<br>
     * Minute's value is stored in {@code DateTime.MINUTES}.
     */
    public static void setTime() {
        LocalTime time = LocalTime.now();
        HOUR = time.getHour();
        MINUTES = time.getMinute();
    }
}
