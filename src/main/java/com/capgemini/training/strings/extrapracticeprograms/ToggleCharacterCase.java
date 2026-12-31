
package com.capgemini.training.strings.extrapracticeprograms;

/**
 * Program to toggle the case of each character in a string.
 *
 * @author Aakriti
 * @since 30-12-2026
 */

import java.util.Scanner;

public class ToggleCharacterCase {

    public static String toggleCase(String text) {

        String result = "";

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                result += (char) (ch + 32);
            } else if (ch >= 'a' && ch <= 'z') {
                result += (char) (ch - 32);
            } else {
                result += ch;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String result = toggleCase(text);

        System.out.println("String after toggling case: " + result);

        sc.close();
    }
}
