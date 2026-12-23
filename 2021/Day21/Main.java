import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 21: Dirac Dice";

    public static void main(String[] args) {
        // Take in the input
        int[] input = Library.getIntArray(args);

        // Part 1 finds the winner using a preset die of 1-100
        // Get each player's starting position
        int[] pos = { input[1] - 1, input[3] - 1 };
        int[] score = new int[2];
        // The number of rolls so far
        int numRolls = 0;
        // Continue until a player has won
        for (int k = 0; score[0] < 1000 && score[1] < 1000; ++k) {
            // The total roll for the player
            int roll = 0;
            for (int i = 0; i < 3; ++i) {
                // Perform three rolls and add their value
                roll += numRolls % 100 + 1;
                ++numRolls;
            }
            // Change the player's position
            pos[k % 2] = (pos[k % 2] + roll) % 10;
            // Add to the score
            score[k % 2] += pos[k % 2] + 1;
        }

        int part1 = Math.min(score[0], score[1]) * numRolls;

        // Part 2 finds the player that wins in the most universes
        // The number of universes each player has won in
        long[] wins = new long[2];

        // This solution uses a finite state machine, as each game can only be in one of 44100
        // states: each position between 1 and 10 and each score between 0 and 20 for both
        // players
        // i = p1Pos + p2Pos*10 + p1Score*100 + p2Score*2100
        long[] universes = new long[44100];
        // Add the starting state (both scores start at 0)
        ++universes[input[1] + input[3] * 10 - 11];

        // Every turn, a player's possible roll set are the same
        int[] rolls = { 0, 0, 0, 1, 3, 6, 7, 6, 3, 1 };

        // Continue until all universes have been decided
        for (int k = 0; Library.max(universes) != 0; ++k) {
            // Create a new set of universes
            long[] newUniverses = new long[44100];
            // Loop through every active universe
            for (int i = 0; i < universes.length; ++i) {
                if (universes[i] == 0) {
                    continue;
                }
                // Loop through every roll total
                for (int j = 3; j < rolls.length; ++j) {
                    // Get player 1's new position and score
                    int newPos = ((k % 2 == 0 ? i : i / 10) + j) % 10;
                    int newScore = (k % 2 == 0 ? i / 100 % 21 : i / 2100) + newPos + 1;

                    // If player 1 wins
                    if (newScore >= 21) {
                        // Add all active universes in this state (times the new ones created)
                        wins[k % 2] += universes[i] * rolls[j];
                    } else {
                        // Otherwise, move all those universes to the new state
                        int newUniverse = k % 2 == 0
                                ? newPos + i / 10 % 10 * 10 + newScore * 100 + i / 2100 * 2100
                                : i % 10 + newPos * 10 + i / 100 % 21 * 100 + newScore * 2100;
                        newUniverses[newUniverse] += universes[i] * rolls[j];
                    }
                }
            }
            universes = newUniverses;
        }

        long part2 = Math.max(wins[0], wins[1]);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}