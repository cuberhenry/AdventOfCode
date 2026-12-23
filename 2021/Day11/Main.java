import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 11: Dumbo Octopus";

    public static void main(String[] args) {
        // Take in the starting energy levels
        int[][] octopi = Library.getDigitMatrix(args);

        // The answer to the problem
        int part1 = 0;
        int part2 = 0;
        // Loop until the end conditions, counting the rounds
        for (int i = 1; part1 == 0 || part2 == 0; ++i) {
            // All energy levels increase by 1
            for (int j = 0; j < octopi.length; ++j) {
                for (int k = 0; k < octopi[0].length; ++k) {
                    ++octopi[j][k];
                }
            }

            // Cause flashes, resetting ones that flashed to 0
            int numFlashes = 0;
            // Loop through every octopus
            for (int j = 0; j < octopi.length; ++j) {
                for (int k = 0; k < octopi[0].length; ++k) {
                    // If it's ready to flash
                    if (octopi[j][k] > 9) {
                        ++numFlashes;
                        // Set it to 0 energy
                        octopi[j][k] = 0;
                        // Search in every direction
                        for (ArrayState neighbor : new ArrayState(k, j).getAdjacent(true)) {
                            int newK = neighbor.getArray()[0];
                            int newJ = neighbor.getArray()[1];

                            // If the octopus didn't already flash, increase its energy
                            if (newJ >= 0 && newJ < octopi.length && newK >= 0
                                    && newK < octopi[0].length && octopi[newJ][newK] != 0) {
                                ++octopi[newJ][newK];
                            }
                        }

                        // Back up to check for caused flashes
                        if (k == 0) {
                            if (j != 0) {
                                --k;
                            }
                        } else {
                            k -= 2;
                        }
                        if (j != 0) {
                            --j;
                        }
                    }
                }
            }

            // Part 1 finds the number of flashes during 100 rounds
            if (i <= 100) {
                part1 += numFlashes;
            }

            // Part 2 finds the first synchronized flash round
            if (numFlashes == octopi.length * octopi[0].length) {
                // The answer is the round number
                part2 = i;
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}