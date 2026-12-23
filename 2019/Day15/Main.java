import java.util.HashMap;
import java.util.Stack;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.IntCode;
import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.Pose;

public class Main {
    private static final String NAME = "Day 15: Oxygen System";

    public static void main(String[] args) {
        // Create the program
        IntCode program = Library.getIntCode(args);

        // The map of grid pieces found so far
        HashMap<ArrayState, Character> map = new HashMap<>();
        // The coordinates of the droid
        Pose pose = new Pose();
        // Starts on an open spot
        map.put(pose.getPosition(), 'S');

        // All of the moves performed from the starting spot
        Stack<Pose.Direction> moves = new Stack<>();

        // The coordinates of the oxygen tank
        ArrayState oxygen = null;

        int minX = 0;
        int minY = 0;
        int maxX = 0;
        int maxY = 0;

        // Continue until every unknown spot has been identified
        while (true) {
            // The direction in which to look
            Pose.Direction dir = null;
            for (Pose.Direction direction : Pose.Direction.values()) {
                if (!map.containsKey(pose.peek(direction))) {
                    dir = direction;
                    break;
                }
            }
            if (dir == null) {
                if (moves.isEmpty()) {
                    break;
                }
                dir = moves.pop().reverse();

                program.addInput(switch (dir) {
                    case NORTH -> 1;
                    case SOUTH -> 2;
                    case WEST -> 3;
                    case EAST -> 4;
                });
                program.run();
                pose.move(dir);
                continue;
            }

            // Add the input
            program.addInput(switch (dir) {
                case NORTH -> 1;
                case SOUTH -> 2;
                case WEST -> 3;
                case EAST -> 4;
            });
            // Get the response
            long response = program.run().getLast();
            // Look in the given direction
            ArrayState state = pose.peek(dir);
            // Wall, don't move
            if (response == 0) {
                // Add a wall there
                map.put(state, '#');
                minX = Math.min(minX, state.getArray()[0]);
                maxX = Math.max(maxX, state.getArray()[0]);
                minY = Math.min(minY, state.getArray()[1]);
                maxY = Math.max(maxY, state.getArray()[1]);
            } else {
                // The move actually happened
                pose.move(dir);
                moves.add(dir);
                // Add an open spot
                if (!map.containsKey(state)) {
                    map.put(state, '.');
                    minX = Math.min(minX, state.getArray()[0]);
                    maxX = Math.max(maxX, state.getArray()[0]);
                    minY = Math.min(minY, state.getArray()[1]);
                    maxY = Math.max(maxY, state.getArray()[1]);
                }
                // If it's the oxygen tank, save the coordinates
                if (response == 2) {
                    oxygen = state;
                }
            }
        }

        // Part 1 finds the distance from start to the oxygen tank
        long part1 = Library.getSteps(map, oxygen, 'S');
        // Part 2 finds the number of minutes to fill the whole ship with oxygen
        long part2 = Library.getSteps(map, oxygen);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}