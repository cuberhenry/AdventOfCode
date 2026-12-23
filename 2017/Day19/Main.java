import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.Pose;

public class Main {
    private static final String NAME = "Day 19: A Series of Tubes";

    public static void main(String[] args) {
        // Get the map
        char[][] map = Library.getCharMatrix(args);

        // The starting position
        Pose pose = new Pose(Library.indexOf(map[0], '|'), 0, Pose.Direction.SOUTH);
        // The answers to Parts 1 and 2 respectively
        StringBuilder part1 = new StringBuilder();
        int part2 = 0;

        // Continue travelling until the end of the path is reached
        while (pose.y() >= 0 && pose.x() >= 0 && pose.y() < map.length && pose.x() < map[0].length
                && map[pose.y()][pose.x()] != ' ') {
            char currPos = map[pose.y()][pose.x()];
            // If the current position is a letter, add it to answer
            if (Character.isLetter(currPos)) {
                part1.append(currPos);
            }

            // If the current position is a crossroads
            if (currPos == '+') {
                // Try turning left
                pose.turnLeft();
                pose.move();

                // If nothing is there, turn around
                if (pose.y() < 0 || pose.x() < 0 || pose.y() >= map.length
                        || pose.x() >= map[0].length || map[pose.y()][pose.x()] == ' ') {
                    pose.reverse();
                    pose.move(2);
                }
            } else {
                pose.move();
            }

            // Increment the number of steps taken
            ++part2;
        }

        // Print the answer
        Library.print(part1.toString(), part2, NAME);
    }
}