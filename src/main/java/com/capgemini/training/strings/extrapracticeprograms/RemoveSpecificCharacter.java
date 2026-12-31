
package com.capgemini.training.strings.extrapracticeprograms;

/**
 * Program to remove all occurrences of a specific
 * character from a string.
 *
 * @author Aakriti
 * @since 30-12-2026
 */

import java.util.Scanner;

public class RemoveSpecificCharacter {

    public static String removeCharacter(String text, char target) {

        String result = "";

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (ch != target) {
                result += ch;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        System.out.print("Enter character to remove: ");
        char target = sc.next().charAt(0);

        String result = removeCharacter(text, target);

        System.out.println("Modified String: " + result);

        sc.close();
    }
}
