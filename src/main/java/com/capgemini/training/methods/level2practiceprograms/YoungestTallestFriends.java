
package com.capgemini.training.methods.level2practiceprograms;

/**
 * Finds the youngest and tallest among three friends.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class YoungestTallestFriends {

    public static String findYoungest(String[] names, int[] ages) {

        int youngestIndex = 0;

        for (int i = 1; i < ages.length; i++) {
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }
        }

        return names[youngestIndex];
    }

    public static String findTallest(String[] names, double[] heights) {

        int tallestIndex = 0;

        for (int i = 1; i < heights.length; i++) {
            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        return names[tallestIndex];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[3];
        double[] heights = new double[3];

        for (int i = 0; i < names.length; i++) {

            System.out.print("Enter age of " + names[i] + ": ");
            ages[i] = sc.nextInt();

            System.out.print("Enter height of " + names[i] + " in cm: ");
            heights[i] = sc.nextDouble();
        }

        String youngest = findYoungest(names, ages);
        String tallest = findTallest(names, heights);

        System.out.println("\nYoungest friend: " + youngest);
        System.out.println("Tallest friend: " + tallest);

        sc.close();
    }
}
