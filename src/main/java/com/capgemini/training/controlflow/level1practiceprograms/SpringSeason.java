
package com.capgemini.training.controlflow.level1practiceprograms;

/**
 * Checks whether the given month and day fall within the spring season.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class SpringSeason {

    public static void main(String[] args) {

        // Read month and day from command-line arguments
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        // Check whether the date falls within the spring season
        boolean isSpringSeason = (month == 3 && day >= 20 && day <= 31)
                || (month == 4 && day >= 1 && day <= 30)
                || (month == 5 && day >= 1 && day <= 31)
                || (month == 6 && day >= 1 && day <= 20);

        // Display the result
        if (isSpringSeason) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}
