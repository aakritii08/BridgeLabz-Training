package com.capgemini.training.methods.level1practiceprograms;

/**
 * Calculates chocolate distribution among children.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Scanner;

public class ChocolateDistribution {

    // Method to calculate remaining chocolates and chocolates per child
    public static int[] findRemainderAndQuotient(int number, int divisor) {

        int remainder = number % divisor;
        int quotient = number / divisor;

        return new int[]{remainder, quotient};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of chocolates: ");
        int chocolates = sc.nextInt();

        System.out.print("Enter the number of children: ");
        int children = sc.nextInt();

        if (chocolates < 0 || children <= 0) {
            System.out.println("Please enter a valid number of chocolates and children.");
            sc.close();
            return;
        }

        int[] result = findRemainderAndQuotient(chocolates, children);

        System.out.println("Each child gets: " + result[1] + " chocolates");
        System.out.println("Remaining chocolates: " + result[0]);

        sc.close();
    }
}