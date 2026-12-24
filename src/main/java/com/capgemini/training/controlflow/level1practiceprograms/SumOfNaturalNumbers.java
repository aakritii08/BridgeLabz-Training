
package com.capgemini.training.controlflow.level1practiceprograms;

import java.util.Scanner;

/**
 * Checks whether a number is a natural number and calculates
 * the sum of n natural numbers using the formula.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class SumOfNaturalNumbers {

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read a number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check whether the number is a natural number
        if (number > 0) {

            // Calculate the sum using the formula
            int sum = number * (number + 1) / 2;

            // Display the result
            System.out.println("The sum of " + number
                    + " natural numbers is " + sum);

        } else {

            // Display message if the number is not natural
            System.out.println("The number " + number
                    + " is not a natural number.");
        }

        // Close Scanner
        input.close();
    }
}
