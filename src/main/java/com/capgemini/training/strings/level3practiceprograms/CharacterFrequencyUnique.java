
package com.capgemini.training.strings.level3practiceprograms;

/**
 * Program to find character frequencies using unique characters
 * and an ASCII frequency array.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Scanner;

public class CharacterFrequencyUnique {

    // Find the length without using length()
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

            boolean found = false;

            for (int j = 0; j < uniqueCount; j++) {

                if (text.charAt(i) == unique[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                unique[uniqueCount] = text.charAt(i);
                uniqueCount++;
            }
        }

        char[] result = new char[uniqueCount];

        for (int i = 0; i < uniqueCount; i++) {
            result[i] = unique[i];
        }

        return result;
    }

    // Find frequency using ASCII array
    public static String[][] findCharacterFrequency(String text) {

        int[] frequency = new int[256];

        int length = findStringLength(text);

        for (int i = 0; i < length; i++) {
            frequency[text.charAt(i)]++;
        }

        char[] unique = findUniqueCharacters(text);

        String[][] result = new String[unique.length][2];

        for (int i = 0; i < unique.length; i++) {

            result[i][0] = String.valueOf(unique[i]);
            result[i][1] = String.valueOf(frequency[unique[i]]);
        }

        return result;
    }

    // Display character frequencies
    public static void displayFrequency(String[][] result) {

        System.out.println("\nCharacter\tFrequency");

        for (int i = 0; i < result.length; i++) {

            String character = result[i][0];

            if (character.equals(" ")) {
                character = "[space]";
            }

            System.out.println(character + "\t\t" + result[i][1]);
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
