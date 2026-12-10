import java.util.HashMap;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 11: Seating System";

    public static void main(String[] args) {
        // Take in the input
        char[][] grid = Library.getCharMatrix(args);
        // Whether each seat is taken
        HashMap<ArrayState, Boolean> seats1 = new HashMap<>();
        // Take in every row of input
        for (int i = 0; i < grid.length; ++i) {
            for (int j = 0; j < grid[i].length; ++j) {
                if (grid[i][j] == 'L') {
                    seats1.put(new ArrayState(new int[] { j, i }), false);
                }
            }
        }
        HashMap<ArrayState, Boolean> seats2 = new HashMap<>(seats1);

        // Whether a change has been made since the last iteration
        boolean changed = true;
        // Continue until equilibrium is found
        while (changed) {
            // No change yet
            changed = false;
            // All changes happen at the same time
            HashMap<ArrayState, Boolean> nextSeats1 = new HashMap<>();
            HashMap<ArrayState, Boolean> nextSeats2 = new HashMap<>();
            // Loop through every seat
            for (ArrayState state : seats1.keySet()) {
                // Get the coordinates
                int x = state.getArray()[0];
                int y = state.getArray()[1];
                // The number of occupied visible seats
                int count1 = 0;
                int count2 = 0;
                // Loop through every direction
                for (int i = 0; i < 8; ++i) {
                    int nextX = x;
                    int nextY = y;
                    // Move once in that direction
                    switch (i) {
                        case 0 -> {
                            --nextX;
                            --nextY;
                        }
                        case 1 -> {
                            --nextX;
                        }
                        case 2 -> {
                            --nextX;
                            ++nextY;
                        }
                        case 3 -> {
                            ++nextY;
                        }
                        case 4 -> {
                            ++nextX;
                            ++nextY;
                        }
                        case 5 -> {
                            ++nextX;
                        }
                        case 6 -> {
                            ++nextX;
                            --nextY;
                        }
                        case 7 -> {
                            --nextY;
                        }
                    }

                    int nextX2 = nextX;
                    int nextY2 = nextY;

                    // Part 1 finds equilibrium when each seat looks at only adjacent seats
                    // Part 2 finds equilibrium when each seat looks at each visible seat
                    // Continue until beyond the bounds or finding another seat
                    while (!seats2.containsKey(new ArrayState(new int[] { nextX2, nextY2 }))
                            && nextX2 >= 0 && nextY2 >= 0
                            && nextX2 < grid[0].length && nextY2 < grid.length) {
                        switch (i) {
                            case 0 -> {
                                --nextX2;
                                --nextY2;
                            }
                            case 1 -> {
                                --nextX2;
                            }
                            case 2 -> {
                                --nextX2;
                                ++nextY2;
                            }
                            case 3 -> {
                                ++nextY2;
                            }
                            case 4 -> {
                                ++nextX2;
                                ++nextY2;
                            }
                            case 5 -> {
                                ++nextX2;
                            }
                            case 6 -> {
                                ++nextX2;
                                --nextY2;
                            }
                            case 7 -> {
                                --nextY2;
                            }
                        }
                    }

                    // If it's occupied, increase count
                    if (seats1.getOrDefault(new ArrayState(new int[] { nextX, nextY }), false)) {
                        ++count1;
                    }
                    if (seats2.getOrDefault(new ArrayState(new int[] { nextX2, nextY2 }), false)) {
                        ++count2;
                    }
                }

                // If the seat is currently occupied
                if (seats1.get(state)) {
                    // If it's beyond the tolerance
                    if (count1 >= 4) {
                        // The seat empties
                        changed = true;
                        nextSeats1.put(state, false);
                    } else {
                        // The seat remains occupied
                        nextSeats1.put(state, true);
                    }
                    // No other visible occupied seats
                } else if (count1 == 0) {
                    // The seat fills
                    changed = true;
                    nextSeats1.put(state, true);
                } else {
                    // The seat remains empty
                    nextSeats1.put(state, false);
                }
                // If the seat is currently occupied
                if (seats2.get(state)) {
                    // If it's beyond the tolerance
                    if (count2 >= 5) {
                        // The seat empties
                        changed = true;
                        nextSeats2.put(state, false);
                    } else {
                        // The seat remains occupied
                        nextSeats2.put(state, true);
                    }
                    // No other visible occupied seats
                } else if (count2 == 0) {
                    // The seat fills
                    changed = true;
                    nextSeats2.put(state, true);
                } else {
                    // The seat remains empty
                    nextSeats2.put(state, false);
                }
            }
            // Move on to the next state
            seats1 = nextSeats1;
            seats2 = nextSeats2;
        }

        // The number of occupied seats at equilibrium
        int part1 = 0;
        int part2 = 0;
        // Search every seat
        for (ArrayState key : seats1.keySet()) {
            if (seats1.get(key)) {
                ++part1;
            }
            if (seats2.get(key)) {
                ++part2;
            }
        }

        // Print the answer
        Library.print(part1, part2, name);
    }
}