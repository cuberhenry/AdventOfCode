import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 15: Dueling Generators";

    public static void main(String[] args) {
        // Take in the initial generator values
        int[] generators = Library.getIntArray(args);
        long aInitial = generators[0];
        long bInitial = generators[1];

        // The number of matches
        int part1 = 0;
        int part2 = 0;

        // Duplicate the initial values
        long a = aInitial;
        long b = bInitial;

        // Part 1 finds the number of matches in 40 million comparisons
        for (int i = 0; i < 40000000; ++i) {
            // Generate the next number
            a = a * 16807L % 2147483647;
            b = b * 48271L % 2147483647;

            // If the last 16 digits match, increment the total
            if (a % 65536 == b % 65536) {
                ++part1;
            }
        }

        // Reset the values
        a = aInitial;
        b = bInitial;

        // Part 2 finds the number of filtered matches in 5 million comparisons
        for (int i = 0; i < 5000000; ++i) {
            // Generate the next number
            a = a * 16807 % 2147483647;
            b = b * 48271 % 2147483647;

            // Ensure the values match the criteria
            while (a % 4 != 0) {
                a = a * 16807 % 2147483647;
            }
            while (b % 8 != 0) {
                b = b * 48271 % 2147483647;
            }

            // If the last 16 digits match, increment the total
            if (a % 65536 == b % 65536) {
                ++part2;
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}