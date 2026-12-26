
package com.capgemini.training.controlflow.level1practiceprograms;

import java.util.Scanner;

/**
 * Calculates the sum of numbers entered by the user
 * until zero or a negative number is entered.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class SumUntilZeroOrNegative {

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Initialize variable to store the total sum
        double total = 0.0;

        // Use an infinite while loop to take user input
        while (true) {

            // Read a number from the user
            System.out.print("Enter a number (0 or negative to stop): ");
            double number = input.nextDouble();

            // Check whether the entered number is zero or negative
            if (number <= 0) {

                // Exit the loop
                break;
            }

            // Add the positive number to the total
            total = total + number;
        }

        // Display the final sum
        System.out.println("The sum of the entered numbers is " + total);

        // Close Scanner
        input.close();
    }
}
