
package com.capgemini.training.controlflow.level1practiceprograms;

import java.util.Scanner;

/**
 * Calculates the factorial of a non-negative integer using a for loop.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class FactorialFor {

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read an integer from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check whether the number is non-negative
        if (number >= 0) {

            // Initialize variable to store factorial
            long factorial = 1;

            // Calculate factorial using for loop
            for (int counter = 1; counter <= number; counter++) {

                // Multiply factorial by the current counter
                factorial = factorial * counter;
            }

            // Display the factorial result
            System.out.println("The factorial of " + number
                    + " is " + factorial);

        } else {

            // Display message if the number is negative
            System.out.println("The number " + number
                    + " is not a natural number.");
        }

        // Close Scanner
        input.close();
    }
}
