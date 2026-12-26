
package com.capgemini.training.controlflow.level1practiceprograms;

import java.util.Scanner;

/**
 * Calculates the sum of numbers entered by the user
 * until the user enters zero.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class SumUntilZero {

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Initialize variables to store the total and user input
        double total = 0.0;
        double number;

        // Read the first number from the user
        System.out.print("Enter a number (0 to stop): ");
        number = input.nextDouble();

        // Continue taking input until the user enters zero
        while (number != 0) {

            // Add the entered number to the total
            total = total + number;

            // Ask the user to enter another number
            System.out.print("Enter a number (0 to stop): ");
            number = input.nextDouble();
        }

        // Display the final sum
        System.out.println("The sum of the entered numbers is " + total);

        // Close Scanner
        input.close();
    }
}
