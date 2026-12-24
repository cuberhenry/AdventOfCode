import java.util.HashSet;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.Pose;

public class Main {
    private static final String NAME = "Day 10: Pipe Maze";

    public static void main(String[] args) {
        // The map of pipes
        char[][] map = Library.getCharMatrix(args);
        // The coordinates of the beginning of the loop
        int startX = -1;
        int startY = -1;
        while (startX == -1) {
            ++startY;
            startX = Library.indexOf(map[startY], 'S');
        }

        // The list of pipes that are part of the loop
        HashSet<ArrayState> locations = new HashSet<>();
        ArrayState start = new ArrayState(startX, startY);
        locations.add(start);

        // The starting position and orientation
        Pose pose = new Pose(startX, startY);

        // Checking for connections in three directions
        boolean up = startY > 0 && "F7|".contains("" + map[startY - 1][startX]);
        boolean right = startX < map[0].length - 1 && "7J-".contains("" + map[startY][startX + 1]);
        boolean down = startY < map.length - 1 && "LJ|".contains("" + map[startY + 1][startX]);
        // Check each direction
        if (up) {
            // Start by going up
            pose.face(Pose.Direction.NORTH);

            // Set the starting location to the correct pipe
            if (right) {
                map[startY][startX] = 'L';
            } else if (down) {
                map[startY][startX] = '|';
            } else {
                map[startY][startX] = 'J';
            }
        } else if (right) {
            // Start by going right
            pose.face(Pose.Direction.EAST);

            // Set the starting location to the correct pipe
            if (down) {
                map[startY][startX] = 'F';
            } else {
                map[startY][startX] = '-';
            }
        } else {
            // Start by going down
            pose.face(Pose.Direction.SOUTH);

            // Set the starting location to the correct pipe
            map[startY][startX] = '7';
        }

        pose.followPath(map[startY][startX]);

        // Continue until the entire loop has been found
        while (!pose.getPosition().equals(start)) {
            // Add the new location
            locations.add(pose.getPosition());
            // Follow the path
            pose.followPath(map[pose.y()][pose.x()]);
        }

        // The answer to the problem
        int part1 = locations.size() / 2;
        int part2 = 0;

        // Loop through only the inner rows
        for (int y = 1; y < map.length - 1; ++y) {
            // Whether the current location is inside the loop
            boolean inside = false;
            // Loop through every character
            for (int x = 0; x < map[y].length - 1; ++x) {
                // If the location is part of the loop
                if (locations.contains(new ArrayState(x, y))) {
                    // If the pipe is vertically straight
                    if (map[y][x] == '|') {
                        // Guaranteed switch between inside and outside
                        inside = !inside;
                    } else {
                        // Save the pipe shape
                        char letter = map[y][x];
                        // Search for the end of the straight pipe connection
                        ++x;
                        while (map[y][x] == '-') {
                            ++x;
                        }
                        // The pipe shape that ends the straight pipe connection
                        char newL = map[y][x];
                        // If the pipe corners go opposite directions
                        if (letter == 'F' && newL == 'J'
                                || letter == 'L' && newL == '7') {
                            // Switch between inside and outside
                            inside = !inside;
                        }
                    }
                } else if (inside) {
                    // An inner tile found
                    ++part2;
                }
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}