import java.util.HashMap;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.Pose;

public class Main {
    private static final String NAME = "Day 3: Crossed Wires";

    public static void main(String[] args) {
        String[][] wires = Library.getStringMatrix(args, ",");

        // The path the wires take
        HashMap<ArrayState, Integer> wirePath1 = new HashMap<>();
        HashMap<ArrayState, Integer> wirePath2 = new HashMap<>();
        // The current values for the first wire
        Pose pos1 = new Pose();
        int dist1 = 0;

        // Loop through each input instruction
        for (String instruction : wires[0]) {
            // Take in the number of steps to take in the given direction
            int steps = Integer.parseInt(instruction.substring(1));
            // Loop through each step
            for (int j = 0; j < steps; ++j) {
                // Increase distance
                ++dist1;
                // Take a step
                pos1.move(instruction.charAt(0));
                // If unvisited, add the current distance
                ArrayState state = pos1.getPosition();
                if (!wirePath1.containsKey(state)) {
                    wirePath1.put(state, dist1);
                }
            }
        }

        // The current values for the second wire
        Pose pos2 = new Pose();
        int dist2 = 0;

        // The minimum distance to the interesection
        int part1 = Integer.MAX_VALUE;
        int part2 = Integer.MAX_VALUE;

        // Loop through each input instruction
        for (String instruction : wires[1]) {
            // Take in the number of steps to move in the given direction
            int steps = Integer.parseInt(instruction.substring(1));
            // Loop through each step
            for (int j = 0; j < steps; ++j) {
                // Increase distance
                ++dist2;
                // Take a step
                pos2.move(instruction.charAt(0));
                // If unvisited, add the current distance
                ArrayState state = pos2.getPosition();
                if (!wirePath2.containsKey(state)) {
                    wirePath2.put(state, dist2);
                }

                // If this is a crossing between the wires
                if (wirePath1.containsKey(state)) {
                    // Part 1 finds the minimum Manhattan distance to the intersection
                    part1 = Math.min(part1, pos2.getAbsolute());

                    // Part 2 finds the minimum wire distance to the intersection
                    part2 = Math.min(part2, wirePath1.get(state) + wirePath2.get(state));
                }
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}