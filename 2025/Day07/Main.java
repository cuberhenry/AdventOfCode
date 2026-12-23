import java.util.HashMap;
import java.util.Map.Entry;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 7: Laboratories";

    public static void main(String[] args) {
        char[][] input = Library.getCharMatrix(args);

        // The answer to the problem
        int part1 = 0;
        long part2 = 0;

        // The amount of timelines each x position currently represents
        HashMap<Integer, Long> timelines = new HashMap<>();

        // Find the starting position
        for (int i = 0; i < input[0].length; ++i) {
            if (input[0][i] == 'S') {
                timelines.put(i, 1L);
                break;
            }
        }

        // The current y position
        int y = 1;
        // Continue until hitting the bottom of the
        while (y < input.length) {
            // A new map of timelines based on the new y level
            HashMap<Integer, Long> newTimelines = new HashMap<>();

            // Loop through each x position
            for (Entry<Integer, Long> entry : timelines.entrySet()) {
                // If it's a splitter
                if (input[y][entry.getKey()] == '^') {
                    // Part 1 finds the number of splitters hit
                    ++part1;
                    // Add the number of timelines to the x position to the left
                    if (newTimelines.containsKey(entry.getKey() - 1)) {
                        newTimelines.put(entry.getKey() - 1,
                                newTimelines.get(entry.getKey() - 1) + entry.getValue());
                    } else {
                        newTimelines.put(entry.getKey() - 1, entry.getValue());
                    }
                    // Add the number of timelines to the x position to the right
                    if (newTimelines.containsKey(entry.getKey() + 1)) {
                        newTimelines.put(entry.getKey() + 1,
                                newTimelines.get(entry.getKey() + 1) + entry.getValue());
                    } else {
                        newTimelines.put(entry.getKey() + 1, entry.getValue());
                    }
                } else {
                    // Add the number of timelines to the current position
                    if (newTimelines.containsKey(entry.getKey())) {
                        newTimelines.put(entry.getKey(),
                                newTimelines.get(entry.getKey()) + entry.getValue());
                    } else {
                        newTimelines.put(entry.getKey(), entry.getValue());
                    }
                }
            }

            // Pass the new timelines on
            timelines = newTimelines;
            // Move down one
            ++y;
        }

        // Part 2 finds the number of timelines
        for (long value : timelines.values()) {
            part2 += value;
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}