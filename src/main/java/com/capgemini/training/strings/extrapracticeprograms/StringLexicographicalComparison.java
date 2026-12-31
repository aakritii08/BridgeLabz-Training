
package com.capgemini.training.strings.extrapracticeprograms;

/**
 * Program to compare two strings lexicographically
 * without using built-in comparison methods.
 *
 * @author Aakriti
 * @since 30-12-2026
 */

import java.util.Scanner;

public class StringLexicographicalComparison {

    public static int compareStrings(String first, String second) {

        int minLength = Math.min(first.length(), second.length());

        for (int i = 0; i < minLength; i++) {

            if (first.charAt(i) != second.charAt(i)) {
                return first.charAt(i) - second.charAt(i);
            }
        }

        return first.length() - second.length();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String first = sc.nextLine();

        System.out.print("Enter second string: ");
        String second = sc.nextLine();

        int result = compareStrings(first, second);

        if (result < 0) {
            System.out.println("\"" + first
                    + "\" comes before \"" + second
                    + "\" in lexicographical order.");
        } else if (result > 0) {
            System.out.println("\"" + first
                    + "\" comes after \"" + second
                    + "\" in lexicographical order.");
        } else {
            System.out.println("Both strings are equal.");
        }

        sc.close();
    }
}
