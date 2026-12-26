
package com.capgemini.training.controlflow.level1practiceprograms;

import java.util.Scanner;

/**
 * Performs a rocket launch countdown using a while loop.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class RocketCountdownWhile {

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read the starting countdown number
        System.out.print("Enter countdown number: ");
        int counter = input.nextInt();

        // Check whether the countdown number is positive
        if (counter > 0) {

            // Perform countdown using while loop
            while (counter >= 1) {

                // Display the current countdown number
                System.out.println(counter);

                // Decrement the counter
                counter--;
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
