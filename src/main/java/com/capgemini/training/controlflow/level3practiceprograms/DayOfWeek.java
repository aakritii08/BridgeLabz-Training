
package com.capgemini.training.controlflow.level3practiceprograms;

/**
 * Calculates the day of the week for a given date using integer division.
 *
 * @author Aakriti
 * @since 24-12-2026
 */
public class DayOfWeek {

    public static void main(String[] args) {

        // Validate command-line arguments
        if (args.length != 3) {
            System.out.println("Usage: java DayOfWeek <month> <day> <year>");
            return;
        }

        // Read month, day and year from command-line arguments
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);
        int year = Integer.parseInt(args[2]);

        // Validate the date components
        if (month < 1 || month > 12 || day < 1 || year < 1) {
            System.out.println("Invalid date.");
            return;
        }

        // Calculate the intermediate year value
        int y0 = year - (14 - month) / 12;

        // Calculate the intermediate value x
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;

        // Calculate the adjusted month
        int m0 = month + 12 * ((14 - month) / 12) - 2;

        // Calculate the day of the week
        int d0 = (day + x + 31 * m0 / 12) % 7;

        String dayName;

        // Map the calculated value to the day name
        switch (d0) {
            case 0:
                dayName = "Sunday";
                break;

            case 1:
                dayName = "Monday";
                break;

            case 2:
                dayName = "Tuesday";
                break;

            case 3:
                dayName = "Wednesday";
                break;

            case 4:
                dayName = "Thursday";
                break;

            case 5:
                dayName = "Friday";
                break;

            default:
                dayName = "Saturday";
        }

        // Display the result
        System.out.println("Day of the week: " + dayName);
    }
}
