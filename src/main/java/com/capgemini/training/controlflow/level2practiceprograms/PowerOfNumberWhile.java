
package com.capgemini.training.controlflow.level2practiceprograms;

import java.util.Scanner;

/**
 * Calculates the power of a number using a while loop.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class PowerOfNumberWhile {

    public static void main(String[] args) {

        // Create Scanner object to get user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the base number: ");
        int number = input.nextInt();

        System.out.print("Enter the power: ");
        int power = input.nextInt();

        // Check whether the base and power are non-negative integers
        if (number < 0 || power < 0) {
            System.out.println("Please enter non-negative integers.");
        } else {

            // Initialize result and counter
            long result = 1;
            int counter = 0;

            // Calculate power by multiplying the base repeatedly
            while (counter < power) {
                result = result * number;

                // Increment counter
                counter++;
            }

            // Display the calculated result
            System.out.println(number + " raised to the power "
                    + power + " = " + result);
        }

        // Close Scanner
        input.close();
    }
}
