
package com.capgemini.training.strings.level1practiceprograms;

/**
 * Program to convert a string into a character array
 * using a user-defined method and compare it with toCharArray().
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class StringToCharArray {

    // Convert string into character array without using toCharArray()
    public static char[] getCharacters(String text) {

        char[] characters = new char[text.length()];

        for (int i = 0; i < text.length(); i++) {
            characters[i] = text.charAt(i);
        }

        return characters;
    }

    // Compare two character arrays
    public static boolean compareArrays(char[] array1, char[] array2) {

        if (array1.length != array2.length) {
            return false;
        }

        for (int i = 0; i < array1.length; i++) {
            if (array1[i] != array2[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.next();

        char[] userDefinedArray = getCharacters(text);
        char[] builtInArray = text.toCharArray();

        System.out.print("Characters using user-defined method: ");
        for (char ch : userDefinedArray) {
            System.out.print(ch + " ");
        }

        System.out.print("\nCharacters using toCharArray(): ");
        for (char ch : builtInArray) {
            System.out.print(ch + " ");
        }

        boolean result = compareArrays(userDefinedArray, builtInArray);

        System.out.println("\nAre both character arrays equal? " + result);

        sc.close();
    }
}
