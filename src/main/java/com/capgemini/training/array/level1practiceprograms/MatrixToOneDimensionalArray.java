package com.capgemini.training.array.level1practiceprograms;

/**
 * Accepts a matrix and copies its elements into a one-dimensional array.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class MatrixToOneDimensionalArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input number of rows
        System.out.print("Enter number of rows: ");

        if (!sc.hasNextInt()) {
            System.err.println("Invalid input! Please enter an integer.");
            System.exit(1);
        }

        int rows = sc.nextInt();

        if (rows <= 0) {
            System.err.println("Invalid input! Number of rows must be positive.");
            System.exit(1);
        }

        // Input number of columns
        System.out.print("Enter number of columns: ");

        if (!sc.hasNextInt()) {
            System.err.println("Invalid input! Please enter an integer.");
            System.exit(1);
        }

        int columns = sc.nextInt();

        if (columns <= 0) {
            System.err.println("Invalid input! Number of columns must be positive.");
            System.exit(1);
        }

        int[][] matrix = new int[rows][columns];
        int[] oneDimensionalArray = new int[rows * columns];

        // Input matrix elements
        System.out.println("\nEnter matrix elements:");

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {

                System.out.print("Enter element [" + i + "][" + j + "]: ");

                if (!sc.hasNextInt()) {
                    System.err.println("Invalid input! Please enter an integer.");
                    System.exit(1);
                }

                matrix[i][j] = sc.nextInt();
            }
        }

        // Copy 2D array elements into 1D array
        int index = 0;

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {

                oneDimensionalArray[index] = matrix[i][j];
                index++;
            }
        }

        // Display 2D matrix
        System.out.println("\nOriginal 2D Matrix:");

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }

            System.out.println();
        }

        // Display 1D array
        System.out.println("\nCopied 1D Array:");

        for (int i = 0; i < oneDimensionalArray.length; i++) {
            System.out.print(oneDimensionalArray[i] + " ");
        }

        sc.close();
    }
}