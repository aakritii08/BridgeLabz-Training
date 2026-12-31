
package com.capgemini.training.strings.level1practiceprograms;

/**
 * Program to compare two strings using charAt()
 * and the built-in equals() method.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class StringComparison {

    // Compare two strings character by character
    public static boolean compareUsingCharAt(String str1, String str2) {

        if (str1.length() != str2.length()) {
            return false;
        }

        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String firstString = sc.next();

        System.out.print("Enter second string: ");
        String secondString = sc.next();

        boolean charAtResult = compareUsingCharAt(firstString, secondString);
        boolean equalsResult = firstString.equals(secondString);

        System.out.println("Comparison using charAt(): " + charAtResult);
        System.out.println("Comparison using equals(): " + equalsResult);

        if (charAtResult == equalsResult) {
            System.out.println("Both methods give the same result.");
        } else {
            System.out.println("Both methods give different results.");
        }

        sc.close();
    }
}
