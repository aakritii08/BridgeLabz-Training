
package com.capgemini.training.strings.level1practiceprograms;

/**
 * Program to demonstrate ArrayIndexOutOfBoundsException
 * and handle it using try-catch.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class ArrayIndexOutOfBoundsDemo {

    // Method to generate ArrayIndexOutOfBoundsException
    public static void generateException(String[] names) {

        System.out.println("Name: " + names[names.length]);
    }

    // Method to handle ArrayIndexOutOfBoundsException
    public static void handleException(String[] names) {

        try {
            System.out.println("Name: " + names[names.length]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException caught!");
            System.out.println("Error: Array index is outside the valid range.");

        } catch (RuntimeException e) {
            System.out.println("RuntimeException caught: " + e.getMessage());
        }

        System.out.println("Program continues after handling the exception.");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of names: ");
        int count = sc.nextInt();

        String[] names = new String[count];

        for (int i = 0; i < count; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = sc.next();
        }

        System.out.println("\nDemonstrating ArrayIndexOutOfBoundsException:");

        // Uncomment to demonstrate the unhandled exception.
        // generateException(names);

        handleException(names);

        sc.close();
    }
}
