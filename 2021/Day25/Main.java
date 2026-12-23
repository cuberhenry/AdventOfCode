import java.util.ArrayList;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 25: Sea Cucumber";

    public static void main(String[] args) {
        // Take in the map of sea cucumbers
        char[][] map = Library.getCharMatrix(args);

        // Save the dimensions
        int height = map.length;
        int width = map[0].length;

        // Whether a cucumber moved this round
        boolean moved = true;
        // The number of steps taken
        int part1;
        for (part1 = 0; moved; ++part1) {
            // The sea cucumbers that can move
            ArrayList<int[]> toMove = new ArrayList<>();
            // Check all coordinates
            for (int i = 0; i < height; ++i) {
                for (int j = 0; j < width; ++j) {
                    // If the east-facing cucumber can move
                    if (map[i][j] == '>' && map[i][(j + 1) % width] == '.') {
                        // Schedule it to move
                        toMove.add(new int[] { j, i });
                    }
                }
            }
            // Assign moved
            moved = !toMove.isEmpty();
            // Move each scheduled cucumber at the same time
            for (int[] move : toMove) {
                map[move[1]][move[0]] = '.';
                map[move[1]][(move[0] + 1) % width] = '>';
            }

            // Start looking for south-facing cucumbers
            toMove.clear();
            // Check all coordinates
            for (int i = 0; i < height; ++i) {
                for (int j = 0; j < width; ++j) {
                    // If the south-facing cucumber can move
                    if (map[i][j] == 'v' && map[(i + 1) % height][j] == '.') {
                        // Schedule it to move
                        toMove.add(new int[] { j, i });
                    }
                }
            }
            // Assign moved
            moved = moved || !toMove.isEmpty();
            // Move each scheduled cucumber at the same time
            for (int[] move : toMove) {
                map[move[1]][move[0]] = '.';
                map[(move[1] + 1) % height][move[0]] = 'v';
            }
        }

        // Part 2 doesn't require code
        String part2 = "Remotely Start The Sleigh";

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}