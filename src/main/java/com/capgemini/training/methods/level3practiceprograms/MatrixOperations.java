
package com.capgemini.training.methods.level3practiceprograms;

/**
 * Performs matrix addition, subtraction, multiplication,
 * transpose, determinant, and inverse operations.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Arrays;

public class MatrixOperations {

    // Generate a random matrix
    public static int[][] createRandomMatrix(int rows, int cols) {

        int[][] matrix = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = (int) (Math.random() * 9) + 1;
            }
        }

        return matrix;
    }

    // Display integer matrix
    public static void displayMatrix(int[][] matrix) {

        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }

    // Display decimal matrix
    public static void displayMatrix(double[][] matrix) {

        for (double[] row : matrix) {
            for (double value : row) {
                System.out.printf("%10.2f", value);
            }
            System.out.println();
        }
    }

    // Matrix addition
    public static int[][] addMatrices(int[][] a, int[][] b) {

        int rows = a.length;
        int cols = a[0].length;

        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }

        return result;
    }

    // Matrix subtraction
    public static int[][] subtractMatrices(int[][] a, int[][] b) {

        int rows = a.length;
        int cols = a[0].length;

        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = a[i][j] - b[i][j];
            }
        }

        return result;
    }

    // Matrix multiplication
    public static int[][] multiplyMatrices(int[][] a, int[][] b) {

        int[][] result = new int[a.length][b[0].length];

        for (int i = 0; i < a.length; i++) {

            for (int j = 0; j < b[0].length; j++) {

                for (int k = 0; k < b.length; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        return result;
    }

    // Transpose of a matrix
    public static int[][] transposeMatrix(int[][] matrix) {

        int rows = matrix.length;
        int cols = matrix[0].length;

        int[][] transpose = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }

        return transpose;
    }

    // Determinant of a 2x2 matrix
    public static int findDeterminant2x2(int[][] matrix) {

        return matrix[0][0] * matrix[1][1]
                - matrix[0][1] * matrix[1][0];
    }

    // Convert integer matrix into double matrix
    public static double[][] convertToDouble(int[][] matrix) {

        double[][] result = new double[matrix.length][matrix[0].length];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                result[i][j] = matrix[i][j];
            }
        }

        return result;
    }

    // Determinant of a 3x3 matrix
    public static double findDeterminant3x3(double[][] matrix) {

        double a = matrix[0][0];
        double b = matrix[0][1];
        double c = matrix[0][2];

        double d = matrix[1][0];
        double e = matrix[1][1];
        double f = matrix[1][2];

        double g = matrix[2][0];
        double h = matrix[2][1];
        double i = matrix[2][2];

        return a * (e * i - f * h)
                - b * (d * i - f * g)
                + c * (d * h - e * g);
    }

    // Inverse of a 2x2 matrix
    public static double[][] findInverse2x2(int[][] matrix) {

        double determinant = findDeterminant2x2(matrix);

        if (determinant == 0) {
            return null;
        }

        double[][] inverse = new double[2][2];

        inverse[0][0] = matrix[1][1] / determinant;
        inverse[0][1] = -matrix[0][1] / determinant;
        inverse[1][0] = -matrix[1][0] / determinant;
        inverse[1][1] = matrix[0][0] / determinant;

        return inverse;
    }

    // Inverse of a 3x3 matrix using the adjugate method
    public static double[][] findInverse3x3(double[][] matrix) {

        double determinant = findDeterminant3x3(matrix);

        if (Math.abs(determinant) < 1e-9) {
            return null;
        }

        double[][] cofactors = new double[3][3];

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                double[][] minor = new double[2][2];

                int rowIndex = 0;

                for (int row = 0; row < 3; row++) {

                    if (row == i) {
                        continue;
                    }

                    int colIndex = 0;

                    for (int col = 0; col < 3; col++) {

                        if (col == j) {
                            continue;
                        }

                        minor[rowIndex][colIndex] = matrix[row][col];
                        colIndex++;
                    }

                    rowIndex++;
                }

                double minorDeterminant =
                        minor[0][0] * minor[1][1]
                                - minor[0][1] * minor[1][0];

                cofactors[i][j] =
                        Math.pow(-1, i + j) * minorDeterminant;
            }
        }

        // Transpose the cofactor matrix to get the adjugate
        double[][] inverse = new double[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                inverse[i][j] = cofactors[j][i] / determinant;
            }
        }

        return inverse;
    }

    public static void main(String[] args) {

        // Generate two 2x2 matrices
        int[][] matrixA = createRandomMatrix(2, 2);
        int[][] matrixB = createRandomMatrix(2, 2);

        System.out.println("Matrix A:");
        displayMatrix(matrixA);

        System.out.println("\nMatrix B:");
        displayMatrix(matrixB);

        System.out.println("\nAddition of A and B:");
        displayMatrix(addMatrices(matrixA, matrixB));

        System.out.println("\nSubtraction of A and B:");
        displayMatrix(subtractMatrices(matrixA, matrixB));

        System.out.println("\nMultiplication of A and B:");
        displayMatrix(multiplyMatrices(matrixA, matrixB));

        System.out.println("\nTranspose of Matrix A:");
        displayMatrix(transposeMatrix(matrixA));

        System.out.println("\nDeterminant of Matrix A: "
                + findDeterminant2x2(matrixA));

        System.out.println("\nInverse of Matrix A:");

        double[][] inverse2x2 = findInverse2x2(matrixA);

        if (inverse2x2 == null) {
            System.out.println("Inverse does not exist.");
        } else {
            displayMatrix(inverse2x2);
        }

        // Generate a non-singular 3x3 matrix
        int[][] matrixC;

        do {
            matrixC = createRandomMatrix(3, 3);
        } while (findDeterminant3x3(convertToDouble(matrixC)) == 0);

        double[][] doubleMatrixC = convertToDouble(matrixC);

        System.out.println("\nMatrix C (3x3):");
        displayMatrix(matrixC);

        System.out.println("\nDeterminant of Matrix C: "
                + findDeterminant3x3(doubleMatrixC));

        System.out.println("\nInverse of Matrix C:");

        double[][] inverse3x3 = findInverse3x3(doubleMatrixC);

        if (inverse3x3 == null) {
            System.out.println("Inverse does not exist.");
        } else {
            displayMatrix(inverse3x3);
        }
    }
}