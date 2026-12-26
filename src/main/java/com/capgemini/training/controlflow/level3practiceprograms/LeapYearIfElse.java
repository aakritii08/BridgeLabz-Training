
package com.capgemini.training.controlflow.level3practiceprograms;

import java.util.Scanner;

/**
 * Checks whether a given year is a leap year using multiple if-else statements.
 *
 * @author Aakriti
 * @since 24-12-2026
 */
public class LeapYearIfElse {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Read the year from the user
        System.out.print("Enter a year: ");
        int year = input.nextInt();

        // Check whether the year belongs to the Gregorian calendar
        if (year < 1582) {
            System.out.println("The year must be 1582 or later.");
        } else {

            // Check leap year conditions
            if (year % 400 == 0) {
                System.out.println(year + " is a leap year.");
            } else if (year % 100 == 0) {
                System.out.println(year + " is not a leap year.");
            } else if (year % 4 == 0) {
                System.out.println(year + " is a leap year.");
            } else {
                System.out.println(year + " is not a leap year.");
            }
        }

        input.close();
    }
}
