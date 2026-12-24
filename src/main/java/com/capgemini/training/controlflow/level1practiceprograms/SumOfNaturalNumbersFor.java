
package com.capgemini.training.controlflow.level1practiceprograms;

import java.util.Scanner;

/**
 * Calculates the sum of n natural numbers using a for loop
 * and compares it with the result obtained using a formula.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class SumOfNaturalNumbersFor {

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read a number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check whether the number is a natural number
        if (number > 0) {

            // Calculate the sum using the formula
            int formulaSum = number * (number + 1) / 2;

            // Initialize variable for for loop calculation
            int loopSum = 0;

            // Calculate the sum using for loop
            for (int counter = 1; counter <= number; counter++) {

                // Add the current counter to the sum
                loopSum = loopSum + counter;
            }

            // Display both calculated results
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using for loop: " + loopSum);

            // Compare both results
            boolean isCorrect = formulaSum == loopSum;

            // Display whether both results are equal
            System.out.println("Are both results equal? " + isCorrect);

        } else {

            // Display message if the number is not natural
            System.out.println("The number " + number
                    + " is not a natural number.");
        }

        // Close Scanner
        input.close();
    }
}
