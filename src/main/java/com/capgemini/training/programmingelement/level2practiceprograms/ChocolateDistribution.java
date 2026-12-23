package com.capgemini.training.programmingelement.level2practiceprograms;

import java.util.Scanner;

/**
 * Calculates the number of chocolates each child receives
 * and the remaining chocolates.
 *
 * @author Aakriti
 * @since 22-12-2026
 */
public class ChocolateDistribution {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of chocolates: ");
        int numberOfChocolates = input.nextInt();

        System.out.print("Enter number of children: ");
        int numberOfChildren = input.nextInt();

        int chocolatesPerChild = numberOfChocolates / numberOfChildren;
        int remainingChocolates = numberOfChocolates % numberOfChildren;

        System.out.println("The number of chocolates each child gets is "
                + chocolatesPerChild
                + " and the number of remaining chocolates are "
                + remainingChocolates);

        input.close();
    }
}