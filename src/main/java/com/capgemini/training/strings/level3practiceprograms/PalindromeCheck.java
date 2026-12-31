
package com.capgemini.training.strings.level3practiceprograms;

/**
 * Program to check whether a string is a palindrome
 * using three different approaches.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Scanner;

public class PalindromeCheck {

    // Logic 1: Iterative palindrome check
    public static boolean checkPalindromeIterative(String text) {

        int start = 0;
        int end = text.length() - 1;

        while (start < end) {

            if (text.charAt(start) != text.charAt(end)) {
                return false;
            }

            start++;
            end--;
        }

        return true;
    }

    // Logic 2: Recursive palindrome check
    public static boolean checkPalindromeRecursive(
            String text, int start, int end) {

        if (start >= end) {
            return true;
        }

        if (text.charAt(start) != text.charAt(end)) {
            return false;
        }

        return checkPalindromeRecursive(text, start + 1, end - 1);
    }

    // Reverse a string using charAt()
    public static String reverseString(String text) {

        String reverse = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reverse += text.charAt(i);
        }

        return reverse;
    }

    // Logic 3: Palindrome check using character arrays
    public static boolean checkPalindromeUsingArrays(String text) {

        char[] original = text.toCharArray();

        String reversedText = reverseString(text);

        char[] reversed = reversedText.toCharArray();

        if (original.length != reversed.length) {
            return false;
        }

        for (int i = 0; i < original.length; i++) {

            if (original[i] != reversed[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        boolean result1 = checkPalindromeIterative(text);

        boolean result2 = checkPalindromeRecursive(
                text, 0, text.length() - 1
        );

        boolean result3 = checkPalindromeUsingArrays(text);

        System.out.println("\nPalindrome Check Results");

        System.out.println("Logic 1 - Iterative: "
                + (result1 ? "Palindrome" : "Not a Palindrome"));

        System.out.println("Logic 2 - Recursive: "
                + (result2 ? "Palindrome" : "Not a Palindrome"));

        System.out.println("Logic 3 - Character Arrays: "
                + (result3 ? "Palindrome" : "Not a Palindrome"));

        sc.close();
    }
}
