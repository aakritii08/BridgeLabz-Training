
package com.capgemini.training.strings.extrapracticeprograms;

/**
 * Program to find the most frequent character in a string.
 *
 * @author Aakriti
 * @since 30-12-2026
 */

import java.util.Scanner;

public class MostFrequentCharacter {

    public static char findMostFrequentCharacter(String text) {

        int[] frequency = new int[256];

        int maxFrequency = 0;
        char mostFrequent = '\0';

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            frequency[ch]++;

            if (frequency[ch] > maxFrequency) {
                maxFrequency = frequency[ch];
                mostFrequent = ch;
            }
        }

        return mostFrequent;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        if (text.isEmpty()) {
            System.out.println("The string is empty.");
        } else {
            char result = findMostFrequentCharacter(text);

            System.out.println("Most Frequent Character: '" + result + "'");
        }

        sc.close();
    }
}
