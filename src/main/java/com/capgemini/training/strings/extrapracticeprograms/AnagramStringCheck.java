
package com.capgemini.training.strings.extrapracticeprograms;

/**
 * Program to check whether two strings are anagrams
 * using character frequency arrays.
 *
 * @author Aakriti
 * @since 30-12-2026
 */

import java.util.Scanner;

public class AnagramStringCheck {

    public static boolean checkAnagram(String first, String second) {

        if (first.length() != second.length()) {
            return false;
        }

        int[] frequency = new int[256];

        // Count characters in the first string
        for (int i = 0; i < first.length(); i++) {
            frequency[first.charAt(i)]++;
        }

        // Decrease frequencies using the second string
        for (int i = 0; i < second.length(); i++) {

            frequency[second.charAt(i)]--;

            if (frequency[second.charAt(i)] < 0) {
                return false;
            }
        }

        // Verify all frequencies are zero
        for (int i = 0; i < frequency.length; i++) {

            if (frequency[i] != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String first = sc.nextLine();

        System.out.print("Enter second string: ");
        String second = sc.nextLine();

        if (checkAnagram(first, second)) {
            System.out.println("The strings are anagrams.");
        } else {
            System.out.println("The strings are not anagrams.");
        }

        sc.close();
    }
}
