
package com.capgemini.training.strings.extrapracticeprograms;

/**
 * Program to check whether a given string is a palindrome.
 *
 * @author Aakriti
 * @since 30-12-2026
 */

import java.util.Scanner;

public class PalindromeStringCheck {

    public static boolean checkPalindrome(String text) {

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

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        if (checkPalindrome(text)) {
            System.out.println("The string is a palindrome.");
        } else {
            System.out.println("The string is not a palindrome.");
        }

        sc.close();
    }
}
