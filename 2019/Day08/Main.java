import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 8: Space Image Format";

    public static void main(String[] args) {
        // Take in the input
        String input = Library.getString(args);

        // The minimum number of 0s in a layer
        int minZeros = Integer.MAX_VALUE;
        // The number of 1s times the number of 2s
        int part1 = 0;
        // The grid so far, starting all transparent
        int[][] grid = new int[6][25];
        for (int i = 0; i < 6; ++i) {
            for (int j = 0; j < 25; ++j) {
                grid[i][j] = 2;
            }
        }

        int pointer = 0;
        // Loop through every layer
        while (pointer < input.length()) {
            // The current layer's info
            int[] counts = new int[3];
            // Loop through every pixel
            for (int i = 0; i < 6; ++i) {
                for (int j = 0; j < 25; ++j) {
                    // If the grid is transparent, show this layer's pixel
                    if (grid[i][j] == 2) {
                        grid[i][j] = input.charAt(pointer) - '0';
                    }
                    // Add the values
                    ++counts[input.charAt(pointer) - '0'];
                    ++pointer;
                }
            }
            // Part 1 finds #1 * #2 where #0 is the least in a layer
            // If it's a new min, save the new answer
            if (counts[0] < minZeros) {
                minZeros = counts[0];
                part1 = counts[1] * counts[2];
            }
        }

        // Convert the grid to booleans
        boolean[][] picture = new boolean[6][25];
        for (int i = 0; i < grid.length; ++i) {
            for (int j = 0; j < grid[i].length; ++j) {
                picture[i][j] = grid[i][j] == 1;
            }
        }

        // Part 2 finds the resulting picture
        String part2 = Library.read(picture);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}