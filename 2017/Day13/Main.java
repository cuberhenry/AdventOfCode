import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 13: Packet Scanners";

    public static void main(String[] args) {
        int[][] scanners = Library.getIntMatrix(args);

        // The answer to the problem
        int part1 = 0;
        int part2 = 0;

        // Part 1 finds the severity of leaving immediately
        for (int[] scanner : scanners) {
            // If the scanner is at position 0 with 0 delay
            if (scanner[0] % ((scanner[1] - 1) * 2) == 0) {
                // Add this layer's severity
                part1 += scanner[0] * scanner[1];
            }
        }

        // Part 2 finds the fewest picoseconds of delay necessary to avoid all scanners
        int index = 0;
        while (index < scanners.length) {
            // If the scanner is at position 0
            if ((scanners[index][0] + part2) % ((scanners[index][1] - 1) * 2) == 0) {
                // Increase the delay
                ++part2;
                // Restart the checking
                index = -1;
            }
            ++index;
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}