import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 3: Toboggan Trajectory";

    public static void main(String[] args) {
        // The grid of trees
        char[][] grid = Library.getCharMatrix(args);

        // The number of trees encountered
        int[] numTrees = new int[5];
        // Your current x position
        int[] xPos = new int[5];
        // The change in x every row
        int[] change = { 1, 3, 5, 7 };

        // Part 1 finds the number of trees found when going down 1, right 3
        // Part 2 finds the product of the number of trees passed in five different routes

        // Loop through every row in the grid
        for (int i = 1; i < grid.length; ++i) {
            // Loop through every path (except the down 2)
            for (int j = 0; j < change.length; ++j) {
                // Move to the right
                xPos[j] = (xPos[j] + change[j]) % grid[0].length;
                // If you encounter a tree, increase numTrees
                if (grid[i][xPos[j]] == '#') {
                    ++numTrees[j];
                }
            }

            // Check the right 1 down 2 path
            if (i % 2 == 0) {
                // Move to the right
                xPos[4] = (xPos[4] + 1) % grid[0].length;
                // If you encounter a tree, increase numTrees
                if (grid[i][xPos[4]] == '#') {
                    ++numTrees[4];
                }
            }
        }

        // The answer to the problem
        long part1 = numTrees[1];
        long part2 = 1;

        for (int i = 0; i < numTrees.length; ++i) {
            part2 *= numTrees[i];
        }

        // Print the answer
        Library.print(part1, part2, name);
    }
}