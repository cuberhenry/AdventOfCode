import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 11: Chronal Charge";

    public static void main(String[] args) {
        // Take in the input
        int serial = Library.getInt(args);

        // Record the maximum amount and location
        int max1 = 0;
        int max2 = 0;

        String part1 = "";
        String part2 = "";

        // Create the grid of power cells
        int[][] grid = new int[300][300];

        // Loop through every cell as the top left corner
        for (int y = 299; y >= 0; --y) {
            for (int x = 299; x >= 0; --x) {
                // Initialize each value to its power level
                grid[y][x] = ((x + 11) * (y + 1) + serial) * (x + 11) / 100 % 10 - 5;

                // Save the progressive total for this cell
                int total = 0;
                // Loop through every possible size
                for (int size = 0; size < 300 - Math.max(y, x); ++size) {
                    // Add the corner
                    total += grid[y + size][x + size];
                    // Add each edge
                    for (int i = 0; i < size; ++i) {
                        total += grid[y + i][x + size] + grid[y + size][x + i];
                    }

                    // Part 1 finds the 3x3 with the largest total power
                    if (size == 2 && total > max1) {
                        max1 = total;
                        part1 = (x + 1) + "," + (y + 1);
                    }
                    // Part 2 finds the square of any size with the largest total power
                    if (total > max2) {
                        max2 = total;
                        part2 = (x + 1) + "," + (y + 1) + "," + (size + 1);
                    }
                }
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}