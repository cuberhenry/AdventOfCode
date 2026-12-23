import java.util.PriorityQueue;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 9: Explosives in Cyberspace";

    public static void main(String[] args) {
        // Take in the entire input
        String file = Library.getString(args);
        // The length of the decompressed file
        long part1 = 0;
        long part2 = 0;
        // The list of all currently active multipliers
        PriorityQueue<ArrayState> multipliers = new PriorityQueue<>();
        int ignore = 0;
        // The current value of all multipliers
        long multiplier = 1;

        // Loop through every character in the input file
        for (int i = 0; i < file.length(); ++i) {
            // Remove expired multipliers
            while (!multipliers.isEmpty() && multipliers.peek().getArray()[0] < i) {
                multiplier /= multipliers.remove().getArray()[1];
            }
            // If it's a marker
            if (file.charAt(i) == '(') {
                int endIndex = file.indexOf(')', i);
                int[] marker = Library.intSplit(file.substring(i, endIndex));
                i = endIndex;

                if (ignore < i) {
                    // Skip the repeated characters
                    ignore = i + marker[0];
                    // Increase the length
                    part1 += marker[0] * marker[1];
                }

                // Add the multiplier to the list
                marker[0] += i;
                multipliers.add(new ArrayState(marker));
                // Increase the multiplier
                multiplier *= marker[1];
            } else {
                // Increase the length
                if (ignore < i) {
                    ++part1;
                }

                part2 += multiplier;
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}