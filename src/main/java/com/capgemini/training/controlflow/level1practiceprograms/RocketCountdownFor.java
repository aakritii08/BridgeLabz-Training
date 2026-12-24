
package com.capgemini.training.controlflow.level1practiceprograms;

import java.util.Scanner;

/**
 * Performs a rocket launch countdown using a for loop.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class RocketCountdownFor {

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read the starting countdown number
        System.out.print("Enter countdown number: ");
        int counter = input.nextInt();

        // Check whether the countdown number is positive
        if (counter > 0) {

            // Perform countdown using for loop
            for (int i = counter; i >= 1; i--) {

                // Display the current countdown number
                System.out.println(i);
            }

            // Display rocket launch message
            System.out.println("Rocket launched!");

        } else {

            // Display message for invalid countdown value
            System.out.println("Please enter a positive number.");
        }

        // Close Scanner
        input.close();
    }
}
