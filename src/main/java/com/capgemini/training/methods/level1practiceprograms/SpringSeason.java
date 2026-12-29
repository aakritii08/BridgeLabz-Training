package com.capgemini.training.methods.level1practiceprograms;

/**
 * Checks whether a given date falls within the spring season.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

public class SpringSeason {

    // Method to check whether the date is in spring
    public static boolean isSpringSeason(int month, int day) {

        if (month == 3 && day >= 20 && day <= 31) {
            return true;
        } else if (month == 4 && day >= 1 && day <= 30) {
            return true;
        } else if (month == 5 && day >= 1 && day <= 31) {
            return true;
        } else if (month == 6 && day >= 1 && day <= 20) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {

        if (args.length < 2) {
            System.out.println("Please provide month and day as command-line arguments.");
            return;
        }

        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        if (month < 1 || month > 12 || day < 1 || day > 31) {
            System.out.println("Invalid date.");
            return;
        }

        if (isSpringSeason(month, day)) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}