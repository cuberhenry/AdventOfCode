import java.util.ArrayList;
import java.util.Scanner;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 13: Transparent Origami";

    public static void main(String[] args) {
        // Get a scanner for the input
        Scanner sc = Library.getScanner(args);
        // The list of all dots
        ArrayList<ArrayState> dots = new ArrayList<>();
        // Take in the initial dots
        String line = sc.nextLine();
        while (!line.equals("")) {
            dots.add(new ArrayState(Library.intSplit(line)));
            line = sc.nextLine();
        }

        // The bounds of the result
        int maxX = 0;
        int maxY = 0;

        int part1 = 0;

        // Take in all the folds
        while (sc.hasNext()) {
            // Get the fold specs
            String fold = sc.nextLine().split(" ")[2];
            boolean vertical = fold.charAt(0) == 'y';
            int marker = Integer.parseInt(fold.substring(2));
            // Save the new bounds
            if (vertical) {
                maxY = marker - 1;
            } else {
                maxX = marker - 1;
            }

            // Loop through every dot
            for (int i = dots.size() - 1; i >= 0; --i) {
                int[] pos = dots.get(i).getArray();
                if (vertical) {
                    // If it's beyond the new bounds
                    if (pos[1] > marker) {
                        // Create the new dot by folding it over
                        pos[1] = marker * 2 - pos[1];
                        // Merge dots that are now the same
                        ArrayState newDot = new ArrayState(pos);
                        if (dots.contains(newDot)) {
                            dots.remove(i);
                        } else {
                            dots.set(i, newDot);
                        }
                    }
                } else {
                    // If it's beyond the new bounds
                    if (pos[0] > marker) {
                        // Create the new dot by folding it over
                        pos[0] = marker * 2 - pos[0];
                        // Merge dots that are now the same
                        ArrayState newDot = new ArrayState(pos);
                        if (dots.contains(newDot)) {
                            dots.remove(i);
                        } else {
                            dots.set(i, newDot);
                        }
                    }
                }
            }

            // Part 1 finds the number of dots left after the first fold
            if (part1 == 0) {
                part1 = dots.size();
            }
        }

        // Part 2 finds the result after finishing folding the paper
        // Convert the painted panels into a grid
        boolean[][] grid = new boolean[maxY + 1][maxX + 1];
        for (int i = 0; i <= maxY; ++i) {
            for (int j = 0; j <= maxX; ++j) {
                grid[i][j] = dots.contains(new ArrayState(j, i));
            }
        }
        // Read the message
        String part2 = Library.read(grid);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}