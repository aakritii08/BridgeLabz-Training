
package com.capgemini.training.controlflow.level2practiceprograms;

import java.util.Scanner;

/**
 * Prints numbers from 1 to the given number.
 * Prints Fizz for multiples of 3, Buzz for multiples of 5,
 * and FizzBuzz for multiples of both 3 and 5.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class FizzBuzzFor {

    public static void main(String[] args) {

        // Create Scanner object to get user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check whether the entered number is a positive integer
        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {

            // Iterate from 1 to the entered number
            for (int i = 1; i <= number; i++) {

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
            }
        }

        // Close Scanner
        input.close();
    }
}
