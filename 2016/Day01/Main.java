import java.util.HashSet;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.Pose;

public class Main {
    private static final String NAME = "Day 1: No Time for a Taxicab";

    public static void main(String[] args) {
        // The list of instructions
        String[] input = Library.getStringArray(args, ", ");
        Pose pose = new Pose();

        // Part 2 finds the first location visited twice
        int part2 = -1;
        // All visited positions
        HashSet<ArrayState> positions = new HashSet<>();
        // Add the starting position
        positions.add(pose.getPosition());

        // Loop through every instruction
        for (String instruction : input) {
            // Turn in the desired direction
            pose.turn(instruction.charAt(0));

            // Grab the distance to be travelled
            int distance = Integer.parseInt(instruction.substring(1));

            // Move distance in direction but keeping track of every position
            for (int i = 0; i < distance; ++i) {
                pose.move();

                // If the first intersection hasn't been found yet
                if (part2 == -1) {
                    // If visited before
                    if (positions.contains(pose.getPosition())) {
                        // Save the distance
                        part2 = pose.getAbsolute();
                    } else {
                        // Add the current position
                        positions.add(pose.getPosition());
                    }
                }
            }
        }

        // Part 1 finds where you end up after the instructions
        int part1 = pose.getAbsolute();

        // Print the distance
        Library.print(part1, part2, NAME);
    }
}