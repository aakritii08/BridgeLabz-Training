
package com.capgemini.training.controlflow.level1practiceprograms;

import java.util.Scanner;

/**
 * Prints the multiplication table of a number from 6 to 9.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class MultiplicationTable {

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Read a number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Generate multiplication table from 6 to 9
        for (int counter = 6; counter <= 9; counter++) {

            // Calculate the multiplication result
            int result = number * counter;

            // Display the multiplication table
            System.out.println(number + " * " + counter + " = " + result);
        }

        // Close Scanner
        input.close();
    }
}
