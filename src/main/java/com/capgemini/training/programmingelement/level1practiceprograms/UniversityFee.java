package com.capgemini.training.programmingelement.level1practiceprograms;

/**
 * Calculates the discount and final university course fee.
 *
 * @author Aakriti
 * @since 22-12-2026
 */
public class UniversityFee {

    public static void main(String[] args) {

        double courseFee = 125000;
        double discountPercent = 10;

        double discountAmount = (courseFee * discountPercent) / 100;
        double finalFee = courseFee - discountAmount;

        System.out.println("Course Fee: INR " + courseFee);
        System.out.println("Discount: INR " + discountAmount);
        System.out.println("Final Fee: INR " + finalFee);
    }
}