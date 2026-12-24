
package com.capgemini.training.controlflow.level2practiceprograms;

import java.util.Scanner;

/**
 * Finds and prints all factors of a given positive integer using a while loop.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class FactorsOfNumberWhile {

    public static void main(String[] args) {

        // Create Scanner object to get user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check whether the entered number is a positive integer
        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {

            System.out.println("Factors of " + number + " are:");

            // Initialize counter
            int counter = 1;

            // Check each number from 1 to number - 1
            while (counter < number) {

                // Check whether the number is perfectly divisible by counter
                if (number % counter == 0) {
                    System.out.println(counter);
                }

                // Increment counter
                counter++;
            }

            // Print the number itself as its factor
            System.out.println(number);
        }

        // Close Scanner
        input.close();
    }
}
