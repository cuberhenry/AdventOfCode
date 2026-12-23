import java.util.ArrayList;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 22: Grid Computing";

    public static void main(String[] args) {
        // Take in only the numbers
        int[][] numbers = Library.getIntMatrix(args);

        // The coordinates of the empty node
        int emptyX = 0;
        int emptyY = 0;
        // The minimum wall block the goal node
        int minX = Integer.MAX_VALUE;
        // The number of columns
        int maxX = 0;
        // All nodes
        ArrayList<int[]> nodes = new ArrayList<>();

        // Loop through every node
        for (int i = 0; i < numbers.length; ++i) {
            maxX = numbers[i][0];
            int y = numbers[i][1];
            // Take in relevant information
            int size = numbers[i][2];
            int used = numbers[i][3];
            int avail = numbers[i][4];

            if (size > 99) {
                // Node can't empty
                minX = Math.min(minX, maxX);
            } else if (used == 0) {
                // Node is empty
                emptyX = maxX;
                emptyY = y;
            }

            // Used and Avail
            int[] summary = new int[2];
            summary[0] = used;
            summary[1] = avail;

            nodes.add(summary);
        }

        // The answer to the problem
        int part1 = 0;
        int part2 = 0;

        // Loop through every unordered pair of nodes
        for (int i = 0; i < nodes.size(); ++i) {
            for (int j = i + 1; j < nodes.size(); ++j) {
                // Check both directions
                if (nodes.get(i)[0] != 0 && nodes.get(i)[0] <= nodes.get(j)[1]) {
                    ++part1;
                }
                if (nodes.get(j)[0] != 0 && nodes.get(j)[0] <= nodes.get(i)[1]) {
                    ++part1;
                }
            }
        }

        // Get past the wall
        while (emptyX >= minX) {
            --emptyX;
            ++part2;
        }
        // Get to the edge
        while (emptyY > 0) {
            --emptyY;
            ++part2;
        }
        // Get to the goal data
        while (emptyX < maxX) {
            ++emptyX;
            ++part2;
        }

        // Move the goal data to 0,0
        part2 += 5 * (maxX - 1);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}