
package com.capgemini.training.controlflow.level1practiceprograms;

import java.util.Scanner;

/**
 * Checks whether a number is divisible by 5.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class DivisibleByFive {

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check whether the number is divisible by 5
        boolean isDivisible = number % 5 == 0;

        // Display the result
        System.out.println("Is the number " + number
                + " divisible by 5? " + isDivisible);

        // Close Scanner
        input.close();
    }
}
