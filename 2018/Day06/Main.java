import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 6: Chronal Coordinates";

    public static void main(String[] args) {
        // Take in the list of points
        int[][] points = Library.getIntMatrix(args);

        // The range of the limited rectangle
        int xMin = Integer.MAX_VALUE;
        int xMax = Integer.MIN_VALUE;
        int yMin = Integer.MAX_VALUE;
        int yMax = Integer.MIN_VALUE;

        // Loop through each point
        for (int[] point : points) {
            // Adjust ranges as needed
            xMin = Math.min(xMin, point[0]);
            xMax = Math.max(xMax, point[0]);
            yMin = Math.min(yMin, point[1]);
            yMax = Math.max(yMax, point[1]);
        }

        // The answer to the problem
        int part2 = 0;
        // The sizes of each of the groups
        int[] sizes = new int[points.length];
        // Loop through every point in the limited rectangle
        for (int i = xMin; i <= xMax; ++i) {
            for (int j = yMin; j <= yMax; ++j) {
                // The closest point
                int closest = 0;
                int minDist = Integer.MAX_VALUE;
                int totalDist = 0;
                // Loop through every coordinate
                for (int k = 0; k < points.length; ++k) {
                    // Get the distance to the point
                    int dist = Math.abs(i - points[k][0]) + Math.abs(j - points[k][1]);
                    totalDist += dist;
                    // Save the unique closest
                    if (dist < minDist) {
                        closest = k;
                        minDist = dist;
                    } else if (dist == minDist) {
                        closest = -1;
                    }
                }

                // Part 1 finds the largest non-infinite region close to one coordinate
                if (closest != -1) {
                    // If it's part of an infinite region, make the point ineligible
                    if (i == xMin || i == xMax || j == yMin || j == yMax) {
                        sizes[closest] = Integer.MIN_VALUE;
                    } else {
                        // Otherwise, increase the region size
                        ++sizes[closest];
                    }
                }

                // Part 2 finds the number of locations within 10000 of all coordinates combined
                if (totalDist < 10000) {
                    ++part2;
                }
            }
        }

        // Find the maximum finite area
        int part1 = Library.max(sizes);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}