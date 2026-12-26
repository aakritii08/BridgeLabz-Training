
package com.capgemini.training.controlflow.level1practiceprograms;

import java.util.Scanner;

/**
 * Checks whether a number is positive, negative, or zero.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class PositiveNegativeOrZero {

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read a number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check whether the number is positive, negative, or zero
        if (number > 0) {

            // Display message if the number is positive
            System.out.println("The number " + number + " is positive.");

        } else if (number < 0) {

            // Display message if the number is negative
            System.out.println("The number " + number + " is negative.");

        } else {

            // Display message if the number is zero
            System.out.println("The number is zero.");
        }

        // Close Scanner
        input.close();
    }
}
