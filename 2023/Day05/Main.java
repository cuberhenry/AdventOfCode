import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.RangeSolver;

public class Main {
    private static final String NAME = "Day 5: If You Give A Seed A Fertilizer";

    public static void main(String[] args) {
        String[][] input = Library.getStringMatrix(args, "\n\n", "\n");

        // The list of seeds to test
        long[] seeds = Library.longSplit(input[0][0].substring(7));
        // The ranges of seeds to test
        RangeSolver rangeSolver = new RangeSolver();
        // Take in all of the seeds
        for (int i = 0; i < seeds.length; i += 2) {
            rangeSolver.addRange(seeds[i], seeds[i] + seeds[i + 1] - 1);
        }

        // Loop through every map
        for (int i = 1; i < input.length; ++i) {
            // A new solver to have all ranges change concurrently
            RangeSolver newSolver = new RangeSolver();
            // Save all maps
            long[][] map = new long[input[i].length][3];
            for (int j = 1; j < input[i].length; ++j) {
                map[j] = Library.longSplit(input[i][j]);
                for (long[] range : rangeSolver.removeRange(map[j][1], map[j][1] + map[j][2] - 1)) {
                    range[0] += map[j][0] - map[j][1];
                    range[1] += map[j][0] - map[j][1];
                    newSolver.addRange(range);
                }
            }
            // Add any unchanged ranges
            for (long[] range : rangeSolver.getRanges()) {
                newSolver.addRange(range);
            }

            // Loop through every seed
            for (int j = 0; j < seeds.length; ++j) {
                for (long[] range : map) {
                    if (seeds[j] >= range[1] && seeds[j] < range[1] + range[2]) {
                        seeds[j] += range[0] - range[1];
                        break;
                    }
                }
            }

            rangeSolver = newSolver;
        }

        // Part 1 finds the minimum location corresponding to a standalone seed
        long part1 = Library.min(seeds);
        // Part 2 finds the minimum location corresponding to ranges of seeds
        long part2 = rangeSolver.min();

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}