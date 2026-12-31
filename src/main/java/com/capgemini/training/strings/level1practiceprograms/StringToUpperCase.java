
package com.capgemini.training.strings.level1practiceprograms;

/**
 * Program to convert a string into uppercase using ASCII values
 * and compare it with the built-in toUpperCase() method.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class StringToUpperCase {

    // Convert lowercase characters to uppercase using ASCII values
    public static String convertToUpperCase(String text) {

        String result = "";

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                ch = (char) (ch - 32);
            }

            result += ch;
        }

        return result;
    }

    // Compare two strings using charAt()
    public static boolean compareStrings(String str1, String str2) {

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

        System.out.print("Enter complete text: ");
        String text = sc.nextLine();

        String userDefinedUpperCase = convertToUpperCase(text);
        String builtInUpperCase = text.toUpperCase();

        System.out.println("Uppercase using user-defined method: " + userDefinedUpperCase);
        System.out.println("Uppercase using toUpperCase(): " + builtInUpperCase);

        boolean result = compareStrings(userDefinedUpperCase, builtInUpperCase);

        System.out.println("Are both results equal? " + result);

        sc.close();
    }
}
