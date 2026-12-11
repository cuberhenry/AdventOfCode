import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 1: Sonar Sweep";

    public static void main(String[] args) {
        // Take in the input
        int[] input = Library.getIntArray(args);

        // Part 1 finds the number of increasing depths
        int part1 = 0;
        // Part 2 finds the same with an average of three
        int part2 = 0;

        if (input[1] > input[0]) {
            ++part1;
        }
        if (input[2] > input[1]) {
            ++part1;
        }

        // The depth of the three-wide window
        int depth = input[0] + input[1] + input[2];

        // The number of increasing depths
        for (int i = 3; i < input.length; ++i) {
            // Add if this depth is greater than the previous
            if (input[i] > input[i - 1]) {
                ++part1;
            }

            // Save the old depth
            int oldDepth = depth;
            // Calculate the new depth
            depth += input[i] - input[i - 3];
            // Compare
            if (depth > oldDepth) {
                ++part2;
            }
        }

        // Print the answer
        Library.print(part1, part2, name);
    }
}