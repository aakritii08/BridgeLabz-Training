
package com.capgemini.training.controlflow.level2practiceprograms;

import java.util.Scanner;

/**
 * Finds the greatest factor of a positive integer excluding the number itself
 * using a while loop.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class GreatestFactorWhile {

    public static void main(String[] args) {

        // Create Scanner object to get user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check whether the entered number is a positive integer
        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {

            // Initialize greatest factor and counter
            int greatestFactor = 1;
            int counter = number - 1;

            // Search for factors in descending order
            while (counter >= 1) {

                // Check whether the number is perfectly divisible by counter
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }

                // Decrement counter
                counter--;
            }

            // Display the greatest factor
            System.out.println("Greatest factor of " + number
                    + " beside itself: " + greatestFactor);
        }

        // Close Scanner
        input.close();
    }
}
