import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 2: Fulminating Farmland";

    public static void main(String[] args) {
        // Take in the input
        String input = Library.getString(args);

        // The answer to the problem
        int part1 = 0;
        int part2 = 0;

        // The path of waypoints
        String path = "roygbv";
        // The number of each waypoint
        int[] counts = new int[path.length()];
        // Loop through every instruction
        for (int i = 0; i < input.length(); ++i) {
            // Always step forward
            ++part1;
            // Step forward until the next matching waypoint is hit
            part1 += (path.indexOf(input.charAt(i)) - part1 % path.length() + 6) % 6;
            // Count the waypoint
            ++counts[path.indexOf(input.charAt(i))];
        }

        // Loop all red waypoints
        part2 = counts[0] * 6;
        // Loop through the other colors
        for (int i = 5; i > 0; --i) {
            if (counts[i] > 0) {
                // Go to the next waypoint color
                part2 += (i - part2 % path.length() + 6) % 6;
                // Continue wrapping around until that color is exhausted
                part2 += 6 * (counts[i] - 1);
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}