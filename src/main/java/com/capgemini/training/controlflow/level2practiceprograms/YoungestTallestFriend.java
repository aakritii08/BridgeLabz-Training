
package com.capgemini.training.controlflow.level2practiceprograms;

import java.util.Scanner;

/**
 * Finds the youngest and tallest among Amar, Akbar, and Anthony
 * based on their ages and heights.
 *
 * @author Aakriti
 * @since 23-12-2026
 */
public class YoungestTallestFriend {

    public static void main(String[] args) {

        // Create Scanner object to get user input
        Scanner input = new Scanner(System.in);

        // Get ages of the three friends
        System.out.print("Enter Amar's age: ");
        int amarAge = input.nextInt();

        System.out.print("Enter Akbar's age: ");
        int akbarAge = input.nextInt();

        System.out.print("Enter Anthony's age: ");
        int anthonyAge = input.nextInt();

        // Get heights of the three friends
        System.out.print("Enter Amar's height in cm: ");
        double amarHeight = input.nextDouble();

        System.out.print("Enter Akbar's height in cm: ");
        double akbarHeight = input.nextDouble();

        System.out.print("Enter Anthony's height in cm: ");
        double anthonyHeight = input.nextDouble();

        // Check whether all ages and heights are positive
        if (amarAge <= 0 || akbarAge <= 0 || anthonyAge <= 0
                || amarHeight <= 0 || akbarHeight <= 0 || anthonyHeight <= 0) {
            System.out.println("Please enter valid positive ages and heights.");
        } else {

            // Find the youngest friend
            if (amarAge <= akbarAge && amarAge <= anthonyAge) {
                System.out.println("Youngest friend: Amar");
            } else if (akbarAge <= amarAge && akbarAge <= anthonyAge) {
                System.out.println("Youngest friend: Akbar");
            } else {
                System.out.println("Youngest friend: Anthony");
            }

            // Find the tallest friend
            if (amarHeight >= akbarHeight && amarHeight >= anthonyHeight) {
                System.out.println("Tallest friend: Amar");
            } else if (akbarHeight >= amarHeight && akbarHeight >= anthonyHeight) {
                System.out.println("Tallest friend: Akbar");
            } else {
                System.out.println("Tallest friend: Anthony");
            }
        }

        // Close Scanner
        input.close();
    }
}
