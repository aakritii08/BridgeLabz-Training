
package com.capgemini.training.strings.level2practiceprograms;

/**
 * Program to split text into words using charAt()
 * and compare the result with the built-in split() method.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Scanner;

public class StringSplit {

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

    // Split text into words without using split()
    public static String[] splitText(String text) {

        int length = findStringLength(text);
        int wordCount = 0;

        boolean insideWord = false;

        // Count the number of words
        for (int i = 0; i < length; i++) {

            if (text.charAt(i) != ' ' && !insideWord) {
                wordCount++;
                insideWord = true;
            } else if (text.charAt(i) == ' ') {
                insideWord = false;
            }
        }

        // Store the starting and ending indexes of words
        int[] startIndexes = new int[wordCount];
        int[] endIndexes = new int[wordCount];

        int wordIndex = 0;
        insideWord = false;

        for (int i = 0; i < length; i++) {

            if (text.charAt(i) != ' ' && !insideWord) {
                startIndexes[wordIndex] = i;
                insideWord = true;
            }

            if (insideWord && (text.charAt(i) == ' ' || i == length - 1)) {

                if (text.charAt(i) == ' ') {
                    endIndexes[wordIndex] = i;
                } else {
                    endIndexes[wordIndex] = i + 1;
                }

                wordIndex++;
                insideWord = false;
            }
        }

        // Extract words using charAt()
        String[] words = new String[wordCount];

        for (int i = 0; i < wordCount; i++) {

            String word = "";

            for (int j = startIndexes[i]; j < endIndexes[i]; j++) {
                word += text.charAt(j);
            }

            words[i] = word;
        }

        return words;
    }

    // Compare two string arrays
    public static boolean compareArrays(String[] array1, String[] array2) {

        if (array1.length != array2.length) {
            return false;
        }

        for (int i = 0; i < array1.length; i++) {

            if (!array1[i].equals(array2[i])) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] userDefinedWords = splitText(text);
        String[] builtInWords = text.trim().isEmpty()
                ? new String[0]
                : text.trim().split("\\s+");

        System.out.println("\nWords using user-defined method:");

        for (String word : userDefinedWords) {
            System.out.println(word);
        }

        System.out.println("\nWords using split() method:");

        for (String word : builtInWords) {
            System.out.println(word);
        }

        boolean result = compareArrays(userDefinedWords, builtInWords);

        System.out.println("\nAre both arrays equal? " + result);

        sc.close();
    }
}
