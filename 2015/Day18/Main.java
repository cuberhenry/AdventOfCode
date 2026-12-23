import com.aoc.mylibrary.GameOfLife;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 18: Like a GIF For Your Yard";

    public static void main(String[] args) {
        // Take in the input
        char[][] grid = Library.getCharMatrix(args);

        // Part 1 finds the number of lights on after 100 steps
        GameOfLife part1 = new GameOfLife(2);
        part1.addPersist(2);
        part1.addPersist(3);
        part1.addCreate(3);
        part1.setExpand(false);

        part1.importGrid(grid);

        // Part 2 always keeps the corners on
        GameOfLife part2 = new GameOfLife(part1);

        int[][] corners = { { 0, 0 }, { 0, grid.length - 1 }, { grid[0].length - 1, 0 },
                { grid[0].length - 1, grid.length - 1 } };

        // Turn on the corners
        for (int[] corner : corners) {
            part2.add(corner);
        }

        // Loop through all 100 steps
        for (int i = 0; i < 100; ++i) {
            // Step
            part1.step();
            part2.step();

            // Turn on the corners
            for (int[] corner : corners) {
                part2.add(corner);
            }
        }

        // Print the answer
        Library.print(part1.size(), part2.size(), NAME);
    }
}