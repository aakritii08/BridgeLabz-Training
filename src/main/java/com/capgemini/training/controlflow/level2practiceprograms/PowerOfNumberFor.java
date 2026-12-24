
package com.capgemini.training.controlflow.level2practiceprograms;

import java.util.Scanner;

/**
 * Calculates the power of a number using a for loop.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class PowerOfNumberFor {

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

            // Initialize result to 1
            long result = 1;

            // Calculate power by multiplying the base repeatedly
            for (int i = 1; i <= power; i++) {
                result = result * number;
            }

            // Display the calculated result
            System.out.println(number + " raised to the power "
                    + power + " = " + result);
        }

        // Close Scanner
        input.close();
    }
}
