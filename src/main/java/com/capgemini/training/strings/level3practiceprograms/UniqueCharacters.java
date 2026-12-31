
package com.capgemini.training.strings.level3practiceprograms;

/**
 * Program to find unique characters in a string
 * using charAt() and nested loops.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Scanner;

public class UniqueCharacters {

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

    // Find unique characters using nested loops
    public static char[] findUniqueCharacters(String text) {

        int length = findStringLength(text);

        char[] unique = new char[length];
        int uniqueCount = 0;

        for (int i = 0; i < length; i++) {

            boolean isUnique = true;

            // Check previous characters
            for (int j = 0; j < i; j++) {

                if (text.charAt(i) == text.charAt(j)) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                unique[uniqueCount] = text.charAt(i);
                uniqueCount++;
            }
        }

        // Create a new array of the exact required size
        char[] result = new char[uniqueCount];

        for (int i = 0; i < uniqueCount; i++) {
            result[i] = unique[i];
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        char[] uniqueCharacters = findUniqueCharacters(text);

        System.out.println("\nUnique Characters:");

        for (int i = 0; i < uniqueCharacters.length; i++) {
            System.out.print(uniqueCharacters[i] + " ");
        }

        System.out.println();

        sc.close();
    }
}
