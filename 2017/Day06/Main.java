import java.util.HashMap;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 6: Memory Reallocation";

    public static void main(String[] args) {
        // Take in the input and split
        int[] blocks = Library.getIntArray(args);
        // All previous states with the number of cycles to get there
        HashMap<ArrayState, Integer> history = new HashMap<>();

        // The current state
        ArrayState state = new ArrayState(blocks);
        // Continue until a duplicate is found
        while (!history.containsKey(state)) {
            // Add the current state
            history.put(state, history.size());

            // The index of the largest block
            int index = Library.maxIndex(blocks);
            // Reset the largest block
            int max = blocks[index];
            blocks[index] = 0;

            // Redistribute that maximum value starting at the next block
            for (int i = 1; i <= blocks.length; ++i) {
                blocks[(index + i) % blocks.length] += max / blocks.length
                        + (max % blocks.length >= i ? 1 : 0);
            }

            // New state
            state = new ArrayState(blocks);
        }

        // Part 1 finds the number of cycles before an infinite loop is found
        int part1 = history.size();
        // Part 2 finds the number of cycles within the infinite loop
        int part2 = part1 - history.get(state);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}