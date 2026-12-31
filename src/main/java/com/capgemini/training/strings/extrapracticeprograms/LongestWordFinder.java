
package com.capgemini.training.strings.extrapracticeprograms;

/**
 * Program to find the longest word in a sentence.
 *
 * @author Aakriti
 * @since 30-12-2026
 */

import java.util.Scanner;

public class LongestWordFinder {

    public static String findLongestWord(String sentence) {

        String[] words = sentence.split("\\s+");

        String longestWord = "";

        for (int i = 0; i < words.length; i++) {

            if (words[i].length() > longestWord.length()) {
                longestWord = words[i];
            }
        }

        return longestWord;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        String result = findLongestWord(sentence);

        System.out.println("Longest Word: " + result);

        sc.close();
    }
}
