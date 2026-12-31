
package com.capgemini.training.strings.level1practiceprograms;

/**
 * Program to create a substring using charAt()
 * and compare it with the built-in substring() method.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class StringSubstring {

    // Create substring using charAt()
    public static String createSubstring(String text, int start, int end) {

        String result = "";

        for (int i = start; i < end; i++) {
            result += text.charAt(i);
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

        System.out.print("Enter a string: ");
        String text = sc.next();

        System.out.print("Enter start index: ");
        int start = sc.nextInt();

        System.out.print("Enter end index: ");
        int end = sc.nextInt();

        if (start < 0 || end > text.length() || start > end) {
            System.out.println("Invalid substring indexes.");
        } else {

            String userSubstring = createSubstring(text, start, end);
            String builtInSubstring = text.substring(start, end);

            System.out.println("Substring using charAt(): " + userSubstring);
            System.out.println("Substring using substring(): " + builtInSubstring);

            boolean result = compareStrings(userSubstring, builtInSubstring);

            System.out.println("Are both substrings equal? " + result);
        }

        sc.close();
    }
}
