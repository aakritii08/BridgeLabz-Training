package com.capgemini.training.programmingelement.level1practiceprograms;

/**
 * Calculates how many pens each student receives and how many remain.
 *
 * @author Aakriti
 * @since 22-12-2026
 */
public class PenDistribution {

    public static void main(String[] args) {

        int totalPens = 14;
        int numberOfStudents = 3;

        int pensPerStudent = totalPens / numberOfStudents;
        int remainingPens = totalPens % numberOfStudents;

        System.out.println("Pens per student: " + pensPerStudent);
        System.out.println("Remaining pens: " + remainingPens);
    }
}