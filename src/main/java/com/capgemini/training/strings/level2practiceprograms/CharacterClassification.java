
package com.capgemini.training.strings.level2practiceprograms;

/**
 * Program to classify each character in a string
 * and display the results in a table.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Scanner;

public class CharacterClassification {

    // Convert uppercase letters to lowercase using ASCII
    public static char toLowerCaseASCII(char ch) {

        if (ch >= 'A' && ch <= 'Z') {
            return (char) (ch + 32);
        }

        return ch;
    }

    // Classify each character
    public static String classifyCharacter(char ch) {

        char lower = toLowerCaseASCII(ch);

        if (lower >= 'a' && lower <= 'z') {

            if (lower == 'a' || lower == 'e' || lower == 'i'
                    || lower == 'o' || lower == 'u') {
                return "Vowel";
            }

            return "Consonant";
        }

        if (ch >= '0' && ch <= '9') {
            return "Digit";
        }

        if (ch == ' ') {
            return "Whitespace";
        }

        return "Special Character";
    }

    // Create a 2D array containing characters and their categories
    public static String[][] createClassificationArray(String text) {

        String[][] data = new String[text.length()][2];

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            data[i][0] = String.valueOf(ch);
            data[i][1] = classifyCharacter(ch);
        }

        return data;
    }

    // Display classification table
    public static void displayTable(String[][] data) {

        System.out.println("\nCharacter\tClassification");
        System.out.println("--------------------------------");

        for (int i = 0; i < data.length; i++) {

            String character = data[i][0];

            if (character.equals(" ")) {
                character = "[space]";
            }

            System.out.println(character + "\t\t" + data[i][1]);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String[][] result = createClassificationArray(text);

        displayTable(result);

        sc.close();
    }
}
