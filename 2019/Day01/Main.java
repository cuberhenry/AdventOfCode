import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 1: The Tyranny of the Rocket Equation";

    public static void main(String[] args) {
        // Take in the input
        int[] input = Library.getIntArray(args);
        // The amount of required fuel
        int part1 = 0;
        int part2 = 0;

        // Take in every module
        for (int mass : input) {
            // Add its fuel requirement
            int fuel = mass / 3 - 2;
            // Part 1 finds the fuel required for each module
            part1 += fuel;

            // Part 2 finds the fuel required for each module and its fuel
            // Continue until a negative fuel would be added
            while (fuel > 5) {
                // Add the fuel's fuel requirement
                fuel = fuel / 3 - 2;
                part2 += fuel;
            }
        }

        part2 += part1;

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}