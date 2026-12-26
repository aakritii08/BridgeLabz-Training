
package com.capgemini.training.controlflow.level3practiceprograms;

import java.util.Scanner;

/**
 * Checks whether a number is abundant by calculating the sum of its proper divisors.
 *
 * @author Aakriti
 * @since 24-12-2026
 */
public class AbundantNumber {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Read a number from the user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        int sum = 0;

        // Calculate the sum of proper divisors
        if (number > 0) {
            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    sum += i;
                }
            }
        }

        // Check whether the number is abundant
        if (number > 0 && sum > number) {
            System.out.println(number + " is an abundant number.");
        } else {
            System.out.println(number + " is not an abundant number.");
        }

        input.close();
    }
}
