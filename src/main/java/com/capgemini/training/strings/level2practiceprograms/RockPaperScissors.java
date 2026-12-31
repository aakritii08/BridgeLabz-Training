
package com.capgemini.training.strings.level2practiceprograms;

/**
 * Program to play Rock-Paper-Scissors between
 * the user and computer and display game statistics.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    // Generate computer choice
    public static int generateComputerChoice(Random random) {
        return random.nextInt(3);
    }

    // Convert choice number into its name
    public static String getChoiceName(int choice) {

        if (choice == 0) {
            return "Rock";
        } else if (choice == 1) {
            return "Paper";
        } else {
            return "Scissors";
        }
    }

    // Determine winner
    public static String findWinner(int user, int computer) {

        if (user == computer) {
            return "Draw";
        }

        if ((user == 0 && computer == 2)
                || (user == 1 && computer == 0)
                || (user == 2 && computer == 1)) {
            return "User";
        }

        return "Computer";
    }

    // Play multiple games and store results
    public static String[][] playGames(int numberOfGames, Scanner sc) {

        Random random = new Random();

        String[][] results = new String[numberOfGames][4];

        for (int i = 0; i < numberOfGames; i++) {

            System.out.println("\nGame " + (i + 1));
            System.out.println("0. Rock");
            System.out.println("1. Paper");
            System.out.println("2. Scissors");

            System.out.print("Enter your choice: ");
            int userChoice = sc.nextInt();

            while (userChoice < 0 || userChoice > 2) {
                System.out.print("Invalid choice. Enter 0, 1 or 2: ");
                userChoice = sc.nextInt();
            }

            int computerChoice = generateComputerChoice(random);

            String winner = findWinner(userChoice, computerChoice);

            results[i][0] = String.valueOf(i + 1);
            results[i][1] = getChoiceName(userChoice);
            results[i][2] = getChoiceName(computerChoice);
            results[i][3] = winner;

            System.out.println("Your choice: " + results[i][1]);
            System.out.println("Computer choice: " + results[i][2]);
            System.out.println("Winner: " + winner);
        }

        return results;
    }

    // Display game statistics
    public static void displayStatistics(String[][] results) {

        int userWins = 0;
        int computerWins = 0;
        int draws = 0;

        System.out.println("\nGame Summary");
        System.out.println("---------------------------------------------");
        System.out.println("Game\tUser\t\tComputer\tResult");

        for (int i = 0; i < results.length; i++) {

            System.out.println(
                    results[i][0] + "\t"
                            + results[i][1] + "\t\t"
                            + results[i][2] + "\t\t"
                            + results[i][3]
            );

            if (results[i][3].equals("User")) {
                userWins++;
            } else if (results[i][3].equals("Computer")) {
                computerWins++;
            } else {
                draws++;
            }
        }

        double userPercentage = (userWins * 100.0) / results.length;
        double computerPercentage = (computerWins * 100.0) / results.length;

        System.out.println("\nStatistics");
        System.out.println("User Wins: " + userWins);
        System.out.println("Computer Wins: " + computerWins);
        System.out.println("Draws: " + draws);
        System.out.printf("User Win Percentage: %.2f%%%n", userPercentage);
        System.out.printf("Computer Win Percentage: %.2f%%%n", computerPercentage);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of games: ");
        int numberOfGames = sc.nextInt();

        while (numberOfGames <= 0) {
            System.out.print("Enter a positive number of games: ");
            numberOfGames = sc.nextInt();
        }

        String[][] results = playGames(numberOfGames, sc);

        displayStatistics(results);

        sc.close();
    }
}
