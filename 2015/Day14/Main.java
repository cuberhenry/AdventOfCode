import java.util.HashSet;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 14: Reindeer Olympics";

    public static void main(String[] args) {
        int[][] input = Library.getIntMatrix(args);

        // An array list of reindeer with an int array of:
        // [speed, burstTime, cycleTime, distance, score]
        int[][] reindeer = new int[input.length][5];

        // Loop through every reindeer
        for (int i = 0; i < input.length; ++i) {
            int[] line = input[i];
            // Collect the information
            reindeer[i][0] = line[0];
            reindeer[i][1] = line[1];
            reindeer[i][2] = line[2] + line[1];
        }

        // Loop through every second of the race
        for (int i = 0; i < 2503; ++i) {
            // The furthest reindeer's distance
            int max = -1;
            // The indexes of the furthest deer
            HashSet<Integer> index = new HashSet<>();
            // Loop through every deer
            for (int j = 0; j < reindeer.length; ++j) {
                // Grab the deer
                int[] deer = reindeer[j];
                // If the deer is ready to move, move it
                if (i % deer[2] < deer[1]) {
                    deer[3] += deer[0];
                }
                // If the deer is futher than other deer
                if (deer[3] > max) {
                    // Other reindeer don't get the point
                    index.clear();
                    // Set the new maximum
                    max = deer[3];
                }
                // Add the deer to indexes if it gets a point
                if (deer[3] == max) {
                    index.add(j);
                }
            }
            // Loop through every deer that deserves a point and give it one
            for (int j : index) {
                ++reindeer[j][4];
            }
        }

        // The answer to the problem
        int part1 = 0;
        int part2 = 0;

        // Loop through every deer
        for (int[] deer : reindeer) {
            // Part 1 finds the furthest deer after 2503 seconds
            part1 = Math.max(part1, deer[3]);
            // Part 2 finds the deer with the most points after 2503 seconds
            part2 = Math.max(part2, deer[4]);
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}