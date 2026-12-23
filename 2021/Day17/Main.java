import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 17: Trick Shot";

    public static void main(String[] args) {
        // Split the line
        int[] split = Library.getIntArray(args);
        // Take in the minimum Y
        int minX = split[0];
        int maxX = split[1];
        int minY = split[2];
        int maxY = split[3];

        // Part 1 finds the maximum height that can be reached
        int part1 = minY * (minY + 1) / 2;
        // Part 2 finds the number of valid velocity pairs
        int part2 = 0;

        // From a direct hit to barely making it
        for (int yVel = minY; yVel < Math.abs(minY); ++yVel) {
            // From a nudge to a cannon shot
            for (int xVel = 1; xVel <= maxX; ++xVel) {
                // The starting position and velocity
                int x = 0;
                int y = 0;
                int dx = xVel;
                int dy = yVel;

                // Continue until out of range
                while (x <= maxX && y >= minY) {
                    // Change position
                    x += dx;
                    y += dy;

                    // If it's in the range
                    if (x <= maxX && x >= minX && y <= maxY && y >= minY) {
                        // It's a good pair
                        ++part2;
                        break;
                    }

                    // Change velocity
                    if (dx > 0) {
                        --dx;
                    }
                    --dy;
                }
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}