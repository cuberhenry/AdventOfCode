import com.aoc.mylibrary.DisjointSet;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 12: Digital Plumber";

    public static void main(String[] args) {
        // Take in the input
        int[][] input = Library.getIntMatrix(args);

        // All of the house numbers with their corresponding pipes
        DisjointSet<Integer> pipes = new DisjointSet<>();
        for (int[] house : input) {
            // Save the house number
            int number = house[0];
            // Add all the related pipes
            for (int i = 1; i < house.length; ++i) {
                pipes.union(number, house[i]);
            }
        }

        // Part 1 finds the number of houses in the group that contains ID 0
        int part1 = pipes.setSize(0);
        // Part 2 finds the number of groups of houses
        int part2 = pipes.size();

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}