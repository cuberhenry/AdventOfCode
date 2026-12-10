import java.util.ArrayList;
import java.util.Collections;

import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 10: Adapter Array";

    public static void main(String[] args) {
        // Take in the input
        int[] input = Library.getIntArray(args);
        // All of the joltage values
        ArrayList<Integer> adapters = new ArrayList<>();
        for (int joltage : input) {
            adapters.add(joltage);
        }
        // The wall plug
        adapters.add(0);
        Collections.sort(adapters);
        // Your device's built-in adapter
        adapters.add(adapters.getLast() + 3);

        // Part 1 finds the differences in joltage adapters
        // The number of changes by one
        int ones = 0;
        // The number of changes by three
        int threes = 0;
        // Loop through every adjacent adapter pair
        for (int i = 1; i < adapters.size(); ++i) {
            // Calculate the difference and record it
            int diff = adapters.get(i) - adapters.get(i - 1);
            if (diff == 1) {
                ++ones;
            } else if (diff == 3) {
                ++threes;
            }
        }

        int part1 = ones * threes;

        // Part 2 finds the number of possible adapter arrangements
        // The number of arrangements starting at each adapter
        long[] arrangements = new long[adapters.size()];
        // The last adapter can only be plugged into the device
        arrangements[arrangements.length - 2] = 1;
        // The second-to-last adapter can only plug into the last
        arrangements[arrangements.length - 3] = 1;
        // For each adapter before the second-to-last
        for (int i = arrangements.length - 4; i >= 0; --i) {
            // For each adapter that it can plug into
            for (int j = 1; j <= 3; ++j) {
                if (adapters.get(i + j) <= adapters.get(i) + 3) {
                    // Add all the possible arrangements
                    arrangements[i] += arrangements[i + j];
                } else {
                    break;
                }
            }
        }

        long part2 = arrangements[0];

        // Print the answer
        Library.print(part1, part2, name);
    }
}