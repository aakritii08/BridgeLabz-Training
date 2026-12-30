package com.capgemini.training.methods.level2practiceprograms;

/**
 * Checks whether a given year is a leap year.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class LeapYear {

    // Method to check whether a year is a leap year
    public static boolean isLeapYear(int year) {

        if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else if (year % 4 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = sc.nextInt();

        if (year < 1582) {
            System.out.println("Please enter a year greater than or equal to 1582.");
            sc.close();
            return;
        }

        if (isLeapYear(year)) {
            System.out.println(year + " is a Leap Year.");
        } else {
            System.out.println(year + " is not a Leap Year.");
        }

        sc.close();
    }
}