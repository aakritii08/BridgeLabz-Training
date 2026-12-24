
package com.capgemini.training.controlflow.level1practiceprograms;

import java.util.Scanner;

/**
 * Checks whether the first number is the smallest among three numbers.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class SmallestOfThree {

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read three numbers from the user
        System.out.print("Enter first number: ");
        int number1 = input.nextInt();

        System.out.print("Enter second number: ");
        int number2 = input.nextInt();

        System.out.print("Enter third number: ");
        int number3 = input.nextInt();

        // Check whether the first number is smaller than or equal to both others
        boolean isFirstSmallest = number1 <= number2 && number1 <= number3;

        // Display the result
        System.out.println("Is the first number the smallest? " + isFirstSmallest);

        // Close Scanner
        input.close();
    }
}
