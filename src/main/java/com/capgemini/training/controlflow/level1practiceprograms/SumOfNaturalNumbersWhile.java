
package com.capgemini.training.controlflow.level1practiceprograms;

import java.util.Scanner;

/**
 * Calculates the sum of n natural numbers using a while loop
 * and compares it with the result obtained using a formula.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class SumOfNaturalNumbersWhile {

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

            // Initialize variables for while loop calculation
            int counter = 1;
            int loopSum = 0;

            // Calculate the sum using while loop
            while (counter <= number) {

                // Add the current counter to the sum
                loopSum = loopSum + counter;

                // Increment the counter
                counter++;
            }

            // Display both calculated results
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using while loop: " + loopSum);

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
