
package com.capgemini.training.controlflow.level2practiceprograms;

import java.util.Scanner;

/**
 * Finds and prints all multiples of a positive integer below 100
 * using a while loop.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class MultiplesBelowHundredWhile {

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

            // Initialize counter
            int counter = 99;

            // Iterate backwards from 99 to 1
            while (counter > 0) {

                // Check whether counter is a multiple of the given number
                if (counter % number == 0) {
                    System.out.println(counter);
                    counter--;
                    continue;
                }

                // Decrement counter
                counter--;
            }
        }

        // Close Scanner
        input.close();
    }
}
