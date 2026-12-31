
package com.capgemini.training.strings.level1practiceprograms;

/**
 * Program to demonstrate handling of NullPointerException
 * using a try-catch block.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

public class NullPointerExceptionHandling {

    // Method to generate NullPointerException
    public static void generateException() {

        String text = null;

        System.out.println(text.length());
    }

    // Method to handle NullPointerException
    public static void handleException() {

        String text = null;

        try {
            System.out.println("String length: " + text.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException caught!");
            System.out.println("Error: Cannot access a method on a null string.");
        } catch (RuntimeException e) {
            System.out.println("RuntimeException caught: " + e.getMessage());
        }

        System.out.println("Program continues after handling the exception.");
    }

    public static void main(String[] args) {

        System.out.println("Demonstrating NullPointerException handling:");

        // Uncomment this to see the unhandled exception.
        // generateException();

        handleException();
    }
}
