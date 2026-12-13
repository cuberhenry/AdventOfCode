import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.PriorityQueue;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 12: Unfathomable Workshop";

    public static void main(String[] args) {
        // Part 2 doesn't require any code
        String part2 = "Deliver The Supplies";

        // Take in the input
        String[][] input = Library.getStringMatrix(args, "\n\n\n", "\n\n");

        // Save both versions of each room
        HashMap<Character, char[][]> recursive = new HashMap<>();
        HashMap<Character, char[][]> mundane = new HashMap<>();

        // Loop through each room
        for (String[] room : input) {
            // Save the room's name
            char roomChar = room[0].charAt(6);
            // Add each grid
            recursive.put(roomChar, Library.toCharMatrix(room[1]));
            mundane.put(roomChar, Library.toCharMatrix(room[2]));
        }

        // The answer to the problem
        long part1 = 0;

        /**
         * A representation of a route from one doorway in a room to another.
         * 
         * @param room   the name of the room
         * @param source the door to start at
         * @param dest   the door to end at
         */
        record Route(char room, char source, char dest) {}

        // The size of the square workshop rooms
        int workshopSize = mundane.get('T').length;
        // Add the positions of each doorway
        HashMap<ArrayState, Character> doorways = new HashMap<>();
        doorways.put(new ArrayState(new int[] { 0, workshopSize / 2 }), 'L');
        doorways.put(new ArrayState(new int[] { workshopSize - 1, workshopSize / 2 }), 'R');
        doorways.put(new ArrayState(new int[] { workshopSize / 2, 0 }), 'U');
        doorways.put(new ArrayState(new int[] { workshopSize / 2, workshopSize - 1 }), 'D');

        // The distances across each room from each doorway to each other doorway
        HashMap<Route, Long> distances = new HashMap<>();

        // Loop through each room
        for (char roomChar : mundane.keySet()) {
            char[][] room = mundane.get(roomChar);
            // Loop through each doorway
            for (ArrayState initialState : doorways.keySet()) {
                // Start a BFS to find the shortest distance to each other doorway
                LinkedList<ArrayState> queue = new LinkedList<>();
                HashSet<ArrayState> history = new HashSet<>();
                queue.add(initialState);
                history.add(initialState);
                for (long steps = 1; !queue.isEmpty(); ++steps) {
                    LinkedList<ArrayState> newQueue = new LinkedList<>();
                    for (ArrayState state : queue) {
                        int[] pos = state.getArray();
                        // Move in each direction
                        for (int i = 0; i < 4; ++i) {
                            int x = pos[0];
                            int y = pos[1];
                            switch (i) {
                                case 0 -> ++x;
                                case 1 -> --x;
                                case 2 -> ++y;
                                case 3 -> --y;
                            }
                            // Don't go into a wall or beyond the bounds
                            if (x < 0 || y < 0 || x >= workshopSize || y >= workshopSize
                                    || room[y][x] == '#') {
                                continue;
                            }
                            ArrayState newState = new ArrayState(new int[] { x, y });
                            if (history.contains(newState)) {
                                continue;
                            }
                            // If a door has been found, add the distance
                            if (doorways.containsKey(newState)) {
                                distances.put(new Route(roomChar, doorways.get(initialState),
                                        doorways.get(newState)), steps);
                                continue;
                            }
                            history.add(newState);
                            newQueue.add(newState);
                        }
                    }

                    queue = newQueue;
                }
            }
        }

        /**
         * The position within a recursive room.
         * 
         * @param x    the x position within the room
         * @param y    the y position within the room
         * @param door the door within the recursive room
         */
        record Position(int x, int y, char door) {}

        // Recurse 8 times, plus one initial
        for (int i = 0; i < 9; ++i) {
            // The new distances one recursion up
            HashMap<Route, Long> newDists = new HashMap<>();

            // Loop through each room
            for (char roomChar : recursive.keySet()) {
                char[][] room = recursive.get(roomChar);
                // Loop through each doorway
                // In this puzzle, it is assumed the only path into each recursive room is through
                // the center of the side. This does not guarantee the shortest distance for other
                // types of inputs.
                for (ArrayState initialState : doorways.keySet()) {
                    char side = doorways.get(initialState);
                    // The shortest distances to each doorway within the recursive rooms
                    HashMap<Position, Long> shortestDists = new HashMap<>();
                    PriorityQueue<Position> queue = new PriorityQueue<>(
                            (a, b) -> Long.compare(shortestDists.get(a), shortestDists.get(b)));
                    HashSet<Position> inQueue = new HashSet<>();

                    int[] initialArray = initialState.getArray();
                    Position initialPos = new Position(initialArray[0], initialArray[1], side);

                    shortestDists.put(initialPos, 0L);
                    queue.add(initialPos);
                    inQueue.add(initialPos);

                    // Continue until the shortest distances have been found to every doorway
                    while (!queue.isEmpty()) {
                        Position pos = queue.remove();
                        inQueue.remove(pos);
                        // Loop through each other doorway
                        for (char doorway : doorways.values()) {
                            if (pos.door() != doorway) {
                                Position newPos = new Position(pos.x(), pos.y(), doorway);
                                Route route = new Route(room[pos.y()][pos.x()], pos.door(),
                                        doorway);
                                // If there's no path there, continue
                                if (!distances.containsKey(route)) {
                                    continue;
                                }
                                // Calculate the new distance if traveled to from this doorway
                                long newDist = distances.get(route) + shortestDists.get(pos);
                                if (newDist < shortestDists.getOrDefault(newPos, Long.MAX_VALUE)) {
                                    shortestDists.put(newPos, newDist);
                                    // Only look around the new position if it's closer than before
                                    if (!inQueue.contains(newPos)) {
                                        queue.add(newPos);
                                        inQueue.add(newPos);
                                    }
                                }
                            }
                        }

                        // Check through the current doorway
                        int x = pos.x();
                        int y = pos.y();
                        // Switch rooms
                        switch (pos.door()) {
                            case 'L' -> --x;
                            case 'U' -> --y;
                            case 'D' -> ++y;
                            case 'R' -> ++x;
                        }
                        if (x < 0 || y < 0 || x >= workshopSize || y >= workshopSize) {
                            continue;
                        }

                        long newDist = shortestDists.get(pos) + 1;
                        // Switch doorways
                        char newDoor = switch (pos.door()) {
                            case 'L' -> 'R';
                            case 'U' -> 'D';
                            case 'D' -> 'U';
                            default -> 'L';
                        };
                        Position newPos = new Position(x, y, newDoor);
                        // Check for a new shorter distance
                        if (newDist < shortestDists.getOrDefault(newPos, Long.MAX_VALUE)) {
                            shortestDists.put(newPos, newDist);
                            if (!inQueue.contains(newPos)) {
                                queue.add(newPos);
                                inQueue.add(newPos);
                            }
                        }
                    }

                    // Check every destination doorway
                    for (ArrayState destState : doorways.keySet()) {
                        if (initialState == destState) {
                            continue;
                        }
                        char otherSide = doorways.get(destState);
                        int[] destArray = destState.getArray();
                        Position destPos = new Position(destArray[0], destArray[1], otherSide);
                        // If there's a valid path from one door to the other, save the distance
                        if (shortestDists.containsKey(destPos)) {
                            newDists.put(new Route(roomChar, side, otherSide),
                                    shortestDists.get(destPos));
                        }
                    }
                }
            }

            // Step out one recursion
            distances = newDists;
        }

        // Get the distance in room T from the center of the left to the center of the right
        // Again, this solution will not work for other types of inputs
        part1 = distances.get(new Route('T', 'L', 'R'));

        // Print the answer
        Library.print(part1, part2, name);
    }
}