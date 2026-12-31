
package com.capgemini.training.strings.level2practiceprograms;

/**
 * Program to split text into words and display each word
 * along with its length using a 2D array.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Scanner;

public class WordLengthTable {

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

    // Split text into words using charAt()
    public static String[] splitText(String text) {

        int length = findStringLength(text);
        int wordCount = 0;
        boolean insideWord = false;

        // Count words
        for (int i = 0; i < length; i++) {

            if (text.charAt(i) != ' ' && !insideWord) {
                wordCount++;
                insideWord = true;
            } else if (text.charAt(i) == ' ') {
                insideWord = false;
            }
        }

        String[] words = new String[wordCount];

        int wordIndex = 0;
        String word = "";

        for (int i = 0; i < length; i++) {

            char ch = text.charAt(i);

            if (ch != ' ') {
                word += ch;
                insideWord = true;
            } else if (insideWord) {
                words[wordIndex++] = word;
                word = "";
                insideWord = false;
            }
        }

        if (insideWord) {
            words[wordIndex] = word;
        }

        return words;
    }

    // Find the length of each word and create a 2D array
    public static String[][] createWordLengthArray(String[] words) {

        String[][] result = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {

            result[i][0] = words[i];

            int wordLength = findStringLength(words[i]);

            result[i][1] = String.valueOf(wordLength);
        }

        return result;
    }

    // Display the word-length table
    public static void displayTable(String[][] data) {

        System.out.println("\nWord\t\tLength");
        System.out.println("------------------------");

        for (int i = 0; i < data.length; i++) {

            int length = Integer.parseInt(data[i][1]);

            System.out.println(data[i][0] + "\t\t" + length);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] words = splitText(text);

        String[][] wordLengthData = createWordLengthArray(words);

        displayTable(wordLengthData);

        sc.close();
    }
}
