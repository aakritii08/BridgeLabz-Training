
package com.capgemini.training.strings.extrapracticeprograms;

/**
 * Program to count the occurrences of a substring
 * in a given string.
 *
 * @author Aakriti
 * @since 30-12-2026
 */

import java.util.Scanner;

public class SubstringOccurrenceCounter {

    public static int countOccurrences(String text, String subString) {

        int count = 0;

        if (subString.isEmpty()) {
            return 0;
        }

        for (int i = 0; i <= text.length() - subString.length(); i++) {

            boolean match = true;

            for (int j = 0; j < subString.length(); j++) {

                if (text.charAt(i + j) != subString.charAt(j)) {
                    match = false;
                    break;
                }
            }

            if (match) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        System.out.print("Enter substring to search: ");
        String subString = sc.nextLine();

        int result = countOccurrences(text, subString);

        System.out.println("Number of occurrences: " + result);

        sc.close();
    }
}
