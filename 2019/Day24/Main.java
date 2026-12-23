import java.util.HashSet;
import java.util.Set;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.GameOfLife;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 24: Planet of Discord";

    public static void main(String[] args) {
        // Take in the input
        char[][] grid = Library.getCharMatrix(args);

        // Part 1 finds the first repeated biodiversity rating
        GameOfLife gameOfLife = new GameOfLife(2);
        gameOfLife.importGrid(grid);
        gameOfLife.addPersist(1);
        gameOfLife.addCreate(1);
        gameOfLife.addCreate(2);
        gameOfLife.setExpand(false);
        gameOfLife.setDiagonal(false);

        // History to find the first duplicate
        HashSet<String> history = new HashSet<>();
        String state = gameOfLife.toString();

        // Continue until duplicated
        while (!history.contains(state)) {
            history.add(state);
            gameOfLife.step();
            state = gameOfLife.toString();
        }

        Set<ArrayState> alive = gameOfLife.getAlive();

        // The rating is an integer representation from least to most significant bit
        int part1 = 0;
        // Loop through each spot backwards
        for (int i = 4; i >= 0; --i) {
            for (int j = 4; j >= 0; --j) {
                // Multiply by 2
                part1 <<= 1;
                // Add if there's a bug
                if (alive.contains(new ArrayState(new int[] { j, i }))) {
                    ++part1;
                }
            }
        }

        // Part 2 finds the number of bugs after 200 minutes with recursion
        // An abstracted representation of bugs existing at "x y depth"
        gameOfLife = new GameOfLife(3);
        gameOfLife.importGrid(grid);
        Set<ArrayState> bugs = gameOfLife.getAlive();

        // Loop through each minute
        for (int i = 0; i < 200; ++i) {
            HashSet<ArrayState> newBugs = new HashSet<>();

            // Loop through each possible depth
            for (int depth = -1 - i / 2; depth <= i / 2 + 1; ++depth) {
                // Loop through each spot
                for (int y = 0; y < 5; ++y) {
                    for (int x = 0; x < 5; ++x) {
                        // Middles can't have bugs
                        if (y == 2 && x == 2) {
                            continue;
                        }
                        // The number of adjacent bugs
                        int count = 0;
                        // Look in each direction
                        for (int m = 0; m < 4; ++m) {
                            switch (m) {
                                // Up
                                case 0 -> {
                                    if (y == 0) {
                                        // Back out one depth
                                        if (bugs.contains(
                                                new ArrayState(new int[] { 2, 1, depth - 1 }))) {
                                            ++count;
                                        }
                                    } else if (y == 3 && x == 2) {
                                        // Go in one depth
                                        for (int n = 0; n < 5; ++n) {
                                            if (bugs.contains(new ArrayState(
                                                    new int[] { n, 4, depth + 1 }))) {
                                                ++count;
                                            }
                                        }
                                    } else if (bugs.contains(
                                            new ArrayState(new int[] { x, y - 1, depth }))) {
                                        // Just look up
                                        ++count;
                                    }
                                }
                                // Right
                                case 1 -> {
                                    if (x == 4) {
                                        // Back out one depth
                                        if (bugs.contains(
                                                new ArrayState(new int[] { 3, 2, depth - 1 }))) {
                                            ++count;
                                        }
                                    } else if (y == 2 && x == 1) {
                                        // Go in one depth
                                        for (int n = 0; n < 5; ++n) {
                                            if (bugs.contains(new ArrayState(
                                                    new int[] { 0, n, depth + 1 }))) {
                                                ++count;
                                            }
                                        }
                                    } else if (bugs.contains(
                                            new ArrayState(new int[] { x + 1, y, depth }))) {
                                        // Just look right
                                        ++count;
                                    }
                                }
                                // Down
                                case 2 -> {
                                    if (y == 4) {
                                        // Back out one depth
                                        if (bugs.contains(
                                                new ArrayState(new int[] { 2, 3, depth - 1 }))) {
                                            ++count;
                                        }
                                    } else if (y == 1 && x == 2) {
                                        // Go in one depth
                                        for (int n = 0; n < 5; ++n) {
                                            if (bugs.contains(new ArrayState(
                                                    new int[] { n, 0, depth + 1 }))) {
                                                ++count;
                                            }
                                        }
                                    } else if (bugs.contains(
                                            new ArrayState(new int[] { x, y + 1, depth }))) {
                                        // Just look down
                                        ++count;
                                    }
                                }
                                // Left
                                case 3 -> {
                                    if (x == 0) {
                                        // Back out one depth
                                        if (bugs.contains(
                                                new ArrayState(new int[] { 1, 2, depth - 1 }))) {
                                            ++count;
                                        }
                                    } else if (y == 2 && x == 3) {
                                        // Go in one depth
                                        for (int n = 0; n < 5; ++n) {
                                            if (bugs.contains(new ArrayState(
                                                    new int[] { 4, n, depth + 1 }))) {
                                                ++count;
                                            }
                                        }
                                    } else if (bugs.contains(
                                            new ArrayState(new int[] { x - 1, y, depth }))) {
                                        // Just look left
                                        ++count;
                                    }
                                }
                            }
                        }
                        // Add a bug if it survives or is created
                        ArrayState newState = new ArrayState(new int[] { x, y, depth });
                        if (count == 1 || count == 2 && !bugs.contains(newState)) {
                            newBugs.add(newState);
                        }
                    }
                }
            }

            bugs = newBugs;
        }

        int part2 = bugs.size();

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}