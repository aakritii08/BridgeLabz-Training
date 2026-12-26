
package com.capgemini.training.controlflow.level2practiceprograms;

import java.util.Scanner;

/**
 * Finds the greatest factor of a positive integer excluding the number itself.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class GreatestFactorFor {

    public static void main(String[] args) {

        // Create Scanner object to get user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check whether the entered number is a positive integer
        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {

            // Initialize greatest factor to 1
            int greatestFactor = 1;

            // Search for factors starting from number - 1
            for (int i = number - 1; i >= 1; i--) {

                // Check whether the number is perfectly divisible by i
                if (number % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }

            // Display the greatest factor
            System.out.println("Greatest factor of " + number
                    + " beside itself: " + greatestFactor);
        }

        // Close Scanner
        input.close();
    }
}
