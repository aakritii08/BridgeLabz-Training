
package com.capgemini.training.controlflow.level2practiceprograms;

import java.util.Scanner;

/**
 * Prints numbers from 1 to the given number.
 * Prints Fizz for multiples of 3, Buzz for multiples of 5,
 * and FizzBuzz for multiples of both 3 and 5 using a while loop.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class FizzBuzzWhile {

    public static void main(String[] args) {

        // Create Scanner object to get user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check whether the entered number is a positive integer
        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {

            // Initialize counter
            int i = 1;

            // Iterate from 1 to the entered number
            while (i <= number) {

                // Check multiples of both 3 and 5 first
                if (i % 3 == 0 && i % 5 == 0) {
                    System.out.println("FizzBuzz");
                } else if (i % 3 == 0) {
                    System.out.println("Fizz");
                } else if (i % 5 == 0) {
                    System.out.println("Buzz");
                } else {
                    System.out.println(i);
                }

                // Increment counter
                i++;
            }
        }

        // Close Scanner
        input.close();
    }
}
