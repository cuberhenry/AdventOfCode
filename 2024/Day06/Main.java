import java.util.HashSet;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.Pose;

public class Main {
    private static final String NAME = "Day 6: Guard Gallivant";

    public static void main(String[] args) {
        // Take in the starting map
        char[][] map = Library.getCharMatrix(args);

        // The answer to the problem
        int part1 = 0;
        int part2 = 0;

        // The starting coordinates of the guard
        int startX = -1;
        int startY = -1;
        while (startX == -1) {
            ++startY;
            startX = Library.indexOf(map[startY], '^');
        }

        // Every position the guard visits
        HashSet<ArrayState> positions = new HashSet<>();

        {
            // Track the guards position
            Pose pose = new Pose(startX, startY);

            // Continue until broken by the guard leaving the area
            while (pose.peek().inBounds(map[0].length, map.length)) {
                // Look in the given direction
                ArrayState nextPos = pose.peek();

                // Turn if necessary
                if (map[nextPos.get(1)][nextPos.get(0)] == '#') {
                    pose.turnRight();
                    continue;
                }

                // Move to the new spot
                pose.move();

                // Add the new position
                positions.add(pose.getPosition());
            }
        }

        // Save the number of unique positions visited
        part1 = positions.size() + 1;

        // Loop through each position
        for (ArrayState position : positions) {
            // Get the initial position
            int[] pos = position.getArray();
            // Put an obstacle there
            map[pos[1]][pos[0]] = '#';

            // The list of visited positions to find a loop
            HashSet<Pose> history = new HashSet<>();

            // Get the starting position
            Pose pose = new Pose(startX, startY);

            // Continue until the position has already been visited
            while (!history.contains(pose) && pose.peek().inBounds(map[0].length, map.length)) {
                // Add the current position
                history.add(new Pose(pose));
                // Look in the given direction
                ArrayState nextPos = pose.peek();

                // Turn if necessary
                if (map[nextPos.get(1)][nextPos.get(0)] == '#') {
                    pose.turnRight();
                    continue;
                }

                // Move to the new spot
                pose.move();
            }

            // If a cycle was found, count it
            if (history.contains(pose)) {
                ++part2;
            }

            // Revert the obstacle to an empty spot
            map[pos[1]][pos[0]] = '.';
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}