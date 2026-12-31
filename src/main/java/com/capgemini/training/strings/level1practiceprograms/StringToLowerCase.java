
package com.capgemini.training.strings.level1practiceprograms;

/**
 * Program to convert a string into lowercase using ASCII values
 * and compare it with the built-in toLowerCase() method.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class StringToLowerCase {

    // Convert uppercase characters to lowercase using ASCII values
    public static String convertToLowerCase(String text) {

        String result = "";

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) (ch + 32);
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

        String userDefinedLowerCase = convertToLowerCase(text);
        String builtInLowerCase = text.toLowerCase();

        System.out.println("Lowercase using user-defined method: " + userDefinedLowerCase);
        System.out.println("Lowercase using toLowerCase(): " + builtInLowerCase);

        boolean result = compareStrings(userDefinedLowerCase, builtInLowerCase);

        System.out.println("Are both results equal? " + result);

        sc.close();
    }
}
