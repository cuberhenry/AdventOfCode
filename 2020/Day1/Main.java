import java.util.HashSet;

import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 1: Report Repair";

    public static void main(String[] args) {
        // The list of input numbers
        int[] input = Library.getIntArray(args);
        HashSet<Integer> set = new HashSet<>();
        for (int num : input) {
            set.add(num);
        }

        // The answer to the problem
        int part1 = 0;
        int part2 = 0;

        // Loop through every number
        for (int i = 0; i < input.length; ++i) {
            // Part 1 finds the product of two numbers whose sum is 2020
            // If the number has a match
            if (set.contains(2020 - input[i])) {
                // Save the answer
                part1 = (2020 - input[i]) * input[i];
                if (part2 != 0) {
                    break;
                }
            }

            // Part 2 finds the product of three numbers whose sum is 2020
            for (int j = i + 1; j < input.length; ++j) {
                // If the numbers have a match
                if (set.contains(2020 - input[i] - input[j])) {
                    // Save the answer
                    part2 = (2020 - input[i] - input[j]) * input[i] * input[j];
                    break;
                }
            }

            // Quit if we've found both answers
            if (part1 != 0 && part2 != 0) {
                break;
            }
        }

        // Print the answer
        Library.print(part1, part2, name);
    }
}