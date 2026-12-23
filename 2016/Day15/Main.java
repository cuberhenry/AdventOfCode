import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 15: Timing is Everything";

    public static void main(String[] args) {
        int[][] discs = Library.getIntMatrix(args);

        // The answer to the problem
        int part1 = 0;
        // The change to ensure previous discs aren't lost
        int step = 1;
        // The time it takes to fall to this disc
        int i = 1;
        // For each disc
        for (int[] disc : discs) {
            // The number of positions on this disc
            int size = disc[1];
            // The starting position of this disc
            int pos = disc[3];

            // Find the time that it falls through this disc
            while ((part1 + i + pos - size) % size != 0) {
                part1 += step;
            }

            // Account for this disc later
            step *= size;
            ++i;
        }

        // Add a size 11 disc
        int part2 = part1;
        while ((part2 + i) % 11 != 0) {
            part2 += step;
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}