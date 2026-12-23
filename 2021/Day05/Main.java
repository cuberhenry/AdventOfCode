import java.util.Arrays;
import java.util.HashSet;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 5: Hydrothermal Venture";

    public static void main(String[] args) {
        // Take in the input
        int[][] vents = Library.getIntMatrix(args);
        // All points that are on one line
        HashSet<ArrayState> unique = new HashSet<>();
        HashSet<ArrayState> unique2 = new HashSet<>();
        // All points that are on at least two lines
        HashSet<ArrayState> part1 = new HashSet<>();
        HashSet<ArrayState> part2 = new HashSet<>();

        // Loop through every line
        for (int[] vent : vents) {
            // Get the values
            int x1 = vent[0];
            int y1 = vent[1];

            int x2 = vent[2];
            int y2 = vent[3];

            if (x1 == x2 || y1 == y2) {
                for (int y = Math.min(y1, y2); y <= Math.max(y1, y2); ++y) {
                    for (int x = Math.min(x1, x2); x <= Math.max(x1, x2); ++x) {
                        ArrayState point = new ArrayState(x, y);
                        if (!unique2.add(point)) {
                            part2.add(point);
                        }
                        if (!unique.add(point)) {
                            part1.add(point);
                        }
                    }
                }
            } else {
                for (int i = 0; i <= Math.abs(x2 - x1); ++i) {
                    ArrayState point = new ArrayState(Math.min(x1, x2) + i,
                            ((x2 > x1) ^ (y2 > y1) ? (Math.max(y1, y2) - i)
                                    : (Math.min(y1, y2) + i)));
                    if (!unique2.add(point)) {
                        part2.add(point);
                    }
                }
            }
        }

        // Print the answer
        Library.print(part1.size(), part2.size(), NAME);
    }
}