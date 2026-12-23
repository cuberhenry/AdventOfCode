import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 20: Donut Maze";

    public static void main(String[] args) {
        char[][] map = Library.getCharMatrix(args);

        // The source and destination for each portal
        HashMap<String, String> portals = new HashMap<>();
        // Start and destination coordinates
        int startX = 0;
        int startY = 0;
        int destX = 0;
        int destY = 0;
        String initial = "";

        // Loop through the whole map looking for portals
        for (int i = 0; i < map.length - 1; ++i) {
            for (int j = 0; j < map[0].length - 1; ++j) {
                // If it's alphabetic
                if (Character.isAlphabetic(map[i][j])) {
                    String name;
                    int x;
                    int y;
                    // Top-down name
                    if (Character.isAlphabetic(map[i + 1][j])) {
                        // Make the name
                        name = "" + map[i][j] + map[i + 1][j];
                        x = j;
                        // Find the entrance to the portal
                        if (i > 0 && map[i - 1][j] == '.') {
                            y = i - 1;
                        } else {
                            y = i + 2;
                        }
                        // Left-right name
                    } else if (Character.isAlphabetic(map[i][j + 1])) {
                        // Make the name
                        name = "" + map[i][j] + map[i][j + 1];
                        y = i;
                        // Find the entrance to the portal
                        if (j > 0 && map[i][j - 1] == '.') {
                            x = j - 1;
                        } else {
                            x = j + 2;
                        }
                    } else {
                        // Character was the end of a name, skip
                        continue;
                    }
                    // Entrance
                    if (name.equals("AA")) {
                        initial = x + " " + y + " 0";
                        startX = x;
                        startY = y;
                        // Exit
                    } else if (name.equals("ZZ")) {
                        destX = x;
                        destY = y;
                        // Found the other end
                    } else if (portals.containsKey(name)) {
                        String other = portals.get(name);
                        portals.remove(name);
                        portals.put(x + " " + y, other);
                        portals.put(other, x + " " + y);
                    } else {
                        // Only found the first end
                        portals.put(name, x + " " + y);
                    }
                }
            }
        }

        // Fill in dead ends
        // Loop through each inner square
        for (int i = 3; i < map.length - 3; ++i) {
            for (int j = 3; j < map[i].length - 3; ++j) {
                // If it's open and has three walls, it's a dead end
                if (map[i][j] == '.') {
                    int count = 0;
                    if (map[i - 1][j] == '#') {
                        ++count;
                    }
                    if (map[i + 1][j] == '#') {
                        ++count;
                    }
                    if (map[i][j - 1] == '#') {
                        ++count;
                    }
                    if (map[i][j + 1] == '#') {
                        ++count;
                    }
                    if (count >= 3) {
                        // Fill it in
                        map[i][j] = '#';
                        // Back up to check for new dead ends
                        --i;
                        --j;
                    }
                }
            }
        }

        int part1 = bfs(map, portals, initial, startX, startY, destX, destY, 1);
        int part2 = bfs(map, portals, initial, startX, startY, destX, destY, 2);

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    private static int bfs(char[][] map, HashMap<String, String> portals, String initial,
            int startX, int startY, int destX, int destY, int part) {
        // The queue of locations to visit
        ArrayList<String> queue = new ArrayList<>();
        queue.add(initial);
        // History to not repeat
        HashSet<String> visited = new HashSet<>();
        visited.add(initial);

        // The number of steps
        int steps = 0;
        // Continue until the exit is found
        while (true) {
            // Increase steps
            ++steps;
            // Save all the locations you can get to in one more step
            ArrayList<String> newQueue = new ArrayList<>();
            // Continue for all the current locations
            while (!queue.isEmpty()) {
                // Get the three values
                String[] state = queue.removeFirst().split(" ");
                int x = Integer.parseInt(state[0]);
                int y = Integer.parseInt(state[1]);
                int depth = Integer.parseInt(state[2]);

                // Loop in each direction and through portals
                for (int i = 0; i < 5; ++i) {
                    int newX = x;
                    int newY = y;
                    int newDepth = depth;
                    switch (i) {
                        case 0 -> { --newX; }
                        case 1 -> { --newY; }
                        case 2 -> { ++newX; }
                        case 3 -> { ++newY; }
                        case 4 -> {
                            // Skip if not a portal
                            if (portals.containsKey(x + " " + y)) {
                                // Get the other end of the portal
                                String[] split = portals.get(x + " " + y).split(" ");
                                newX = Integer.parseInt(split[0]);
                                newY = Integer.parseInt(split[1]);

                                // Part 1 stays in a single plane
                                // Part 2 changes depths through portals
                                if (part == 2) {
                                    if (x == 2 || y == 2 || x == map[0].length - 3
                                            || y == map.length - 3) {
                                        --newDepth;
                                        if (newDepth < 0) {
                                            continue;
                                        }
                                    } else {
                                        ++newDepth;
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    }

                    // Can't access the start or end unless depth is 0
                    if (part == 2) {
                        if (newX == startX && newY == startY
                                || newX == destX && newY == destY && depth != 0) {
                            continue;
                        }
                    }

                    // Skip visited locations
                    if (!visited.contains(newX + " " + newY + " " + newDepth)
                            && map[newY][newX] == '.') {
                        // Destination has been found
                        if (destX == newX && destY == newY) {
                            // Return the answer
                            return steps;
                        }

                        // Add the new location
                        visited.add(newX + " " + newY + " " + newDepth);
                        newQueue.add(newX + " " + newY + " " + newDepth);
                    }
                }
            }
            queue = newQueue;
        }
    }
}