import java.util.ArrayList;
import java.util.Stack;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 9: Peaceful Parlor";

    public static void main(String[] args) {
        // Take in the grid
        char[][] mainboard = Library.getCharMatrix(args);
        // The total number of steps necessary to complete a single loop
        int targetSteps = 0;

        // Loop through every tile in the mainboard
        for (int i = 0; i < mainboard.length; ++i) {
            for (int j = 0; j < mainboard[i].length; ++j) {
                // Only pay attention to damaged traces
                if (mainboard[i][j] != '.') {
                    continue;
                }

                // Get all possible traces for this tile
                ArrayList<Character> possibilities = getPossibilities(mainboard, i, j);

                // If it can only be one trace
                if (possibilities.size() == 1) {
                    // Set it
                    mainboard[i][j] = possibilities.getFirst();
                    // Reverse if something previous might now be identifiable
                    if (i > 0 && mainboard[i - 1][j] == '.') {
                        --i;
                        --j;
                    } else if (j > 0 && mainboard[i][j - 1] == '.') {
                        j -= 2;
                    }
                }
            }
        }

        // Part 1 finds the microseconds necessary to print the known traces
        long part1 = printTime(mainboard);

        // The list of damaged traces
        ArrayList<ArrayState> damaged = new ArrayList<>();
        // Loop through every tile in the mainboard
        for (int i = 0; i < mainboard.length; ++i) {
            for (int j = 0; j < mainboard[i].length; ++j) {
                // Add if it should be included in the loop
                if (mainboard[i][j] != '#') {
                    ++targetSteps;
                }
                // Only pay attention to damaged traces
                if (mainboard[i][j] != '.') {
                    continue;
                }

                // Make sure this is a new tile
                ArrayState tile = new ArrayState(new int[] { j, i });
                if (damaged.contains(tile)) {
                    continue;
                }
                damaged.add(tile);
                // Find all the tiles connected to this one through damaged traces
                for (int k = damaged.size() - 1; k < damaged.size(); ++k) {
                    // Look in each direction
                    for (int l = 0; l < 4; ++l) {
                        int x = damaged.get(k).getArray()[0];
                        int y = damaged.get(k).getArray()[1];

                        switch (l) {
                            case 0 -> --x;
                            case 1 -> ++x;
                            case 2 -> --y;
                            case 3 -> ++y;
                        }

                        if (x < 0 || y < 0 || x >= mainboard[0].length || y >= mainboard.length
                                || mainboard[y][x] != '.') {
                            continue;
                        }
                        ArrayState newTile = new ArrayState(new int[] { x, y });
                        if (damaged.contains(newTile)) {
                            continue;
                        }
                        damaged.add(newTile);
                    }
                }
            }
        }

        // Use a stack to keep track of calculated traces
        Stack<ArrayList<Character>> stack = new Stack<>();

        // Loop until every damaged tile has been calculated
        while (stack.size() < damaged.size()) {
            // The next damaged tile
            int[] tile = damaged.get(stack.size()).getArray();
            // What this trace could be
            ArrayList<Character> possibilities = getPossibilities(mainboard, tile[1], tile[0]);
            do {
                // Until the last changed trace with a possibility is found
                while (possibilities.isEmpty()) {
                    // Get the current tile's coordinates
                    tile = damaged.get(stack.size()).getArray();
                    // Reset the trace
                    mainboard[tile[1]][tile[0]] = '.';
                    // Retrieve the previous tile's possibilities
                    possibilities = stack.pop();
                }
                // Get the current tile's coordinates
                tile = damaged.get(stack.size()).getArray();
                // Update the unknown to one of the possibilities
                mainboard[tile[1]][tile[0]] = possibilities.removeFirst();
                // Check to make sure it didn't make a loop
            } while (!check(mainboard, tile[1], tile[0], targetSteps));
            // Current trace has been set, proceed to the next
            stack.push(possibilities);
        }

        // Part 2 finds the microseconds to print the whole board if it makes one continuous circuit
        long part2 = printTime(mainboard);

        // Print the answer
        Library.print(part1, part2, name);
    }

    /**
     * Removes all the characters in the <code>String</code> from the <code>ArrayList</code>
     * 
     * @param list the list to remove characters from
     * @param str  the string of characters to remove
     */
    private static void removeAll(ArrayList<Character> list, String str) {
        for (char c : str.toCharArray()) {
            list.remove(Character.valueOf(c));
        }
    }

    /**
     * Gets all trace possibilities for a given damaged trace
     * 
     * @param mainboard the mainboard
     * @param y         the y-position of the tile
     * @param x         the x-position of the tile
     * @return a list of traces that could go there
     */
    private static ArrayList<Character> getPossibilities(char[][] mainboard, int y, int x) {
        // See which directions the trace can't point to
        // Invalid directions are off the mainboard or blocked by non-matching traces
        boolean notRight = x == mainboard[y].length - 1
                || "FL|".indexOf(mainboard[y][x + 1]) != -1;
        boolean notDown = y == mainboard.length - 1
                || "7F-".indexOf(mainboard[y + 1][x]) != -1;
        boolean notLeft = x == 0
                || "7J|".indexOf(mainboard[y][x - 1]) != -1;
        boolean notUp = y == 0
                || "JL-".indexOf(mainboard[y - 1][x]) != -1;

        // See which directions the trace must point to due to a connecting trace
        boolean right = x != mainboard[y].length - 1
                && "7J-".indexOf(mainboard[y][x + 1]) != -1;
        boolean down = y != mainboard.length - 1
                && "LJ|".indexOf(mainboard[y + 1][x]) != -1;
        boolean left = x != 0
                && "FL-".indexOf(mainboard[y][x - 1]) != -1;
        boolean up = y != 0
                && "F7|".indexOf(mainboard[y - 1][x]) != -1;

        // Initialize the list with all traces
        ArrayList<Character> possibilities = new ArrayList<>();
        for (char c : "F7LJ-|".toCharArray()) {
            possibilities.add(c);
        }
        // Remove invalid traces
        if (right) {
            removeAll(possibilities, "7J|");
        } else if (notRight) {
            removeAll(possibilities, "FL-");
        }
        if (down) {
            removeAll(possibilities, "LJ-");
        } else if (notDown) {
            removeAll(possibilities, "7F|");
        }
        if (up) {
            removeAll(possibilities, "F7-");
        } else if (notUp) {
            removeAll(possibilities, "LJ|");
        }
        if (left) {
            removeAll(possibilities, "FL|");
        } else if (notLeft) {
            removeAll(possibilities, "J7-");
        }

        // Return the remainder
        return possibilities;
    }

    /**
     * Check whether the mainboard has a mini loop
     * 
     * @param mainboard   the mainboard
     * @param i           the y-coordinate of the tile to check
     * @param j           the x-coordinate of the tile to check
     * @param targetSteps the total number of steps if the whole mainboard is one circuit
     * @return false if the tile is on a completed circuit that does not contain
     *         the whole board; else true
     */
    private static boolean check(char[][] mainboard, int i, int j, int targetSteps) {
        // Current x and y coordinates
        int x = j;
        int y = i;
        // Direction
        int dir = switch (mainboard[y][x]) {
            case 'F', 'L', '-' -> 1;
            case '7', '|' -> 2;
            default -> 3;
        };
        // Steps taken so far
        int steps = 0;

        // Continue until a loop has happened
        while (y != i || x != j || steps == 0) {
            ++steps;

            // Move forward
            switch (dir) {
                case 1 -> ++x;
                case 2 -> ++y;
                case 3 -> --x;
                case 4 -> --y;
            }

            // Tile is not on a circuit, return true
            if (mainboard[y][x] == '.') {
                return true;
            }

            // Turn based on the current trace
            switch (mainboard[y][x]) {
                case '7' -> {
                    if (dir == 1)
                        dir = 2;
                    else
                        dir = 3;
                }
                case 'F' -> {
                    if (dir == 3)
                        dir = 2;
                    else
                        dir = 1;
                }
                case 'J' -> {
                    if (dir == 1)
                        dir = 4;
                    else
                        dir = 3;
                }
                case 'L' -> {
                    if (dir == 2)
                        dir = 1;
                    else
                        dir = 4;
                }
            }
        }

        // Return whether the loop completed the entire circuit
        return steps == targetSteps;
    }

    /**
     * Calculates the time in microseconds needed to print the mainboard
     * 
     * @param mainboard the mainboard
     * @return the time in microseconds needed to print the mainboard
     */
    private static long printTime(char[][] mainboard) {
        long microseconds = 0;
        // Loop through every tile
        for (int i = 0; i < mainboard.length; ++i) {
            for (int j = 0; j < mainboard[i].length; ++j) {
                // Add the time needed for that trace
                microseconds += (1 + i + 1000 * j) * switch (mainboard[i][j]) {
                    case '|' -> 2;
                    case '-' -> 3;
                    case 'F' -> 5;
                    case '7' -> 7;
                    case 'L' -> 11;
                    case 'J' -> 13;
                    default -> 0;
                };
            }
        }
        return microseconds;
    }
}