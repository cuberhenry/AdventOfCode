import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 21: Fractal Art";

    public static void main(String[] args) {
        // Get a scanner over the input
        Scanner sc = Library.getScanner(args);

        // The rules as a hashmap, including all iterations of a square
        HashMap<String, String[]> rules = new HashMap<>();
        // Take in every rule
        while (sc.hasNext()) {
            // Get the source and result
            String[] rule = sc.nextLine().split(" => ");
            String[] result = rule[1].split("/");
            rules.put(rule[0], result);

            // Make the source easily rearrangable
            char[] source = rule[0].toCharArray();
            // If it's a 2x2
            if (rule[0].length() == 5) {
                // Rotate it three times
                for (int i = 0; i < 3; ++i) {
                    char helper = source[0];
                    source[0] = source[3];
                    source[3] = source[4];
                    source[4] = source[1];
                    source[1] = helper;
                    // Add it
                    rules.put(String.valueOf(source), result);
                }
            } else {
                // It's a 3x3: rotate 3 times, flip, then rotate 3 times again
                for (int i = 0; i < 7; ++i) {
                    if (i == 3) {
                        // Flip left to right
                        char helper = source[0];
                        source[0] = source[2];
                        source[2] = helper;
                        helper = source[4];
                        source[4] = source[6];
                        source[6] = helper;
                        helper = source[8];
                        source[8] = source[10];
                        source[10] = helper;
                    } else {
                        // Rotate clockwise
                        char helper = source[0];
                        source[0] = source[8];
                        source[8] = source[10];
                        source[10] = source[2];
                        source[2] = helper;
                        helper = source[1];
                        source[1] = source[4];
                        source[4] = source[9];
                        source[9] = source[6];
                        source[6] = helper;
                    }
                    // Add it
                    rules.put(String.valueOf(source), result);
                }
            }
        }

        // Initialize the grid
        ArrayList<String> grid = new ArrayList<>();
        grid.add(".#.");
        grid.add("..#");
        grid.add("###");

        // The answer to the problem
        int part1 = 0;
        int part2 = 0;

        // Loop through every iteration
        for (int i = 0; i < 18; ++i) {
            // Find the number of pixels after 5 iterations
            if (i == 5) {
                for (String row : grid) {
                    part1 += Library.count(row.toCharArray(), '#');
                }
            }

            // Get the size of each split square based on the size of the grid
            int mod = grid.size() % 2 == 0 ? 2 : 3;
            ArrayList<String> newGrid = new ArrayList<>();
            // Loop through each row of new squares
            for (int j = 0; j < grid.size(); j += mod) {
                // Loop through each column
                for (int k = 0; k < grid.size(); k += mod) {
                    // Start by looking at the next mod from the first row
                    StringBuilder square = new StringBuilder(
                            grid.get(j).substring(k, k + mod));
                    for (int l = 1; l < mod; ++l) {
                        square.append("/")
                                .append(grid.get(j + l).substring(k, k + mod));
                    }
                    String[] newSquare = rules.get(square.toString());
                    // Add the next square to the previous
                    for (int l = 0; l < newSquare.length; ++l) {
                        if (k == 0) {
                            newGrid.add(newSquare[l]);
                        } else {
                            newGrid.set(j + j / mod + l,
                                    newGrid.get(j + j / mod + l) + newSquare[l]);

                        }
                    }
                }
            }
            grid = newGrid;
        }

        // Count the number of on pixels
        for (String row : grid) {
            part2 += Library.count(row.toCharArray(), '#');
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}