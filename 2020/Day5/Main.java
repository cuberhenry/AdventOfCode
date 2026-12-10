import java.util.HashSet;

import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 5: Binary Boarding";

    public static void main(String[] args) {
        String[] boardingPasses = Library.getStringArray(args);
        // The maximum seat ID
        int part1 = 0;
        // The list of all seats
        HashSet<Integer> seats = new HashSet<>();

        // Loop through every boarding pass
        for (String boardingPass : boardingPasses) {
            // The position of the given seat
            int row = 0;
            int col = 0;

            // Find the row
            for (int i = 0; i < 7; ++i) {
                row <<= 1;
                if (boardingPass.charAt(i) == 'B') {
                    ++row;
                }
            }
            // Find the column
            for (int i = 7; i < 10; ++i) {
                col <<= 1;
                if (boardingPass.charAt(i) == 'R') {
                    ++col;
                }
            }

            // Calculate the seat ID
            int seatID = row * 8 + col;
            // Save the ID
            seats.add(seatID);
            // Part 1 finds the maximum seat ID
            part1 = Math.max(part1, seatID);
        }

        int part2 = part1;

        // Part 2 finds the missing seat ID
        // Starting with the max, decrease until yours is found
        while (seats.contains(part2)) {
            --part2;
        }

        // Print the answer
        Library.print(part1, part2, name);
    }
}