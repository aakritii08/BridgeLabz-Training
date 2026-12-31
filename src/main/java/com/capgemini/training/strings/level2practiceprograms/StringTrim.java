
package com.capgemini.training.strings.level2practiceprograms;

/**
 * Program to remove leading and trailing spaces
 * without using the built-in trim() method.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Scanner;

public class StringTrim {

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

    // Find the starting and ending indexes of non-space characters
    public static int[] findTrimIndexes(String text) {

        int length = findStringLength(text);

        int start = 0;
        int end = length - 1;

        while (start < length && text.charAt(start) == ' ') {
            start++;
        }

        while (end >= start && text.charAt(end) == ' ') {
            end--;
        }

        return new int[]{start, end};
    }

    // Create trimmed string using charAt()
    public static String trimString(String text, int start, int end) {

        String result = "";

        for (int i = start; i <= end; i++) {
            result += text.charAt(i);
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string with leading and trailing spaces: ");
        String text = sc.nextLine();

        int[] indexes = findTrimIndexes(text);

        int start = indexes[0];
        int end = indexes[1];

        String customTrimmed = trimString(text, start, end);
        String builtInTrimmed = text.trim();

        System.out.println("\nOriginal String: [" + text + "]");
        System.out.println("Start Index: " + start);
        System.out.println("End Index: " + end);
        System.out.println("Custom Trim: [" + customTrimmed + "]");
        System.out.println("Built-in Trim: [" + builtInTrimmed + "]");

        System.out.println("\nAre both results equal? "
                + customTrimmed.equals(builtInTrimmed));

        sc.close();
    }
}
