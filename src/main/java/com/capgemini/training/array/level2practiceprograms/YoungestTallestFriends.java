package com.capgemini.training.array.level2practiceprograms;

/**
 * Finds the youngest and tallest among Amar, Akbar, and Anthony
 * based on their ages and heights.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class YoungestTallestFriends {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] friends = {"Amar", "Akbar", "Anthony"};

        int[] ages = new int[friends.length];
        double[] heights = new double[friends.length];

        // Input age and height of each friend
        for (int i = 0; i < friends.length; i++) {

            System.out.println("\nEnter details for " + friends[i] + ":");

            System.out.print("Enter age: ");

            if (!sc.hasNextInt()) {
                System.err.println("Invalid age! Please enter a valid integer.");
                System.exit(1);
            }

            ages[i] = sc.nextInt();

            if (ages[i] <= 0) {
                System.err.println("Invalid age! Age must be greater than zero.");
                System.exit(1);
            }

            System.out.print("Enter height: ");

            if (!sc.hasNextDouble()) {
                System.err.println("Invalid height! Please enter a valid number.");
                System.exit(1);
            }

            heights[i] = sc.nextDouble();

            if (heights[i] <= 0) {
                System.err.println("Invalid height! Height must be greater than zero.");
                System.exit(1);
            }
        }

        // Find youngest and tallest friends
        int youngestIndex = 0;
        int tallestIndex = 0;

        for (int i = 1; i < friends.length; i++) {

            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }

            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        // Display results
        System.out.println("\nYoungest Friend:");
        System.out.println(friends[youngestIndex] + " (Age: " + ages[youngestIndex] + ")");

        System.out.println("\nTallest Friend:");
        System.out.println(friends[tallestIndex] + " (Height: " + heights[tallestIndex] + ")");

        sc.close();
    }
}