
package com.capgemini.training.controlflow.level3practiceprograms;

import java.util.Scanner;

/**
 * Checks whether a number is an Armstrong number using the sum of cubes of its digits.
 *
 * @author Aakriti
 * @since 24-12-2026
 */
public class ArmstrongNumber {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Read a number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Store the original number
        int originalNumber = number;
        int sum = 0;

        // Extract digits and calculate the sum of their cubes
        while (number > 0) {
            int digit = number % 10;
            sum += digit * digit * digit;
            number = number / 10;
        }

        // Compare the sum with the original number
        if (sum == originalNumber && originalNumber >= 0) {
            System.out.println(originalNumber + " is an Armstrong number.");
        } else {
            System.out.println(originalNumber + " is not an Armstrong number.");
        }

        input.close();
    }
}
