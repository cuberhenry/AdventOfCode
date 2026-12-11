import java.util.ArrayList;
import java.util.Collections;

import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 11: Sprawling Warehouse";

    public static void main(String[] args) {
        String[][] assembly = Library.getStringMatrix(args);

        // The answer to the problem
        long part1 = 2026;
        long part2 = 0;

        // Part 1 finds the output of the program when the input is 2026
        for (String[] instruction : assembly) {
            // The instruction has a conditional
            if (instruction.length == 9) {
                // The number to compare to
                long compare = Long.parseLong(instruction[8]);
                // Determine the compare, then skip if not met
                if (instruction[7].equals(">")) {
                    if (part1 <= compare) {
                        continue;
                    }
                } else {
                    if (part1 >= compare) {
                        continue;
                    }
                }
            }

            // Addition vs Subtraction
            if (instruction[2].equals("acc")) {
                part1 += Long.parseLong(instruction[4]);
            } else {
                part1 = Long.parseLong(instruction[2]) - part1;
            }
        }

        // Part 2 finds the number of inputs that result in the output 2026
        // Use ranges to handle huge amounts of data
        ArrayList<long[]> ranges = new ArrayList<>();
        // Start with a range of one, 2026 inclusive
        ranges.add(new long[] { 2026L, 2026L });
        // Loop through each instruction backwards
        for (int i = assembly.length - 1; i >= 0; --i) {
            // Get the instruction
            String[] instruction = assembly[i];
            // The set of inputs before this instruction
            ArrayList<long[]> newRanges = new ArrayList<>();

            // Loop through each range
            for (long[] range : ranges) {
                long[] newRange = new long[2];
                // Reverse addition and subtraction
                if (instruction[3].equals("+")) {
                    newRange[0] = range[0] - Long.parseLong(instruction[4]);
                    newRange[1] = range[1] - Long.parseLong(instruction[4]);
                } else {
                    // Switch the range endpoints since it gets negated
                    newRange[1] = Long.parseLong(instruction[2]) - range[0];
                    newRange[0] = Long.parseLong(instruction[2]) - range[1];
                }

                // Check for conditional
                if (instruction.length == 9) {
                    // The number to compare to
                    long compare = Long.parseLong(instruction[8]);
                    // Determine the comparison
                    if (instruction[7].equals(">")) {
                        // If at least one value in the range fits the criteria
                        if (newRange[1] > compare) {
                            // Only include the ones that do
                            newRange[0] = Math.max(compare + 1, newRange[0]);
                            newRanges.add(newRange);
                        }
                        // If any of the unchanged values don't fit the criteria
                        if (range[0] <= compare) {
                            // Only include the ones that don't
                            range[1] = Math.min(compare, range[1]);
                            newRanges.add(range);
                        }
                    } else {
                        // If at least one value in the range fits the criteria
                        if (newRange[0] < compare) {
                            // Only include the ones that do
                            newRange[1] = Math.min(newRange[1], compare - 1);
                            newRanges.add(newRange);
                        }
                        // If any of the unchanged values don't fit the criteria
                        if (range[1] >= compare) {
                            // Only include the ones that don't
                            range[0] = Math.max(compare, range[0]);
                            newRanges.add(range);
                        }
                    }
                } else {
                    // If no conditional, just add the new range
                    newRanges.add(newRange);
                }
            }

            // Grab the new ranges
            ranges = newRanges;

            // Sort ranges lowest to highest
            Collections.sort(ranges, (a, b) -> {
                if (a[0] == b[0]) {
                    return Long.compare(a[1], b[1]);
                }
                return Long.compare(a[0], b[0]);
            });

            // Loop through each pair of ranges
            for (int j = ranges.size() - 2; j >= 0; --j) {
                long[] thisRange = ranges.get(j);
                long[] nextRange = ranges.get(j + 1);
                // If they overlap or are adjacent
                if (nextRange[0] <= thisRange[1] + 1) {
                    // Combine them into one range
                    thisRange[0] = Math.min(thisRange[0], nextRange[0]);
                    thisRange[1] = Math.max(thisRange[1], nextRange[1]);
                    ranges.remove(j + 1);
                }
            }
        }

        // Add the total count of numbers from each range
        for (long[] range : ranges) {
            part2 += range[1] - range[0] + 1;
        }

        // Print the answer
        Library.print(part1, part2, name);
    }
}