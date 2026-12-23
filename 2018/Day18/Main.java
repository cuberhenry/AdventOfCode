import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.LoopDetector;

public class Main {
    private static final String NAME = "Day 18: Settlers of The North Pole";

    public static void main(String[] args) {
        // The forests, lumberyards, and clearings
        char[][] grid = Library.getCharMatrix(args);

        LoopDetector<String> loopDetector = new LoopDetector<>();

        // Loop through every step
        for (int i = 0; i < 1000000000; ++i) {
            // Craft the current state as a string
            StringBuilder state = new StringBuilder();
            for (int j = 0; j < 50; ++j) {
                state.append(grid[j]);
            }
            if (loopDetector.add(state.toString())) {
                break;
            }

            // Create the new grid, as all changes happen simultaneously
            char[][] newGrid = new char[50][50];
            // Loop through every acre
            for (int j = 0; j < 50; ++j) {
                for (int k = 0; k < 50; ++k) {
                    ArrayState pos = new ArrayState(new int[] { k, j });
                    // Count the number of each adjacent acre type
                    int[] adjacents = new int[3];
                    // Look in each direction
                    for (ArrayState neighbor : pos.getAdjacent(true)) {
                        int x = neighbor.getArray()[0];
                        int y = neighbor.getArray()[1];
                        // If it's within the bounds
                        if (x >= 0 && y >= 0 && x < 50 && y < 50) {
                            // Add its value
                            switch (grid[y][x]) {
                                case '.' -> ++adjacents[0];
                                case '|' -> ++adjacents[1];
                                case '#' -> ++adjacents[2];
                            }
                        }
                    }
                    // Adjust the new acre based on the adjacent values
                    if (grid[j][k] == '.' && adjacents[1] >= 3) {
                        newGrid[j][k] = '|';
                    } else if (grid[j][k] == '|' && adjacents[2] >= 3) {
                        newGrid[j][k] = '#';
                    } else if (grid[j][k] == '#' && (adjacents[1] < 1 || adjacents[2] < 1)) {
                        newGrid[j][k] = '.';
                    } else {
                        newGrid[j][k] = grid[j][k];
                    }
                }
            }

            // Move on to the next step
            grid = newGrid;
        }

        // Part 1 finds the result after 10 minutes
        String state10 = loopDetector.get(10);
        int part1 = Library.count(state10, '|') * Library.count(state10, '#');

        // Part 2 finds the result after 1 billion minutes
        String state1000000000 = loopDetector.get(1000000000);
        int part2 = Library.count(state1000000000, '|') * Library.count(state1000000000, '#');

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}