
package com.capgemini.training.controlflow.level2practiceprograms;

import java.util.Scanner;

/**
 * Prints the multiplication table of a number from 6 to 9.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class MultiplicationTableFromSixToNine {

    public static void main(String[] args) {

        // Create Scanner object to get user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check whether the entered number is a positive integer
        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {

            // Generate the multiplication table from 6 to 9
            for (int i = 6; i <= 9; i++) {
                System.out.println(number + " * " + i + " = " + (number * i));
            }
        }

        // Close Scanner
        input.close();
    }
}
