
package com.capgemini.training.strings.extrapracticeprograms;

/**
 * Program to reverse a given string without using
 * built-in reverse functions.
 *
 * @author Aakriti
 * @since 30-12-2026
 */

import java.util.Scanner;

public class ReverseString {

    public static String reverseString(String text) {

        String reverse = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reverse = reverse + text.charAt(i);
        }

        return reverse;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String result = reverseString(text);

        System.out.println("Reversed String: " + result);

        sc.close();
    }
}
