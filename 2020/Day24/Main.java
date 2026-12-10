import java.util.HashSet;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 24: Lobby Layout";

    public static void main(String args[]) {
        // Take in the input
        String[] input = Library.getStringArray(args);
        // The tiles that are black
        HashSet<ArrayState> black = new HashSet<>();
        // The boundaries of the black tiles
        int minX = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;

        // Part 1 finds the number of black tiles after all the toggles
        // Loop through every input
        for (String line : input) {
            // The coordinates of the new black tile
            int x = 0;
            int y = 0;

            // Loop through every character
            for (int i = 0; i < line.length(); ++i) {
                // Decide a direction based on the character
                switch (line.charAt(i)) {
                    // East
                    case 'e' -> {
                        ++x;
                    }
                    // West
                    case 'w' -> {
                        --x;
                    }
                    // Northwest or northeast
                    case 'n' -> {
                        ++y;
                        if (line.charAt(++i) == 'w') {
                            --x;
                        }
                    }
                    // Southwest or southeast
                    case 's' -> {
                        --y;
                        if (line.charAt(++i) == 'e') {
                            ++x;
                        }
                    }
                }
            }

            // Save the new mins and maxes
            minX = Math.min(minX, x);
            maxX = Math.max(maxX, x);
            minY = Math.min(minY, y);
            maxY = Math.max(maxY, y);
            // Toggle the tile
            ArrayState coords = new ArrayState(new int[] { x, y });
            if (black.contains(coords)) {
                black.remove(coords);
            } else {
                black.add(coords);
            }
        }

        int part1 = black.size();

        // Part 2 finds the number of black tiles after 100 days
        // Loop through 100 days
        for (int i = 0; i < 100; ++i) {
            // Expand the borders by one
            --minX;
            ++maxX;
            --minY;
            ++maxY;
            // All updates happen at the same time
            HashSet<ArrayState> newBlack = new HashSet<>();
            int newMinX = Integer.MAX_VALUE;
            int newMaxX = Integer.MIN_VALUE;
            int newMinY = Integer.MAX_VALUE;
            int newMaxY = Integer.MIN_VALUE;

            // Loop through each tile within the bounds
            for (int x = minX; x <= maxX; ++x) {
                for (int y = minY; y <= maxY; ++y) {
                    // The number of black neighbors
                    int count = 0;
                    for (int j = 0; j < 6; ++j) {
                        int newX = x;
                        int newY = y;
                        switch (j) {
                            case 0 -> ++newX;
                            case 1 -> --newX;
                            case 2 -> ++newY;
                            case 3 -> --newY;
                            case 4 -> {
                                ++newX;
                                --newY;
                            }
                            case 5 -> {
                                --newX;
                                ++newY;
                            }
                        }
                        if (black.contains(new ArrayState(new int[] { newX, newY }))) {
                            ++count;
                        }
                    }

                    // Current state
                    ArrayState state = new ArrayState(new int[] { x, y });
                    // If the tile is black next time, save it
                    boolean isBlack = black.contains(state);
                    if (isBlack && count > 0 && count < 3 || !isBlack && count == 2) {
                        newBlack.add(state);
                        newMinX = Math.min(newMinX, x);
                        newMaxX = Math.max(newMaxX, x);
                        newMinY = Math.min(newMinY, y);
                        newMaxY = Math.max(newMaxY, y);
                    }
                }
            }

            // Move on to the next day
            black = newBlack;
            minX = newMinX;
            maxX = newMaxX;
            minY = newMinY;
            maxY = newMaxY;
        }

        int part2 = black.size();

        // Print the answer
        Library.print(part1, part2, name);
    }
}