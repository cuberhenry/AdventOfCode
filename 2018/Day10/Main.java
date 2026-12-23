import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 10: The Stars Align";

    public static void main(String[] args) {
        // Take in the input
        int[][] lights = Library.getIntMatrix(args);

        // How long until the message appears
        int part2;
        // The boundaries of the lights
        int xMin = Integer.MAX_VALUE;
        int xMax = Integer.MIN_VALUE;
        int yMin = Integer.MAX_VALUE;
        int yMax = Integer.MIN_VALUE;

        // Loop through each point
        for (int[] light : lights) {
            // Record bounds
            xMin = Math.min(xMin, light[0]);
            xMax = Math.max(xMax, light[0]);
            yMin = Math.min(yMin, light[1]);
            yMax = Math.max(yMax, light[1]);
        }

        // Continue until the bounds don't get any smaller
        for (part2 = 0;; ++part2) {
            // Record the next time's bounds
            int xNextMin = Integer.MAX_VALUE;
            int xNextMax = Integer.MIN_VALUE;
            int yNextMin = Integer.MAX_VALUE;
            int yNextMax = Integer.MIN_VALUE;

            // Loop through every light
            for (int i = 0; i < lights.length; ++i) {
                int[] light = lights[i];
                xNextMin = Math.min(xNextMin, light[0] + light[2] * (part2 + 1));
                xNextMax = Math.max(xNextMax, light[0] + light[2] * (part2 + 1));
                yNextMin = Math.min(yNextMin, light[1] + light[3] * (part2 + 1));
                yNextMax = Math.max(yNextMax, light[1] + light[3] * (part2 + 1));
            }

            // If the next second gets the lights closer together
            if (yNextMax - yNextMin + xNextMax - xNextMin < yMax - yMin + xMax - xMin) {
                // Record the next bounds
                xMin = xNextMin;
                xMax = xNextMax;
                yMin = yNextMin;
                yMax = yNextMax;
            } else {
                // Message found
                break;
            }
        }

        // Create a grid based on the bounds
        boolean[][] grid = new boolean[yMax - yMin + 1][xMax - xMin + 1];
        // Loop through every light, adding to the grid
        for (int[] light : lights) {
            grid[light[1] + light[3] * part2 - yMin][light[0] + light[2] * part2 - xMin] = true;
        }
        // Get the text
        String part1 = Library.read(grid);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}