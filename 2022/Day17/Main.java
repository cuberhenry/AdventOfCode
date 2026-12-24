import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.LoopDetector;

public class Main {
    private static final String NAME = "Day 17: Pyroclastic Flow";

    private static class TowerState {
        private final int gasIndex;
        private final int rockIndex;
        private final int[] serial;
        private final long height;

        public TowerState(int gasIndex, int blockIndex, int[] serial, long height) {
            this.gasIndex = gasIndex;
            this.rockIndex = blockIndex;
            this.serial = serial;
            this.height = height;
        }

        @Override
        public int hashCode() {
            return Objects.hash(gasIndex, rockIndex, Arrays.hashCode(serial));
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof TowerState ts && gasIndex == ts.gasIndex
                    && rockIndex == ts.rockIndex && Arrays.equals(serial, ts.serial);
        }
    }

    public static void main(String[] args) {
        // The input
        String gas = Library.getString(args);
        // The height of the tower
        long height = 0;
        // The index of the input
        int gasIndex = 0;
        // The index of the rocks
        int rockIndex = 0;
        // A detector to find the loop
        LoopDetector<TowerState> loopDetector = new LoopDetector<>();

        // The game board
        ArrayList<char[]> grid = new ArrayList<>();
        // The bottom row
        grid.add(new char[] { 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X', 'X' });

        // The rock formations falling from the sky
        int[][][] rocks = new int[5][][];
        // The horizontal line
        rocks[0] = new int[][] { { 3, 0 }, { 4, 0 }, { 5, 0 }, { 6, 0 } };
        // The plus
        rocks[1] = new int[][] { { 4, 2 }, { 3, 1 }, { 4, 1 }, { 5, 1 }, { 4, 0 } };
        // The L
        rocks[2] = new int[][] { { 5, 2 }, { 5, 1 }, { 3, 0 }, { 4, 0 }, { 5, 0 } };
        // The vertical line
        rocks[3] = new int[][] { { 3, 3 }, { 3, 2 }, { 3, 1 }, { 3, 0 } };
        // The square
        rocks[4] = new int[][] { { 3, 1 }, { 4, 1 }, { 3, 0 }, { 4, 0 } };

        // Continue until a repeating position is found
        while (!loopDetector.add(
                new TowerState(gasIndex, rockIndex, serialize(grid), height + grid.size() - 1))) {
            // Create a duplicate of the current falling rock
            int[][] help = new int[rocks[rockIndex].length][2];
            for (int i = 0; i < help.length; ++i) {
                help[i][0] = rocks[rockIndex][i][0];
                // Set the y-value to be the actual y-value
                help[i][1] = grid.size() + 3 + rocks[rockIndex][i][1];
            }

            // Whether the rock is able to move in a given direction
            boolean canFall = true;
            while (canFall) {
                boolean canMove = true;
                // Check each coordinate of the rock
                for (int i = 0; i < help.length && canMove; ++i) {
                    if (help[i][1] < grid.size()) {
                        // Makes sure it's not hitting a wall or another rock
                        if (gas.charAt(gasIndex) == '<') {
                            canMove = canMove && grid.get(help[i][1])[help[i][0] - 1] != 'X';
                        } else {
                            canMove = canMove && grid.get(help[i][1])[help[i][0] + 1] != 'X';
                        }
                    } else {
                        // Makes sure it's not going beyond the wall
                        if (gas.charAt(gasIndex) == '<') {
                            canMove = canMove && help[i][0] > 1;
                        } else {
                            canMove = canMove && help[i][0] < 7;
                        }
                    }
                }

                // If it can move, change all of the x-values by the correct direction
                if (canMove) {
                    for (int i = 0; i < help.length; ++i) {
                        help[i][0] += gas.charAt(gasIndex) == '<' ? -1 : 1;
                    }
                }

                // Increase the gas index
                gasIndex = (gasIndex + 1) % gas.length();

                // Check each coordinate of the rock
                for (int i = 0; i < help.length && canFall; ++i) {
                    if (help[i][1] - 1 < grid.size()) {
                        canFall = canFall && grid.get(help[i][1] - 1)[help[i][0]] != 'X';
                    }
                }

                // If it can fall
                if (canFall) {
                    // Drop each coordinate down
                    for (int i = 0; i < help.length; ++i) {
                        --help[i][1];
                    }
                } else {
                    // Add layers until the rock can be added
                    while (help[0][1] >= grid.size()) {
                        grid.add(new char[] { 'X', '.', '.', '.', '.', '.', '.', '.', 'X' });
                    }
                    // Add the rock
                    for (int i = 0; i < help.length; ++i) {
                        char[] array = grid.get(help[i][1]);
                        array[help[i][0]] = 'X';
                    }
                }
            }
            // Increase the rock index
            rockIndex = (1 + rockIndex) % 5;

            // Save space by removing unneeded layers
            while (grid.size() > 50) {
                grid.remove(1);
                ++height;
            }
        }

        // Get important information
        int loopBlocks = loopDetector.getLoopSize();
        int loopStartBlocks = loopDetector.getLoopStart();
        long loopHeight = loopDetector.getLoopRestartState().height
                - loopDetector.getLoopStartState().height;

        // Part 1 finds the height of the tower after 2022 blocks have fallen
        long part1 = loopDetector.get(2022).height
                + (2022 - loopStartBlocks) / loopBlocks * loopHeight;

        // Part 2 finds the height of the tower after 1 trillion blocks have fallen
        long part2 = loopDetector.get(1_000_000_000_000L).height
                + (1_000_000_000_000L - loopStartBlocks) / loopBlocks * loopHeight;

        // Print the total height
        Library.print(part1, part2, NAME);
    }

    private static int[] serialize(ArrayList<char[]> grid) {
        int[] serial = new int[7];
        for (int i = 0; i < 7; ++i) {
            for (int j = 0; j < Math.min(32, grid.size()); ++j) {
                serial[i] <<= 1;
                if (grid.get(grid.size() - 1 - j)[i + 1] == 'X') {
                    ++serial[i];
                }
            }
        }
        return serial;
    }
}