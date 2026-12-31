
package com.capgemini.training.strings.level3practiceprograms;

/**
 * Program to display a calendar for a given month and year
 * using the Gregorian calendar algorithm.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Scanner;

public class CalendarDisplay {

    // Check whether the given year is a leap year
    public static boolean isLeapYear(int year) {

        return (year % 400 == 0)
                || (year % 4 == 0 && year % 100 != 0);
    }

    // Find the number of days in a month
    public static int getDaysInMonth(int month, int year) {

        switch (month) {

            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return 31;

            case 4:
            case 6:
            case 9:
            case 11:
                return 30;

            case 2:
                return isLeapYear(year) ? 29 : 28;

            default:
                return 0;
        }
    }

    // Find the day of the week for the first day of the month
    // 0 = Sunday, 1 = Monday, ..., 6 = Saturday
    public static int getStartingDay(int month, int year) {

        int adjustedMonth = month;
        int adjustedYear = year;

        if (adjustedMonth < 3) {
            adjustedMonth += 12;
            adjustedYear--;
        }

        int century = adjustedYear / 100;
        int yearOfCentury = adjustedYear % 100;

        int day = (1 + (13 * (adjustedMonth + 1)) / 5
                + yearOfCentury
                + yearOfCentury / 4
                + century / 4
                + 5 * century) % 7;

        // Convert Zeller's result to Sunday = 0
        return (day + 6) % 7;
    }

    // Display the calendar
    public static void displayCalendar(int month, int year) {

        String[] monthNames = {
                "January", "February", "March", "April",
                "May", "June", "July", "August",
                "September", "October", "November", "December"
        };

        int days = getDaysInMonth(month, year);
        int startingDay = getStartingDay(month, year);

        System.out.println("\n      " + monthNames[month - 1] + " " + year);
        System.out.println("Sun Mon Tue Wed Thu Fri Sat");

        // First loop: Print spaces before the first day
        for (int i = 0; i < startingDay; i++) {
            System.out.print("    ");
        }

        // Second loop: Print all dates
        for (int date = 1; date <= days; date++) {

            System.out.printf("%3d ", date);

            if ((startingDay + date) % 7 == 0) {
                System.out.println();
            }
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        if (month < 1 || month > 12 || year < 1) {
            System.out.println("Invalid month or year.");
        } else {
            displayCalendar(month, year);
        }

        sc.close();
    }
}
