import java.util.HashMap;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 3: Spiral Memory";

    public static void main(String[] args) {
        // Get the input
        int input = Library.getInt(args);

        // The answer to the problem
        int part1 = -1;
        int part2 = 1;

        // Part 1 finds the steps from the input square to square 1
        // The highest root of a square lower than input
        int lower = (int) Math.sqrt(input);
        // The radius of the square
        int steps = lower / 2;
        // The square
        int pow = lower * lower;
        if (lower % 2 == 1) {
            // Bottom right corner
            if (pow == input) {
                part1 = steps * 2;
            }
            // Move it out one square
            ++steps;
        } else {
            // One right from the top left corner
            if (pow == input) {
                part1 = steps * 2 - 1;
            }
            // Move to the top left corner
            ++pow;
        }
        if (part1 == -1) {
            int sideLength = steps * 2;
            // Calculate the closest distance from a corner to the input
            int dist = Math.min(input - pow,
                    Math.min(Math.abs(sideLength + pow - input), pow + sideLength * 2 - input));
            // Return the distance from input to 1
            part1 = steps + sideLength / 2 - dist;
        }

        // Part 2 finds the first square with value greater than the input
        // The starting position
        int x = 0;
        int y = 0;
        // The radius of the current square
        int side = 1;
        // The hashmap of location values, used for Part 2
        HashMap<ArrayState, Integer> hash = new HashMap<>();
        // Add the starting position's value
        hash.put(new ArrayState(new int[] { 0, 0 }), 1);

        // Continue until the value is found
        while (part2 <= input) {
            // Go right
            for (int j = 0; j < side && part2 <= input; ++j) {
                ++x;
                part2 = sumNeighbors(x, y, hash);
            }
            // Go up
            for (int j = 0; j < side && part2 <= input; ++j) {
                ++y;
                part2 = sumNeighbors(x, y, hash);
            }
            ++side;
            // Go left
            for (int j = 0; j < side && part2 <= input; ++j) {
                --x;
                part2 = sumNeighbors(x, y, hash);
            }
            // Go down
            for (int j = 0; j < side && part2 <= input; ++j) {
                --y;
                part2 = sumNeighbors(x, y, hash);
            }
            ++side;
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    /**
     * Gets a sum of all of the square's neighbors, then saves that sum to the {@code HashMap}.
     * 
     * @param x    the x position of the square
     * @param y    the y position of the square
     * @param hash the map of all the squares' values
     * @return the sum of all the square's neighbors
     */
    private static int sumNeighbors(int x, int y, HashMap<ArrayState, Integer> hash) {
        ArrayState state = new ArrayState(new int[] { x, y });
        // The sum of all neighbors
        int sum = state.getAdjacent(true).stream().map(s -> hash.getOrDefault(s, 0))
                .mapToInt(Integer::intValue).sum();
        // Save the value
        hash.put(state, sum);
        // Return the sum
        return sum;
    }
}