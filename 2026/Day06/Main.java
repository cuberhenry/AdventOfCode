import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map.Entry;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 6: Obscured Airfield";

    public static void main(String[] args) {
        int[][] input = Library.getIntMatrix(args);

        // Each light and its list of connected lights
        HashMap<Integer, HashSet<Integer>> map = new HashMap<>();

        // Loop through each line of input
        for (int[] line : input) {
            if (!map.containsKey(line[0])) {
                map.put(line[0], new HashSet<>());
            }
            // Loop through each connected light and record the connection
            for (int i = 1; i < line.length; ++i) {
                if (!map.containsKey(line[i])) {
                    map.put(line[i], new HashSet<>());
                }
                map.get(line[0]).add(line[i]);
                map.get(line[i]).add(line[0]);
            }
        }

        // Calculate the length and width of the square
        int size = (int) Math.sqrt(map.size());
        int[][] grid = new int[size][size];
        // Find any corner
        for (Entry<Integer, HashSet<Integer>> entry : map.entrySet()) {
            if (entry.getValue().size() == 2) {
                grid[0][0] = entry.getKey();
                break;
            }
        }
        // Arbitrarily assign its connections to the right and down
        ArrayList<Integer> temp = new ArrayList<>(map.get(grid[0][0]));
        grid[0][1] = temp.getFirst();
        grid[1][0] = temp.getLast();

        // Loop through both the left and top edges
        for (int i = 2; i < size - 1; ++i) {
            // Find the unused edge light
            for (int key : map.get(grid[0][i - 1])) {
                if (map.get(key).size() == 3 && grid[0][i - 2] != key) {
                    grid[0][i] = key;
                    break;
                }
            }
            for (int key : map.get(grid[i - 1][0])) {
                if (map.get(key).size() == 3 && grid[i - 2][0] != key) {
                    grid[i][0] = key;
                    break;
                }
            }
        }

        // Add the top-right and bottom-left corners
        for (int key : map.get(grid[0][size - 2])) {
            if (map.get(key).size() == 2) {
                grid[0][size - 1] = key;
                break;
            }
        }
        for (int key : map.get(grid[size - 2][0])) {
            if (map.get(key).size() == 2) {
                grid[size - 1][0] = key;
                break;
            }
        }

        // Loop through all the remaining lights
        for (int i = 1; i < size; ++i) {
            for (int j = 1; j < size; ++j) {
                // Find the light connected to both the left and above lights
                // that's not already in the grid
                temp = new ArrayList<>(map.get(grid[i][j - 1]));
                temp.retainAll(map.get(grid[i - 1][j]));
                temp.remove(Integer.valueOf(grid[i - 1][j - 1]));
                grid[i][j] = temp.getFirst();
            }
        }

        // Save the three important ID coords: 1, 2, and 2026
        int[][] memory = new int[3][2];
        for (int i = 0; i < size; ++i) {
            for (int j = 0; j < size; ++j) {
                if (grid[i][j] < 3 || grid[i][j] == 2026) {
                    int index = grid[i][j] % 2026;
                    memory[index][0] = j;
                    memory[index][1] = i;
                }
            }
        }

        // Find the shift, treating ID 1 as the center at 47,30
        int shiftX = 47 - memory[1][0];
        int shiftY = 30 - memory[1][1];

        // Shift the other two
        memory[0][0] += shiftX;
        memory[0][1] += shiftY;
        memory[2][0] += shiftX;
        memory[2][1] += shiftY;

        // Find the adjustments necessary to bring ID 2 to 29,59
        // Check for flip over x - 17 = y
        if (memory[2][0] != 29 && memory[2][0] != 65) {
            int helper = memory[0][0];
            memory[0][0] = memory[0][1] + 17;
            memory[0][1] = helper - 17;
            helper = memory[2][0];
            memory[2][0] = memory[2][1] + 17;
            memory[2][1] = helper - 17;
        }

        // Check for flip over x = 47
        if (memory[2][0] == 65) {
            memory[0][0] = 94 - memory[0][0];
        }
        // Check for flip over y = 30
        if (memory[2][1] == 1) {
            memory[0][1] = 60 - memory[0][1];
        }

        // Part 1 finds the light in the middle of the grid
        int part1 = grid[size / 2][size / 2];
        // Part 2 finds the coordinates of light ID 2026
        String part2 = memory[0][0] + "," + memory[0][1];

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}