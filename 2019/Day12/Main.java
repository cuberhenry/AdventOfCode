import java.util.ArrayList;
import java.util.HashSet;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 12: The N-Body Problem";

    public static void main(String[] args) {
        // Take in the input
        String[][] input = Library.getStringMatrix(args, "\n", "<|, |=|>");
        // The positions and velocities of each moon
        // 4 moons, position and velocity, and dimensions
        int[][][] moons = new int[4][2][3];
        // Take in each moon's initial position
        for (int i = 0; i < 4; ++i) {
            moons[i][0][0] = Integer.parseInt(input[i][2]);
            moons[i][0][1] = Integer.parseInt(input[i][4]);
            moons[i][0][2] = Integer.parseInt(input[i][6]);
        }

        // Get a history for each of the three dimensions
        ArrayList<HashSet<ArrayState>> states = new ArrayList<>();
        for (int i = 0; i < 3; ++i) {
            states.add(new HashSet<>());
        }
        // The number of steps to repeat for each dimension
        long[] completed = new long[3];

        int part1 = 0;
        long part2 = 0;

        // Continue until the break condition
        for (long i = 0; i < 1000 || part2 == 0; ++i) {
            // Part 1 finds the total energy after 1000 steps
            if (i == 1000) {
                // Loop through each moon
                for (int j = 0; j < 4; ++j) {
                    // Potential energy (position)
                    int pot = 0;
                    // Kinetic energy (velocity)
                    int kin = 0;
                    // Loop through each dimension
                    for (int k = 0; k < 3; ++k) {
                        // Add each energy
                        pot += Math.abs(moons[j][0][k]);
                        kin += Math.abs(moons[j][1][k]);
                    }
                    // Add the moon's energy to the total energy
                    part1 += pot * kin;
                }
            }

            // Part 2 finds the number of steps before the system restarts
            // Whether the answer has been found
            boolean finished = true;
            // Loop through each dimension
            for (int j = 0; j < 3; ++j) {
                // If completed, don't recheck
                if (completed[j] != 0) {
                    continue;
                }
                // Not completed
                finished = false;
                // Create the new state
                int[] array = new int[8];
                // Loop through each moon
                for (int k = 0; k < 4; ++k) {
                    // Add this dimension's info to the state
                    array[k * 2] = moons[k][0][j];
                    array[k * 2 + 1] = moons[k][1][j];
                }
                ArrayState state = new ArrayState(array);
                // If the state has been repeated
                if (states.get(j).contains(state)) {
                    // This dimension is complete
                    completed[j] = i;
                } else {
                    // Save history
                    states.get(j).add(state);
                }
            }

            // Find the first step that's a multiple of each
            if (finished) {
                part2 = Library.lcm(Library.lcm(completed[0], completed[1]), completed[2]);
            }

            // Loop through each moon
            for (int j = 0; j < 4; ++j) {
                // Loop through each other moon
                for (int k = j + 1; k < 4; ++k) {
                    // Loop through each dimension
                    for (int l = 0; l < 3; ++l) {
                        // Adjust the velocity based on the other moon
                        if (moons[j][0][l] < moons[k][0][l]) {
                            ++moons[j][1][l];
                            --moons[k][1][l];
                        } else if (moons[j][0][l] > moons[k][0][l]) {
                            --moons[j][1][l];
                            ++moons[k][1][l];
                        }
                    }
                }
                // Loop through each dimension
                for (int k = 0; k < 3; ++k) {
                    // Adjust the moon's position
                    moons[j][0][k] += moons[j][1][k];
                }
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}