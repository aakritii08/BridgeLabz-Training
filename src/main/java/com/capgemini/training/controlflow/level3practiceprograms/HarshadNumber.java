
package com.capgemini.training.controlflow.level3practiceprograms;

import java.util.Scanner;

/**
 * Checks whether a number is a Harshad number by calculating the sum of its digits.
 *
 * @author Aakriti
 * @since 24-12-2026
 */
public class HarshadNumber {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Read a number from the user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Store the original number
        int originalNumber = number;
        int sum = 0;

        // Calculate the sum of the digits
        while (number > 0) {
            int digit = number % 10;
            sum += digit;
            number = number / 10;
        }

        // Check whether the number is divisible by its digit sum
        if (originalNumber > 0 && originalNumber % sum == 0) {
            System.out.println(originalNumber + " is a Harshad number.");
        } else {
            System.out.println(originalNumber + " is not a Harshad number.");
        }

        input.close();
    }
}
