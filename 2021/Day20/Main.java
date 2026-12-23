import java.util.HashSet;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 20: Trench Map";

    public static void main(String[] args) {
        // Take in the input
        String[] input = Library.getStringArray(args, "\n\n");
        // The key for which binary numbers are on or off
        String lookup = input[0];
        // Whether everything beyond the grid oscillates between on and off
        boolean oscillate = lookup.charAt(0) == '#';

        String[] split = input[1].split("\n");
        // The list of which coordinates are lit
        HashSet<ArrayState> lit = new HashSet<>();
        // The inclusive bounds of the lit coordinates
        int minX = 0;
        int minY = 0;
        int maxX = split[0].length() - 1;
        int maxY = split.length - 1;

        // Loop through each line of the starting grid
        for (int i = 0; i < split.length; ++i) {
            String line = split[i];
            // Add all of the lit coords
            for (int j = 0; j < line.length(); ++j) {
                if (line.charAt(j) == '#') {
                    lit.add(new ArrayState(j, i));
                }
            }
        }

        int part1 = 0;

        // Loop through two times
        for (int i = 0; i < 50; ++i) {
            // Part 1 counts the number of lit pixels after 2 rounds
            if (i == 2) {
                part1 = lit.size();
            }

            // Create new variables
            HashSet<ArrayState> newLit = new HashSet<>();
            int newMinX = Integer.MAX_VALUE;
            int newMaxX = Integer.MIN_VALUE;
            int newMinY = newMinX;
            int newMaxY = newMaxX;

            // Loop through every coordinate within the inclusive bounds
            for (int j = minY - 1; j <= maxY + 1; ++j) {
                for (int k = minX - 1; k <= maxX + 1; ++k) {
                    // The index to look up
                    int index = 0;
                    // Loop through each value in a 3x3 square
                    for (int l = -1; l <= 1; ++l) {
                        for (int m = -1; m <= 1; ++m) {
                            index <<= 1;
                            // Add the binary representation
                            if (lit.contains(new ArrayState(k + m, j + l))
                                    || i % 2 == 1 && oscillate && (k + m < minX || k + m > maxX
                                            || j + l < minY || j + l > maxY)) {
                                ++index;
                            }
                        }
                    }

                    // Light up the point
                    if (lookup.charAt(index) == '#') {
                        // Save the bounds
                        newMinX = Math.min(newMinX, k);
                        newMinY = Math.min(newMinY, j);
                        newMaxX = Math.max(newMaxX, k);
                        newMaxY = Math.max(newMaxY, j);
                        newLit.add(new ArrayState(k, j));
                    }
                }
            }
            // Save the new variables
            lit = newLit;
            minX = newMinX;
            maxX = newMaxX;
            minY = newMinY;
            maxY = newMaxY;
        }

        // Part 2 counts the number of lit pixels after 50 rounds
        int part2 = lit.size();

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}