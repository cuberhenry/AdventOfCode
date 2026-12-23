import java.util.List;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.DisjointSet;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 9: Smoke Basin";

    public static void main(String[] args) {
        // Take in the map
        int[][] heightmap = Library.getDigitMatrix(args);

        // Part 1 finds the total risk of the local minima
        int part1 = 0;
        // Part 2 finds the three largest basins
        DisjointSet<ArrayState> disjointSet = new DisjointSet<>();

        // Loop through every spot
        for (int i = 0; i < heightmap.length; ++i) {
            for (int j = 0; j < heightmap[0].length; ++j) {
                int current = heightmap[i][j];
                ArrayState state = new ArrayState(j, i);

                if (current != 9) {
                    disjointSet.add(state);
                    if (i > 0 && heightmap[i - 1][j] != 9) {
                        disjointSet.union(state, new ArrayState(j, i - 1));
                    }
                    if (j > 0 && heightmap[i][j - 1] != 9) {
                        disjointSet.union(state, new ArrayState(j - 1, i));
                    }
                }

                if (state.getAdjacent().stream()
                        .allMatch(neighbor -> {
                            int[] array = neighbor.getArray();
                            if (array[0] < 0 || array[1] < 0 || array[0] >= heightmap[0].length
                                    || array[1] >= heightmap.length) {
                                return true;
                            }
                            return heightmap[array[1]][array[0]] > current;
                        })) {
                    // Add the risk level
                    part1 += current + 1;
                }
            }
        }

        List<Integer> sizes = disjointSet.orderedSizes();
        int part2 = sizes.get(0) * sizes.get(1) * sizes.get(2);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}