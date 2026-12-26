
package com.capgemini.training.controlflow.level2practiceprograms;

import java.util.Scanner;

/**
 * Finds and prints all multiples of a positive integer below 100
 * using a for loop.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class MultiplesBelowHundredFor {

    public static void main(String[] args) {

        // Create Scanner object to get user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer less than 100: ");
        int number = input.nextInt();

        // Check whether the entered number is valid
        if (number <= 0 || number >= 100) {
            System.out.println("Please enter a positive integer less than 100.");
        } else {

            System.out.println("Multiples of " + number + " below 100:");

            // Iterate backwards from 99 to 1
            for (int i = 99; i >= 1; i--) {

                // Check whether i is a multiple of the given number
                if (i % number == 0) {
                    System.out.println(i);
                    continue;
                }
            }
        }

        // Close Scanner
        input.close();
    }
}
