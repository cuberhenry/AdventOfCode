import java.util.HashMap;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.Pose;

public class Main {
    private static final String NAME = "Day 22: Sporifica Virus";

    public static void main(String[] args) {
        // Take in the starting grid
        char[][] input = Library.getCharMatrix(args);
        // The infected nodes
        HashMap<ArrayState, Integer> infected = new HashMap<>();
        for (int y = 0; y < input.length; ++y) {
            for (int x = 0; x < input[y].length; ++x) {
                if (input[y][x] == '#') {
                    infected.put(new ArrayState(new int[] { x, y }), 1);
                }
            }
        }

        // The current position of the virus
        Pose pose = new Pose(input[0].length / 2, input.length / 2, Pose.Direction.NORTH);

        // Make a copy of starting values
        HashMap<ArrayState, Integer> copy = new HashMap<>(infected);
        Pose initialPose = new Pose(pose);

        // The number of infected nodes during a burst
        int part1 = 0;
        int part2 = 0;

        // Perform the simple simulation
        for (int i = 0; i < 10000; ++i) {
            ArrayState state = pose.getPosition();
            // If the node isn't clean
            if (infected.containsKey(state)) {
                // Turn right and clean it
                pose.turnRight();
                infected.remove(state);
            } else {
                // Turn left and infect it
                pose.turnLeft();
                infected.put(state, 0);
                ++part1;
            }

            // Move
            pose.move();
        }

        // Reset
        infected = copy;
        pose = initialPose;

        // Perform the complicated simulation
        for (int i = 0; i < 10000000; ++i) {
            // The current state
            ArrayState state = pose.getPosition();
            // Decide what to do
            switch (infected.getOrDefault(state, 3)) {
                // Is weakened, don't turn and infect it
                case 0 -> {
                    infected.put(state, 1);
                    ++part2;
                }
                // Is infected, turn right and flag it
                case 1 -> {
                    pose.turnRight();
                    infected.put(state, 2);
                }
                // Is flagged, reverse and clean it
                case 2 -> {
                    pose.reverse();
                    infected.remove(state);
                }
                // Is clean, turn left and weaken it
                default -> {
                    pose.turnLeft();
                    infected.put(state, 0);
                }
            }

            // Move
            pose.move();
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}