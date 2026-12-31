
package com.capgemini.training.strings.level2practiceprograms;

/**
 * Program to count vowels, consonants and non-letter
 * characters in a string.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Scanner;

public class VowelConsonantCount {

    // Convert uppercase letters to lowercase using ASCII
    public static char toLowerCaseASCII(char ch) {

        if (ch >= 'A' && ch <= 'Z') {
            return (char) (ch + 32);
        }

        return ch;
    }

    // Check whether a character is a vowel, consonant or non-letter
    public static String classifyCharacter(char ch) {

        ch = toLowerCaseASCII(ch);

        if (ch >= 'a' && ch <= 'z') {

            if (ch == 'a' || ch == 'e' || ch == 'i'
                    || ch == 'o' || ch == 'u') {
                return "Vowel";
            } else {
                return "Consonant";
            }
        }

        return "Not a Letter";
    }

    // Count vowels, consonants and non-letter characters
    public static int[] countCharacters(String text) {

        int vowels = 0;
        int consonants = 0;
        int notLetters = 0;

        for (int i = 0; i < text.length(); i++) {

            String category = classifyCharacter(text.charAt(i));

            if (category.equals("Vowel")) {
                vowels++;
            } else if (category.equals("Consonant")) {
                consonants++;
            } else {
                notLetters++;
            }
        }

        return new int[]{vowels, consonants, notLetters};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        int[] counts = countCharacters(text);

        System.out.println("\nCharacter Classification");
        System.out.println("Vowels: " + counts[0]);
        System.out.println("Consonants: " + counts[1]);
        System.out.println("Not a Letter: " + counts[2]);

        sc.close();
    }
}
