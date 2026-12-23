import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.IntCode;
import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.Pose;

public class Main {
    private static final String NAME = "Day 11: Space Police";

    public static void main(String[] args) {
        // Get the input
        long[] input = Library.getLongArray(args);

        // The list of white panels
        HashMap<ArrayState, Boolean> painted = new HashMap<>();
        // Part 1 finds the number of squares painted starting on black
        paint(painted, input);
        int part1 = painted.size();

        // Part 2 finds the message painted starting on white
        painted.clear();
        painted.put(new ArrayState(0, 0), true);
        paint(painted, input);

        // Find the bounds of the white paint
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;
        for (Entry<ArrayState, Boolean> panel : painted.entrySet()) {
            if (Boolean.TRUE.equals(panel.getValue())) {
                int x = panel.getKey().getArray()[0];
                int y = panel.getKey().getArray()[1];
                // Save the new boundaries
                minX = Math.min(minX, x);
                maxX = Math.max(maxX, x);
                minY = Math.min(minY, y);
                maxY = Math.max(maxY, y);
            }
        }

        // Convert the painted panels into a grid
        boolean[][] grid = new boolean[maxY - minY + 1][maxX - minX + 1];
        for (int i = maxY; i >= minY; --i) {
            for (int j = minX; j <= maxX; ++j) {
                grid[i - minY][j - minX] = painted.getOrDefault(new ArrayState(j, i), false);
            }
        }
        // Read the message
        String part2 = Library.read(grid);

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    private static void paint(HashMap<ArrayState, Boolean> painted, long[] input) {
        // Create the program
        IntCode program = new IntCode(input);

        // The coordinates of the robot
        Pose pose = new Pose();

        // Continue until the program finishes
        while (!program.isFinished()) {
            ArrayState pos = pose.getPosition();
            // Give the robot whether it's on white or black
            program.addInput(Boolean.TRUE.equals(painted.getOrDefault(pos, false)) ? 1 : 0);
            // Get the output
            List<Long> output = program.run();
            // Add whether the spot is painted white or black
            painted.put(pos, output.getFirst() == 1);
            // Move the droid in the given direction
            pose.turn(output.getLast() == 0 ? 'L' : 'R');
            pose.move();
        }
    }
}