
package com.capgemini.training.strings.extrapracticeprograms;

/**
 * Program to remove duplicate characters from a string
 * while preserving the first occurrence.
 *
 * @author Aakriti
 * @since 30-12-2026
 */

import java.util.Scanner;

public class RemoveDuplicateCharacters {

    public static String removeDuplicates(String text) {

        String result = "";

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);
            boolean found = false;

            for (int j = 0; j < result.length(); j++) {

                if (ch == result.charAt(j)) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                result = result + ch;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String result = removeDuplicates(text);

        System.out.println("String after removing duplicates: " + result);

        sc.close();
    }
}
