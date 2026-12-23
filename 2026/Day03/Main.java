import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 3: Foggy Forest";

    public static void main(String[] args) {
        // Take in the starting grid
        char[][] grid = Library.getCharMatrix(args);

        // The answer to the problem
        long part1 = 0;
        long part2 = 0;

        // Loop through each position as the top left corner of the square
        for (int i = 0; i < grid.length - 1; ++i) {
            for (int j = 0; j < grid[i].length - 1; ++j) {
                // If it's not a tree, can't be a square
                if (grid[i][j] != '#') {
                    continue;
                }
                // Loop through every size square
                for (int k = 1; i + k < grid.length && j + k < grid[i].length; ++k) {
                    // Part 1 finds the number of straight squares
                    if (grid[i + k][j] == '#'
                            && grid[i][j + k] == '#'
                            && grid[i + k][j + k] == '#') {
                        ++part1;
                    }

                    // Part 2 finds the number of all squares, including rotated
                    // Loop through every rotation
                    for (int l = 1; i + l + k < grid.length && l <= j; ++l) {
                        // Check for a square
                        if (grid[i + l][j + k] == '#'
                                && grid[i + k + l][j + k - l] == '#'
                                && grid[i + k][j - l] == '#') {
                            ++part2;
                        }
                    }
                }
            }
        }

        // Straight squares count for Part 2 too
        part2 += part1;

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}