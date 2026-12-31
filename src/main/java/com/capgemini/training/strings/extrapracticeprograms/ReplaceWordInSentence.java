
package com.capgemini.training.strings.extrapracticeprograms;

/**
 * Program to replace a given word with another word
 * in a sentence without using the built-in replace method.
 *
 * @author Aakriti
 * @since 30-12-2026
 */

import java.util.Scanner;

public class ReplaceWordInSentence {

    public static String replaceWord(
            String sentence, String oldWord, String newWord) {

        if (oldWord.isEmpty()) {
            return sentence;
        }

        String result = "";

        int i = 0;

        while (i < sentence.length()) {

            boolean match = true;

            // Check whether the old word matches at this position
            if (i + oldWord.length() <= sentence.length()) {

                for (int j = 0; j < oldWord.length(); j++) {

                    if (sentence.charAt(i + j) != oldWord.charAt(j)) {
                        match = false;
                        break;
                    }
                }

            } else {
                match = false;
            }

            if (match) {

                result += newWord;
                i += oldWord.length();

            } else {

                result += sentence.charAt(i);
                i++;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        System.out.print("Enter word to replace: ");
        String oldWord = sc.nextLine();

        System.out.print("Enter new word: ");
        String newWord = sc.nextLine();

        String result = replaceWord(sentence, oldWord, newWord);

        System.out.println("Modified Sentence: " + result);

        sc.close();
    }
}
