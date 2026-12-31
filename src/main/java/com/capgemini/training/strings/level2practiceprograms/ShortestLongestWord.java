
package com.capgemini.training.strings.level2practiceprograms;

/**
 * Program to find the shortest and longest words
 * in a sentence using 2D and 1D arrays.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Scanner;

public class ShortestLongestWord {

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

    // Split sentence into words
    public static String[] splitText(String text) {

        int length = findStringLength(text);
        int wordCount = 0;
        boolean insideWord = false;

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

    // Create a 2D array containing words and their lengths
    public static String[][] createWordLengthArray(String[] words) {

        String[][] data = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            data[i][0] = words[i];
            data[i][1] = String.valueOf(findStringLength(words[i]));
        }

        return data;
    }

    // Find indexes of shortest and longest words
    public static int[] findShortestLongest(String[][] data) {

        int shortestIndex = 0;
        int longestIndex = 0;

        for (int i = 1; i < data.length; i++) {

            int currentLength = Integer.parseInt(data[i][1]);
            int shortestLength = Integer.parseInt(data[shortestIndex][1]);
            int longestLength = Integer.parseInt(data[longestIndex][1]);

            if (currentLength < shortestLength) {
                shortestIndex = i;
            }

            if (currentLength > longestLength) {
                longestIndex = i;
            }
        }

        return new int[]{shortestIndex, longestIndex};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] words = splitText(text);

        if (words.length == 0) {
            System.out.println("No words found.");
            sc.close();
            return;
        }

        String[][] wordData = createWordLengthArray(words);

        int[] indexes = findShortestLongest(wordData);

        int shortestIndex = indexes[0];
        int longestIndex = indexes[1];

        System.out.println("\nWord\t\tLength");

        for (int i = 0; i < wordData.length; i++) {
            System.out.println(wordData[i][0] + "\t\t" + wordData[i][1]);
        }

        System.out.println("\nShortest word: " + wordData[shortestIndex][0]);
        System.out.println("Longest word: " + wordData[longestIndex][0]);

        sc.close();
    }
}
