
package com.capgemini.training.strings.level3practiceprograms;

/**
 * Program to find the first non-repeating character
 * in a string using an ASCII frequency array.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Scanner;

public class FirstNonRepeatingCharacter {

    // Find string length without using length()
    public static int findStringLength(String text) {

        int count = 0;

        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            return count;
        }
    }

    // Find the first non-repeating character
    public static char findFirstNonRepeating(String text) {

        int[] frequency = new int[256];

        int length = findStringLength(text);

        // Count frequency of each character
        for (int i = 0; i < length; i++) {

            char ch = text.charAt(i);
            frequency[ch]++;
        }

        // Find the first character with frequency 1
        for (int i = 0; i < length; i++) {

            char ch = text.charAt(i);

            if (frequency[ch] == 1) {
                return ch;
            }
        }

        return '\0';
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        char result = findFirstNonRepeating(text);

        if (result == '\0') {
            System.out.println("No non-repeating character found.");
        } else {
            System.out.println("First non-repeating character: " + result);
        }

        sc.close();
    }
}
