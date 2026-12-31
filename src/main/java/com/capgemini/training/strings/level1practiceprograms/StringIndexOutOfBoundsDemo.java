
package com.capgemini.training.strings.level1practiceprograms;

/**
 * Program to demonstrate StringIndexOutOfBoundsException
 * and handle it using try-catch.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class StringIndexOutOfBoundsDemo {

    // Method to generate StringIndexOutOfBoundsException
    public static void generateException(String text) {

        System.out.println("Character: " + text.charAt(text.length()));
    }

    // Method to handle StringIndexOutOfBoundsException
    public static void handleException(String text) {

        try {
            System.out.println("Character: " + text.charAt(text.length()));
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("StringIndexOutOfBoundsException caught!");
            System.out.println("Error: Index is outside the string length.");
        } catch (RuntimeException e) {
            System.out.println("RuntimeException caught: " + e.getMessage());
        }

        System.out.println("Program continues after handling the exception.");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.next();

        System.out.println("\nDemonstrating StringIndexOutOfBoundsException:");

        // Uncomment to demonstrate the unhandled exception.
        // generateException(text);

        handleException(text);

        sc.close();
    }
}
