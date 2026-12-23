import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 6: Lanternfish";

    public static void main(String[] args) {
        // Take in the input
        int[] input = Library.getIntArray(args);
        // The count of fish with each internal timer (0-8)
        long[] lanternfish = new long[9];

        // Count up the starting fish
        for (int fish : input) {
            ++lanternfish[fish];
        }

        long part1 = 0;

        // Loop through each day
        for (int i = 0; i < 256; ++i) {
            // Part 1 finds the number of fish after 80 days
            if (i == 80) {
                part1 = Library.sum(lanternfish);
            }

            long[] newFish = new long[9];

            // Fish reproduce
            newFish[8] = lanternfish[0];
            newFish[6] = lanternfish[0];
            // Fish age
            for (int j = 0; j < 8; ++j) {
                newFish[j] += lanternfish[j + 1];
            }
            lanternfish = newFish;
        }

        // Part 2 finds the number of fish after 256 days
        long part2 = Library.sum(lanternfish);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}