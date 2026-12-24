
package com.capgemini.training.controlflow.level3practiceprograms;

import java.util.Scanner;

/**
 * Counts the number of digits in an integer using a while loop.
 *
 * @author Aakriti
 * @since 24-12-2026
 */
public class CountDigits {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Read an integer from the user
        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        // Use the absolute value to handle negative numbers
        number = Math.abs(number);

        int count = 0;

        // Count digits by removing the last digit
        while (number > 0) {
            number = number / 10;
            count++;
        }

        // Handle zero as a special case
        if (count == 0) {
            count = 1;
        }

        // Display the digit count
        System.out.println("Number of digits: " + count);

        input.close();
    }
}
