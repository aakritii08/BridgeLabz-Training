
package com.capgemini.training.strings.level3practiceprograms;

/**
 * Program to find character frequencies using
 * nested loops and character arrays.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Scanner;

public class CharacterFrequencyNestedLoop {

    // Find character frequencies using nested loops
    public static String[] findCharacterFrequency(String text) {

        char[] characters = text.toCharArray();

        int length = characters.length;

        int[] frequency = new int[length];

        int uniqueCount = 0;

        // Find frequency of each character
        for (int i = 0; i < length; i++) {

            if (characters[i] == '\0') {
                continue;
            }

            frequency[i] = 1;

            for (int j = i + 1; j < length; j++) {

                if (characters[i] == characters[j]) {

                    frequency[i]++;
                    characters[j] = '\0';
                }
            }

            uniqueCount++;
        }

        // Create a 1D String array to store characters and frequencies
        String[] result = new String[uniqueCount * 2];

        int index = 0;

        for (int i = 0; i < length; i++) {

            if (characters[i] != '\0') {

                result[index] = String.valueOf(characters[i]);
                result[index + 1] = String.valueOf(frequency[i]);

                index += 2;
            }
        }

        return result;
    }

    // Display character frequencies
    public static void displayFrequency(String[] result) {

        System.out.println("\nCharacter\tFrequency");
        System.out.println("----------------------------");

        for (int i = 0; i < result.length; i += 2) {

            String character = result[i];

            if (character.equals(" ")) {
                character = "[space]";
            }

            System.out.println(
                    character + "\t\t" + result[i + 1]
            );
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String[] result = findCharacterFrequency(text);

        displayFrequency(result);

        sc.close();
    }
}
