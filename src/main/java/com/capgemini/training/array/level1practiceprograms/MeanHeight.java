package com.capgemini.training.array.level1practiceprograms;

/**
 * Calculates the mean height of 11 football players.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class MeanHeight {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalPlayers = 11;
        double[] heights = new double[totalPlayers];

        double totalHeight = 0;
        double meanHeight;

        // Input heights of football players
        for (int i = 0; i < heights.length; i++) {

            System.out.print("Enter height of player " + (i + 1) + ": ");

            if (!sc.hasNextDouble()) {
                System.err.println("Invalid input! Please enter a valid height.");
                System.exit(1);
            }

            heights[i] = sc.nextDouble();

            if (heights[i] <= 0) {
                System.err.println("Invalid height! Height must be greater than zero.");
                System.exit(1);
            }

            totalHeight = totalHeight + heights[i];
        }

        // Calculate mean height
        meanHeight = totalHeight / heights.length;

        // Display mean height
        System.out.println("\nMean height of 11 football players: " + meanHeight);

        sc.close();
    }
}