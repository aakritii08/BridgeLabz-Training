package com.capgemini.training.array.level1practiceprograms;

/**
 * Generates multiplication tables from 6 to 9
 * and stores the results in a two-dimensional array.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

public class MultiplicationTablesSixToNine {

    public static void main(String[] args) {

        int startingNumber = 6;
        int endingNumber = 9;
        int tableLimit = 10;

        int totalTables = endingNumber - startingNumber + 1;

        int[][] tables = new int[totalTables][tableLimit];

        // Calculate and store multiplication table values
        for (int i = 0; i < tables.length; i++) {

            int tableNumber = startingNumber + i;

            for (int j = 0; j < tables[i].length; j++) {
                tables[i][j] = tableNumber * (j + 1);
            }
        }

        // Display multiplication tables
        for (int i = 0; i < tables.length; i++) {

            int tableNumber = startingNumber + i;

            System.out.println("\nMultiplication Table of " + tableNumber + ":");

            for (int j = 0; j < tables[i].length; j++) {
                System.out.println(tableNumber + " x " + (j + 1) + " = " + tables[i][j]);
            }
        }
    }
}