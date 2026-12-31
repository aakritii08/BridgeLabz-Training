
package com.capgemini.training.strings.level3practiceprograms;

/**
 * Program to create, shuffle and distribute a deck of cards
 * among players.
 *
 * @author Aakriti
 * @since 29-12-2026
 */

import java.util.Scanner;
import java.util.Random;

public class DeckOfCards {

    // Initialize the deck of 52 cards
    public static String[] initializeDeck() {

        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};

        String[] ranks = {
                "2", "3", "4", "5", "6", "7", "8",
                "9", "10", "Jack", "Queen", "King", "Ace"
        };

        String[] deck = new String[52];

        int index = 0;

        for (int i = 0; i < suits.length; i++) {

            for (int j = 0; j < ranks.length; j++) {

                deck[index] = ranks[j] + " of " + suits[i];
                index++;
            }
        }

        return deck;
    }

    // Shuffle the deck using Fisher-Yates algorithm
    public static void shuffleDeck(String[] deck) {

        Random random = new Random();

        for (int i = deck.length - 1; i > 0; i--) {

            int randomIndex = random.nextInt(i + 1);

            String temp = deck[i];
            deck[i] = deck[randomIndex];
            deck[randomIndex] = temp;
        }
    }

    // Distribute cards equally among players
    public static void distributeCards(
            String[] deck, int numberOfPlayers) {

        int cardsPerPlayer = deck.length / numberOfPlayers;

        for (int player = 0; player < numberOfPlayers; player++) {

            System.out.println("\nPlayer " + (player + 1) + ":");

            for (int card = 0; card < cardsPerPlayer; card++) {

                int index = player * cardsPerPlayer + card;

                System.out.println(deck[index]);
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of players: ");
        int numberOfPlayers = sc.nextInt();

        if (numberOfPlayers <= 0 || numberOfPlayers > 52
                || 52 % numberOfPlayers != 0) {

            System.out.println(
                    "Invalid number of players. "
                            + "Choose a number that divides 52 equally."
            );

        } else {

            String[] deck = initializeDeck();

            shuffleDeck(deck);

            System.out.println("\nCards distributed:");

            distributeCards(deck, numberOfPlayers);
        }

        sc.close();
    }
}
