import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Stack;

import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 22: Crab Combat";

    public static void main(String args[]) {
        String[] input = Library.getStringArray(args, "\n\n");
        // Each player's deck
        ArrayDeque<Integer> player1 = new ArrayDeque<>();
        ArrayDeque<Integer> player2 = new ArrayDeque<>();

        // Take in the two decks
        input[0] = input[0].substring(input[0].indexOf('\n') + 1);
        for (int num : Library.intSplit(input[0], "\n")) {
            player1.add(num);
        }
        input[1] = input[1].substring(input[1].indexOf('\n') + 1);
        for (int num : Library.intSplit(input[1], "\n")) {
            player2.add(num);
        }

        // Make a copy for part 2
        ArrayDeque<Integer> player1Copy = player1.clone();
        ArrayDeque<Integer> player2Copy = player2.clone();

        // Part 1 finds the score of the winner after a normal game
        // Continue until a player has lost the game
        while (!player1.isEmpty() && !player2.isEmpty()) {
            // Compare the top two cards
            int card1 = player1.remove();
            int card2 = player2.remove();

            // The winner gets both cards
            if (card1 > card2) {
                player1.add(card1);
                player1.add(card2);
            } else {
                player2.add(card2);
                player2.add(card1);
            }
        }

        // Only the score matters, not who won
        player1.addAll(player2);

        // Calculate the score
        long part1 = 0;
        for (int i = 1; !player1.isEmpty(); ++i) {
            part1 += player1.removeLast() * i;
        }

        // Part 2 finds the score of the winner after a recursive game
        // Stacks used for recursive games
        Stack<ArrayDeque<Integer>> recursive = new Stack<>();
        Stack<HashSet<String>> historyStack = new Stack<>();
        // History to get out of an infinite loop
        HashSet<String> history = new HashSet<>();

        // Reset the decks
        player1 = player1Copy;
        player2 = player2Copy;

        // Continue until a player has lost on the outermost game
        while (!(player1.isEmpty() || player2.isEmpty()) || !recursive.isEmpty()) {
            // Infinite loop failsafe
            if (history.contains(player1.toString() + player2)) {
                // Force player 2 to lose
                player2.clear();
            } else {
                // Add for future checks
                history.add(player1.toString() + player2);
            }

            // Player 2 wins
            if (player1.isEmpty()) {
                // Back out one
                player2 = recursive.pop();
                player1 = recursive.pop();
                // Place the winner's cards
                player2.add(player2.remove());
                player2.add(player1.remove());
                history = historyStack.pop();
                // Player 1 wins
            } else if (player2.isEmpty()) {
                // Back out one
                player2 = recursive.pop();
                player1 = recursive.pop();
                // Place the winner's cards
                player1.add(player1.remove());
                player1.add(player2.remove());
                history = historyStack.pop();
                // If both player's have at least as many cards as the card shown
            } else if (player1.peek() < player1.size() && player2.peek() < player2.size()) {
                // Save the current game
                recursive.push(player1);
                recursive.push(player2);

                // Move into a new recursive game
                player1 = player1.clone();
                int card1 = player1.remove();
                player2 = player2.clone();
                int card2 = player2.remove();

                // Ensure each deck is only as large as their card
                while (player1.size() > card1) {
                    player1.removeLast();
                }
                while (player2.size() > card2) {
                    player2.removeLast();
                }

                // Save the history and start anew
                historyStack.add(history);
                history = new HashSet<>();
            } else {
                // Compare the cards as normal
                int card1 = player1.remove();
                int card2 = player2.remove();
                if (card1 > card2) {
                    player1.add(card1);
                    player1.add(card2);
                } else {
                    player2.add(card2);
                    player2.add(card1);
                }
            }
        }

        // Only the score matters, not who won
        player1.addAll(player2);

        // Calculate the score
        long part2 = 0;
        for (int i = 1; !player1.isEmpty(); ++i) {
            part2 += player1.removeLast() * i;
        }

        // Print the answer
        Library.print(part1, part2, name);
    }
}