
package com.capgemini.training.strings.level1practiceprograms;

/**
 * Program to demonstrate NullPointerException.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

public class NullPointerExceptionDemo {

    // Method to generate NullPointerException
    public static void generateException() {

        String text = null;

        System.out.println("String length: " + text.length());
    }

    public static void main(String[] args) {

        System.out.println("Demonstrating NullPointerException:");

        generateException();

        System.out.println("Program completed.");
    }
}
