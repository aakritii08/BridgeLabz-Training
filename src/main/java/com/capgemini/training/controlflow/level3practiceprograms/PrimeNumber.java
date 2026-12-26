
package com.capgemini.training.controlflow.level3practiceprograms;

import java.util.Scanner;

/**
 * Checks whether a given number is prime using a for loop.
 *
 * @author Aakriti
 * @since 24-12-2026
 */
public class PrimeNumber {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Read a number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        boolean isPrime = true;

        // Check whether the number is greater than 1
        if (number <= 1) {
            isPrime = false;
        } else {

            // Check divisibility from 2 up to number - 1
            for (int i = 2; i < number; i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        // Display the result
        if (isPrime) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is not a prime number.");
        }

        input.close();
    }
}
