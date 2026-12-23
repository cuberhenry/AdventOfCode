import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 7: The Treachery of Whales";

    public static void main(String[] args) {
        // Take in all the crab positions
        int[] positions = Library.getIntArray(args);
        // Start at the leftmost crab
        int position = Library.min(positions);

        // Add up the inital fuel required
        int part1 = 0;
        int part2 = 0;
        for (int pos : positions) {
            // Part 1 adds one fuel per crab move
            part1 += pos - position;

            // Part 2 adds fuel equal to each distance the crab moves to
            int diff = pos - position;
            part2 += (diff * (diff + 1)) / 2;
        }

        boolean found1 = false;
        boolean found2 = false;

        // Continue until a greater fuel is found
        while (!found1 || !found2) {
            // Start with the previous fuel
            int newPart1 = part1;
            int newPart2 = part2;

            // Loop through each fuel
            for (int pos : positions) {
                // If the new position is closer, subtract a fuel
                // Otherwise, add a fuel
                if (pos > position) {
                    --newPart1;
                } else {
                    ++newPart1;
                }

                // If the new position is closer, subtract the distance
                // Otherwise, add the distance
                if (pos > position) {
                    newPart2 -= pos - position;
                } else {
                    newPart2 += position - pos + 1;
                }
            }

            // If the fuel is greater, the minimum is found
            if (newPart1 > part1) {
                found1 = true;
            }
            if (newPart2 > part2) {
                found2 = true;
            }
            // Continue to the next position
            ++position;
            if (!found1) {
                part1 = newPart1;
            }
            if (!found2) {
                part2 = newPart2;
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}