
package com.capgemini.training.controlflow.level1practiceprograms;

import java.util.Scanner;

/**
 * Prints whether each number between 1 and n is odd or even.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class OddEvenNumbers {

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read a number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check whether the number is a natural number
        if (number > 0) {

            // Iterate through numbers from 1 to the entered number
            for (int counter = 1; counter <= number; counter++) {

                // Check whether the current number is even
                if (counter % 2 == 0) {

                    // Display the number as even
                    System.out.println(counter + " is an even number.");

                } else {

                    // Display the number as odd
                    System.out.println(counter + " is an odd number.");
                }
            }

        } else {

            // Display message if the number is not natural
            System.out.println("The number " + number
                    + " is not a natural number.");
        }

        // Close Scanner
        input.close();
    }
}
