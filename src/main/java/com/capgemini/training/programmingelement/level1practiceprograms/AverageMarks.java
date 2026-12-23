package com.capgemini.training.programmingelement.level1practiceprograms;

/**
 * Calculates Sam's average PCM marks.
 *
 * @author Aakriti
 * @since 22-12-2026
 */
public class AverageMarks {

    public static void main(String[] args) {

        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;

        double averageMarks = (mathsMarks + physicsMarks + chemistryMarks) / 3.0;
        double percentage = averageMarks;

        System.out.println("Sam's average PCM marks: " + averageMarks);
        System.out.println("Sam's percentage: " + percentage + "%");
    }
}