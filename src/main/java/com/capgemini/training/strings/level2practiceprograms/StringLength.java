
package com.capgemini.training.strings.level2practiceprograms;

/**
 * Program to find the length of a string without using
 * the built-in length() method.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Scanner;

public class StringLength {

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

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.next();

        int userDefinedLength = findStringLength(text);
        int builtInLength = text.length();

        System.out.println("Length using user-defined method: " + userDefinedLength);
        System.out.println("Length using length(): " + builtInLength);

        if (userDefinedLength == builtInLength) {
            System.out.println("Both results are equal.");
        } else {
            System.out.println("Both results are different.");
        }

        sc.close();
    }
}
