import java.util.ArrayDeque;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 17: Two Steps Forward";

    public static void main(String[] args) {
        // The password for the hashes
        String password = Library.getString(args);
        // An object representing the current coordinates and the path
        record State(int x, int y, String path) {}
        // Breadth first search
        ArrayDeque<State> queue = new ArrayDeque<>();
        // Add the first state
        queue.add(new State(0, 0, ""));
        // The current longest path
        String part1 = "";
        int part2 = 0;

        // Continue until every path has been searched
        while (!queue.isEmpty()) {
            // Grab the current state
            State state = queue.remove();
            String path = state.path();
            int x = state.x();
            int y = state.y();

            // If the vault has been reached
            if (x == 3 && y == 3) {
                if (part1.isBlank()) {
                    part1 = path;
                }
                part2 = path.length();

                continue;
            }

            // Take the current hash string
            String hash = Library.md5(password + path, true);

            // If there is a door up and it's unlocked
            if (hash.charAt(0) > 'a' && y > 0) {
                queue.add(new State(x, y - 1, path + "U"));
            }

            // If there is a door right and it's unlocked
            if (hash.charAt(3) > 'a' && x < 3) {
                queue.add(new State(x + 1, y, path + "R"));
            }

            // If there is a door down and it's unlocked
            if (hash.charAt(1) > 'a' && y < 3) {
                queue.add(new State(x, y + 1, path + "D"));
            }

            // If there is a door left and it's unlocked
            if (hash.charAt(2) > 'a' && x > 0) {
                queue.add(new State(x - 1, y, path + "L"));
            }
        }

        // Print the length of the longest path
        Library.print(part1, part2, NAME);
    }
}