
package com.capgemini.training.strings.level1practiceprograms;

/**
 * Program to demonstrate NumberFormatException
 * and handle it using try-catch.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class NumberFormatExceptionDemo {

    // Method to generate NumberFormatException
    public static void generateException(String text) {

        int number = Integer.parseInt(text);

        System.out.println("Converted number: " + number);
    }

    // Method to handle NumberFormatException
    public static void handleException(String text) {

        try {
            int number = Integer.parseInt(text);
            System.out.println("Converted number: " + number);

        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException caught!");
            System.out.println("Please enter a valid numeric string.");

        } catch (RuntimeException e) {
            System.out.println("RuntimeException caught: " + e.getMessage());
        }

        System.out.println("Program continues after handling the exception.");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a value: ");
        String text = sc.next();

        System.out.println("\nDemonstrating NumberFormatException:");

        // Uncomment to demonstrate the unhandled exception.
        // generateException(text);

        handleException(text);

        sc.close();
    }
}
