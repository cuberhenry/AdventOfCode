import java.util.ArrayList;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 22: Reactor Reboot";

    public static void main(String[] args) {
        // Take in all the instructions
        String[][] input = Library.getStringMatrix(args);
        ArrayList<int[]> instructions = new ArrayList<>();
        for (String[] line : input) {
            int[] instruction = new int[7];
            // The last int represents whether the instruction is on or off
            instruction[6] = line[0].equals("on") ? 1 : 0;
            // The rest are each dimension's bounds
            System.arraycopy(Library.intSplit(line[1]), 0, instruction, 0, 6);
            instructions.add(instruction);
        }

        // The number of cubes that are on
        long part1 = 0;
        long part2 = 0;
        // Loop through every instruction
        for (int i = 0; i < instructions.size(); ++i) {
            // Skip off instructions
            if (instructions.get(i)[6] == 0) {
                continue;
            }

            // Part 1 finds the number of on cubes between -50 and 50
            // Part 2 finds the total number of on cubes
            if (part1 == 0) {
                // If the instruction exceeds 50 in any direction, break
                int max = 0;
                for (int j = 0; j < 6; ++j) {
                    max = Math.max(max, Math.abs(instructions.get(i)[j]));
                }
                if (max > 50) {
                    part1 = part2;
                }
            }

            // All of the sub-prisms that are turned on
            ArrayList<int[]> turnedOn = new ArrayList<>();
            // Add the intitial instruction
            turnedOn.add(instructions.get(i));
            // Loop through every future instruction
            for (int j = i + 1; j < instructions.size(); ++j) {
                // Create a new list
                ArrayList<int[]> stillOn = new ArrayList<>();
                // Get all of the cubes that are not affected by that instruction
                for (int[] prism : turnedOn) {
                    stillOn.addAll(except(prism, instructions.get(j)));
                }
                turnedOn = stillOn;
                // If no cubes are still there, effectively no cubes are turned on
                if (turnedOn.isEmpty()) {
                    break;
                }
            }

            // Add the number of cubes from each sub-prism
            for (int[] prism : turnedOn) {
                part2 += (long) (prism[1] - prism[0] + 1) * (prism[3] - prism[2] + 1)
                        * (prism[5] - prism[4] + 1);
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    // Returns up to 26 prisms that exist in left but not right
    private static ArrayList<int[]> except(int[] left, int[] right) {
        // All of the sub-prisms
        ArrayList<int[]> except = new ArrayList<>();
        // If they don't touch each other at all, just return left
        if (left[0] > right[1] || left[1] < right[0]
                || left[2] > right[3] || left[3] < right[2]
                || left[4] > right[5] || left[5] < right[4]) {
            except.add(left);
            return except;
        }

        // Loop through each subprism
        for (int i = 0; i < 27; ++i) {
            // 13 would represent right, which by definition should be excluded
            if (i == 13) {
                continue;
            }
            // Create the new sub-prism
            int[] prism = new int[6];
            // Whether the prism actually contains volume
            boolean hasVolume = true;
            // Loop through each dimension
            for (int j = 0; j < 3; ++j) {
                // Get the representation for this dimension
                switch (i / (int) Math.pow(3, j) % 3) {
                    // All left to the - of right
                    case 0 -> {
                        prism[j * 2] = left[j * 2];
                        prism[j * 2 + 1] = right[j * 2] - 1;
                    }
                    // All left at right
                    case 1 -> {
                        prism[j * 2] = Math.max(left[j * 2], right[j * 2]);
                        prism[j * 2 + 1] = Math.min(left[j * 2 + 1], right[j * 2 + 1]);
                    }
                    // All left to the + of right
                    case 2 -> {
                        prism[j * 2] = right[j * 2 + 1] + 1;
                        prism[j * 2 + 1] = left[j * 2 + 1];
                    }
                }
                // If the upper bound is less than the lower bound
                if (prism[j * 2 + 1] < prism[j * 2]) {
                    // Irrelevant prism, break
                    hasVolume = false;
                    break;
                }
            }
            // Add relevant prisms
            if (hasVolume) {
                except.add(prism);
            }
        }
        // Return all prisms
        return except;
    }
}