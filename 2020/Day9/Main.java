import java.util.ArrayList;

import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 9: Encoding Error";

    public static void main(String[] args) {
        // Take in the input
        long[] input = Library.getLongArray(args);
        // Take in the first 25 numbers
        ArrayList<Long> list = new ArrayList<>(25);
        for (int i = 0; i < 25; ++i) {
            list.add(input[i]);
        }

        // Continue until the end of the list is found
        for (int i = 25; i < input.length; ++i) {
            // Whether a sum has been found
            boolean good = false;
            // Loop through every pair from the previous 25 numbers
            for (long other : list) {
                if (list.contains(input[i] - other)) {
                    good = true;
                    break;
                }
            }
            // Remove the old value
            list.removeFirst();
            // Add the new value
            list.add(input[i]);

            // If no sum was found, break
            if (!good) {
                break;
            }
        }

        // Part 1 finds the first number that's not the sum of two recent numbers
        long part1 = list.getLast();

        // Part 2 finds the encryption weakness
        // Track a sum window
        int frontIndex = 0;
        int backIndex = 0;
        long sum = input[0];
        // Continue until the sum is found
        while (sum != part1) {
            // If the sum is too small, add the next number
            if (sum < part1) {
                ++frontIndex;
                sum += input[frontIndex];
                // If the sum is too big, remove the first number
            } else {
                sum -= input[backIndex];
                ++backIndex;
            }
        }

        // Find the largest and smallest numbers in the range
        long min = input[frontIndex];
        long max = input[frontIndex];
        for (int i = backIndex; i < frontIndex; ++i) {
            min = Math.min(min, input[i]);
            max = Math.max(max, input[i]);
        }

        // Add them together
        long part2 = min + max;

        // Print the answer
        Library.print(part1, part2, name);
    }
}