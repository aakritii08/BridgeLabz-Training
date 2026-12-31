
package com.capgemini.training.strings.level3practiceprograms;

/**
 * Program to find the frequency of characters in a string
 * using charAt() and an ASCII frequency array.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Scanner;

public class CharacterFrequencyASCII {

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

    // Find character frequencies and return a 2D array
    public static String[][] findCharacterFrequency(String text) {

        int[] frequency = new int[256];

        int length = findStringLength(text);

        // Count frequency of each character
        for (int i = 0; i < length; i++) {

            char ch = text.charAt(i);
            frequency[ch]++;
        }

        // Count distinct characters
        int uniqueCount = 0;

        for (int i = 0; i < length; i++) {

            char ch = text.charAt(i);

            if (frequency[ch] > 0) {
                uniqueCount++;
                frequency[ch] = -frequency[ch];
            }
        }

        // Restore frequency values
        for (int i = 0; i < length; i++) {
            char ch = text.charAt(i);

            if (frequency[ch] < 0) {
                frequency[ch] = -frequency[ch];
            }
        }

        // Create result array
        String[][] result = new String[uniqueCount][2];

        int index = 0;
        boolean[] added = new boolean[256];

        for (int i = 0; i < length; i++) {

            char ch = text.charAt(i);

            if (!added[ch]) {

                result[index][0] = String.valueOf(ch);
                result[index][1] = String.valueOf(frequency[ch]);

                added[ch] = true;
                index++;
            }
        }

        return result;
    }

    // Display character frequencies
    public static void displayFrequency(String[][] result) {

        System.out.println("\nCharacter\tFrequency");
        System.out.println("----------------------------");

        for (int i = 0; i < result.length; i++) {

            String character = result[i][0];

            if (character.equals(" ")) {
                character = "[space]";
            }

            System.out.println(
                    character + "\t\t" + result[i][1]
            );
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String[][] result = findCharacterFrequency(text);

        displayFrequency(result);

        sc.close();
    }
}
