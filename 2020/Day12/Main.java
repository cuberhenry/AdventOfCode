import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.Pose;

public class Main {
    private static final String NAME = "Day 12: Rain Risk";

    public static void main(String[] args) {
        String[] input = Library.getStringArray(args);
        // The ship's position
        Pose pose = new Pose(Pose.Direction.EAST);
        int x2 = 0;
        int y2 = 0;
        // The waypoint's position
        int wayX = 10;
        int wayY = 1;

        // Continue for each instruction
        for (String line : input) {
            // Take in the next instruction and pull apart the information
            char instruction = line.charAt(0);
            int num = Integer.parseInt(line.substring(1));

            // Part 1 reads the directions for the ship
            switch (instruction) {
                // Move
                case 'N', 'E', 'S', 'W', 'F' -> pose.move(instruction, num);
                // Turn
                case 'L', 'R' -> {
                    for (int i = 0; i < num; i += 90) {
                        pose.turn(instruction);
                    }
                }
            }

            // Part 2 reads the directions using a waypoint
            switch (instruction) {
                // Move the waypoint north
                case 'N' -> wayY += num;
                // Move the waypoint east
                case 'E' -> wayX += num;
                // Move the waypoint south
                case 'S' -> wayY -= num;
                // Move the waypoint west
                case 'W' -> wayX -= num;
                // Rotate the waypoint counterclockwise around the ship
                case 'L' -> {
                    switch (num / 90) {
                        case 1 -> {
                            int helper = wayX;
                            wayX = x2 - (wayY - y2);
                            wayY = y2 + (helper - x2);
                        }
                        case 2 -> {
                            wayX = x2 - (wayX - x2);
                            wayY = y2 - (wayY - y2);
                        }
                        case 3 -> {
                            int helper = wayX;
                            wayX = x2 + (wayY - y2);
                            wayY = y2 - (helper - x2);
                        }
                    }
                }
                // Rotate the waypoint clockwise around the shipt
                case 'R' -> {
                    switch (num / 90) {
                        case 1 -> {
                            int helper = wayX;
                            wayX = x2 + (wayY - y2);
                            wayY = y2 - (helper - x2);
                        }
                        case 2 -> {
                            wayX = x2 - (wayX - x2);
                            wayY = y2 - (wayY - y2);
                        }
                        case 3 -> {
                            int helper = wayX;
                            wayX = x2 - (wayY - y2);
                            wayY = y2 + (helper - x2);
                        }
                    }
                }
                // Move toward the waypoint
                case 'F' -> {
                    int yDiff = (wayY - y2) * num;
                    int xDiff = (wayX - x2) * num;
                    y2 += yDiff;
                    wayY += yDiff;
                    x2 += xDiff;
                    wayX += xDiff;
                }
            }
        }

        // Get the ending Manhattan distance
        int part1 = pose.getAbsolute();
        int part2 = Math.abs(x2) + Math.abs(y2);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}