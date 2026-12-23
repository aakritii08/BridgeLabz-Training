package com.capgemini.training.programmingelement.level1practiceprograms;

import java.util.Scanner;

/**
 * Calculates the discount and final course fee using user input.
 *
 * @author Aakriti
 * @since 22-12-2026
 */
public class UniversityFeeUserInput {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter course fee: ");
        double courseFee = input.nextDouble();

        System.out.print("Enter discount percentage: ");
        double discountPercent = input.nextDouble();

        double discountAmount = (courseFee * discountPercent) / 100;
        double finalFee = courseFee - discountAmount;

        System.out.println("Discount Amount: INR " + discountAmount);
        System.out.println("Final Course Fee: INR " + finalFee);

        input.close();
    }
}