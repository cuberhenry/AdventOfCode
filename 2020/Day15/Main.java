import java.util.HashMap;

import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 15: Rambunctious Recitation";

    public static void main(String[] args) {
        // Take in the starting numbers
        int[] starting = Library.getIntArray(args, ",");
        // When each number was last spoken
        HashMap<Integer, Integer> history = new HashMap<>();
        // The current turn
        int turn;

        // Add each number except the last to history
        for (turn = 0; turn < starting.length - 1; ++turn) {
            history.put(starting[turn], turn);
        }
        // Save the last number without putting it in history
        int lastNum = starting[turn];
        ++turn;

        // Part 1 finds the 2020th number spoken
        int part1 = 0;
        // Part 2 finds the 30000000th number spoken
        // Continue until the 30000000th turn
        for (; turn < 30000000; ++turn) {
            // Save the 2020th number
            if (turn == 2020) {
                part1 = lastNum;
            }
            // If the number was spoken before
            if (history.containsKey(lastNum)) {
                // Find the difference
                int diff = turn - 1 - history.get(lastNum);
                // Record the new most recent turn
                history.put(lastNum, turn - 1);
                // Say the difference
                lastNum = diff;
            } else {
                // Otherwise, add it to history and say 0
                history.put(lastNum, turn - 1);
                lastNum = 0;
            }
        }

        int part2 = lastNum;

        // Print the answer
        Library.print(part1, part2, name);
    }
}