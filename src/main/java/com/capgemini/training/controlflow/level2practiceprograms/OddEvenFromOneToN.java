
package com.capgemini.training.controlflow.level2practiceprograms;

import java.util.Scanner;

/**
 * Prints odd and even numbers between 1 and the given number.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class OddEvenFromOneToN {

    public static void main(String[] args) {

        // Create Scanner object to get user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check whether the entered number is a natural number
        if (number <= 0) {
            System.out.println("Please enter a natural number.");
        } else {

            // Iterate from 1 to the entered number
            for (int i = 1; i <= number; i++) {

                // Check whether the current number is even or odd
                if (i % 2 == 0) {
                    System.out.println(i + " is an even number.");
                } else {
                    System.out.println(i + " is an odd number.");
                }
            }
        }

        // Close Scanner
        input.close();
    }
}
