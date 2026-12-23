import java.util.HashSet;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 17: Reservoir Research";

    /**
     * Every spot with clay.
     */
    private static final HashSet<ArrayState> clay = new HashSet<>();
    /**
     * Every spot with water.
     */
    private static final HashSet<ArrayState> water = new HashSet<>();

    public static void main(String[] args) {
        String[][] input = Library.getStringMatrix(args, ", |=|\\.\\.");

        // The min and max clay coordinate
        int minY = Integer.MAX_VALUE;
        int maxY = 0;

        // Loop through every line of input
        for (String[] line : input) {
            // The coordinate of the unchanging dimension
            int first = Integer.parseInt(line[1]);
            // The range of the changing dimension
            int start = Integer.parseInt(line[3]);
            int end = Integer.parseInt(line[4]);

            // Save new mins and maxes
            if (line[0].equals("y")) {
                minY = Math.min(minY, first);
                maxY = Math.max(maxY, first);
            } else {
                minY = Math.min(minY, start);
                maxY = Math.max(maxY, end);
            }

            // Loop through every spot in the range
            for (int i = start; i <= end; ++i) {
                // Add the clay
                if (line[0].equals("y")) {
                    clay.add(new ArrayState(new int[] { i, first }));
                } else {
                    clay.add(new ArrayState(new int[] { first, i }));
                }
            }
        }

        // Perform the simulation starting at the spring
        dropWater(500, minY, maxY);

        // The answer to the problem
        int part1 = water.size();
        water.retainAll(clay);
        int part2 = water.size();

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    /**
     * Simulates dropping water at a specific coordinate.
     * 
     * @param x    the x coordinate to drop water from
     * @param y    the y coordinate to drop water from
     * @param maxY the lowest y coordinate to pay attention to
     * @return whether all of the water dropped has settled
     */
    public static boolean dropWater(int x, int y, int maxY) {
        // The starting value of y
        int startY = y;
        // Continue until clay is hit
        while (!clay.contains(new ArrayState(new int[] { x, y + 1 }))) {
            // Add water
            water.add(new ArrayState(new int[] { x, y }));
            // Move down
            ++y;
            // Any water dropping out of the scan is irrelevant
            if (y > maxY) {
                return false;
            }
        }

        // Water has already been simulated here
        if (water.contains(new ArrayState(new int[] { x, y }))) {
            return false;
        }
        water.add(new ArrayState(new int[] { x, y }));

        // Loop until a break point is reached
        while (true) {
            // One tile in each direction
            int left = x - 1;
            int right = x + 1;

            // Keep moving until hitting clay or a hole to drop from
            while (!clay.contains(new ArrayState(new int[] { left, y }))
                    && clay.contains(new ArrayState(new int[] { left, y + 1 }))) {
                water.add(new ArrayState(new int[] { left, y }));
                --left;
            }

            // Keep moving until hitting water or a hole to drop from
            while (!clay.contains(new ArrayState(new int[] { right, y }))
                    && clay.contains(new ArrayState(new int[] { right, y + 1 }))) {
                water.add(new ArrayState(new int[] { right, y }));
                ++right;
            }

            // If its blocked in by clay
            if (clay.contains(new ArrayState(new int[] { left, y }))
                    && clay.contains(new ArrayState(new int[] { right, y }))) {
                // Turn all water into standing water (consider to be clay)
                for (int i = left + 1; i < right; ++i) {
                    clay.add(new ArrayState(new int[] { i, y }));
                }
            } else {
                // Whether either side has been filled
                boolean filled = false;
                // If the left side should be dropped from, drop from there
                if (!clay.contains(new ArrayState(new int[] { left, y }))
                        && !clay.contains(new ArrayState(new int[] { left, y + 1 }))
                        && !water.contains(new ArrayState(new int[] { left, y }))) {
                    filled = dropWater(left, y, maxY);
                }
                // If the right side should be dropped from, drop from there
                if (!clay.contains(new ArrayState(new int[] { right, y }))
                        && !clay.contains(new ArrayState(new int[] { right, y + 1 }))
                        && !water.contains(new ArrayState(new int[] { right, y }))) {
                    filled |= dropWater(right, y, maxY);
                }
                // If they both dropped fully, no need to return here
                if (!filled) {
                    return false;
                }
            }

            // Move up one y value
            --y;
            // Only move up as much as the original drop
            if (y < startY) {
                return true;
            }
        }
    }
}