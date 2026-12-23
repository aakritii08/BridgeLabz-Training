package com.capgemini.training.programmingelement.level1practiceprograms;

/**
 * Calculates profit amount and profit percentage.
 *
 * @author Aakriti
 * @since 22-12-2026
 */
public class ProfitLoss {

    public static void main(String[] args) {

        double costPrice = 129;
        double sellingPrice = 191;

        double profit = sellingPrice - costPrice;
        double profitPercentage = (profit / costPrice) * 100;

        System.out.println("Cost Price: " + costPrice
                + "\nSelling Price: " + sellingPrice
                + "\nProfit: " + profit
                + "\nProfit Percentage: " + profitPercentage + "%");
    }
}