
package com.capgemini.training.methods.level3practiceprograms;

/**
 * Generates heights of 11 football players and calculates
 * the shortest, tallest, and mean height.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Arrays;

public class FootballTeamHeights {

    public static int findSum(int[] heights) {

        int sum = 0;

        for (int height : heights) {
            sum += height;
        }

        return sum;
    }

    public static double findMean(int[] heights) {

        int sum = findSum(heights);

        return (double) sum / heights.length;
    }

    public static int findShortest(int[] heights) {

        int shortest = heights[0];

        for (int height : heights) {
            if (height < shortest) {
                shortest = height;
            }
        }

        return shortest;
    }

    public static int findTallest(int[] heights) {

        int tallest = heights[0];

        for (int height : heights) {
            if (height > tallest) {
                tallest = height;
            }
        }

        return tallest;
    }

    public static void main(String[] args) {

        int[] heights = new int[11];

        for (int i = 0; i < heights.length; i++) {
            heights[i] = (int) (Math.random() * 101) + 150;
        }

        System.out.println("Football Team Player Heights:");
        System.out.println(Arrays.toString(heights));

        System.out.println("\nTotal Height: " + findSum(heights) + " cm");

        System.out.printf("Mean Height: %.2f cm%n", findMean(heights));

        System.out.println("Shortest Height: "
                + findShortest(heights) + " cm");

        System.out.println("Tallest Height: "
                + findTallest(heights) + " cm");
    }
}
