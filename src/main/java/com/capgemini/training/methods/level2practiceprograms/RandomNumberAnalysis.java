
package com.capgemini.training.methods.level2practiceprograms;

/**
 * Generates random four-digit numbers and calculates their average,
 * minimum, and maximum values.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Arrays;

public class RandomNumberAnalysis {

    public int[] generate4DigitRandomArray(int size) {

        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            numbers[i] = (int) (Math.random() * 9000) + 1000;
        }

        return numbers;
    }

    public double[] findAverageMinMax(int[] numbers) {

        double sum = 0;
        int minimum = numbers[0];
        int maximum = numbers[0];

        for (int i = 0; i < numbers.length; i++) {

            sum = sum + numbers[i];

            minimum = Math.min(minimum, numbers[i]);
            maximum = Math.max(maximum, numbers[i]);
        }

        double average = sum / numbers.length;

        return new double[]{average, minimum, maximum};
    }

    public static void main(String[] args) {

        RandomNumberAnalysis analysis = new RandomNumberAnalysis();

        int[] numbers = analysis.generate4DigitRandomArray(5);

        System.out.println("Generated random numbers:");
        System.out.println(Arrays.toString(numbers));

        double[] results = analysis.findAverageMinMax(numbers);

        System.out.println("\nAverage: " + results[0]);
        System.out.println("Minimum: " + results[1]);
        System.out.println("Maximum: " + results[2]);
    }
}
