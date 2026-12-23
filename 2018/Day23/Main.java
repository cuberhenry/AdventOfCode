import java.util.HashSet;
import java.util.PriorityQueue;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 23: Experimental Emergency Teleportation";

    public static void main(String[] args) {
        // The list of all nanobots [x, y, z, r]
        int[][] input = Library.getIntMatrix(args);

        // Convert all the nanobots into an object
        record Nanobot(ArrayState pos, int range) {}
        HashSet<Nanobot> nanobots = new HashSet<>();

        // The nanobot with the strongest range
        Nanobot strongest = null;
        // The maximum dimension for any nanobot
        int maxDist = 0;

        // Loop through each nanobot and add it to the list while looking for the strongest
        for (int[] array : input) {
            ArrayState pos = new ArrayState(new int[] { array[0], array[1], array[2] });
            maxDist = Math.max(maxDist, Library.max(pos.getArray()));

            Nanobot nanobot = new Nanobot(pos, array[3]);
            nanobots.add(nanobot);
            if (array[3] > (strongest == null ? 0 : strongest.range())) {
                strongest = nanobot;
            }
        }

        // Part 1 finds the number of nanobots in range of the strongest nanobot
        int part1 = 0;
        // Loop through every nanobot
        for (Nanobot nanobot : nanobots) {
            // If it's within range
            if (nanobot.pos().distance(strongest.pos()) <= strongest.range()) {
                ++part1;
            }
        }

        // Priority list of cube ranges
        PriorityQueue<int[]> cubes = new PriorityQueue<>((a, b) -> {
            // Sort by more bots within range
            if (a[0] > b[0]) {
                return -1;
            }
            if (a[0] < b[0]) {
                return 1;
            }
            // Sort by closer to 0,0,0
            int aDist = Math.min(Math.abs(a[1]), Math.abs(a[1] + a[4]))
                    + Math.min(Math.abs(a[2]), Math.abs(a[2] + a[4]))
                    + Math.min(Math.abs(a[3]), Math.abs(a[3] + a[4]));
            int bDist = Math.min(Math.abs(b[1]), Math.abs(b[1] + b[4]))
                    + Math.min(Math.abs(b[2]), Math.abs(b[2] + b[4]))
                    + Math.min(Math.abs(b[3]), Math.abs(b[3] + b[4]));
            if (aDist < bDist) {
                return -1;
            }
            if (aDist > bDist) {
                return 1;
            }
            // Sort by smaller size
            if (a[3] < b[3]) {
                return -1;
            }
            if (a[3] > b[3]) {
                return 1;
            }

            return 0;
        });
        // We want the bottom front left corner of the cube
        maxDist *= -1;
        // Save the starting cube
        cubes.add(new int[] { nanobots.size(), maxDist, maxDist, maxDist, maxDist * -2 });

        // The best location
        int part2 = 0;

        // Continue until all cubes have been searched
        while (!cubes.isEmpty()) {
            // Take the first cube off the queue
            int[] cube = cubes.remove();
            // Size 0 cube means this is the answer
            if (cube[4] == 0) {
                // Print the answer
                part2 = Math.abs(cube[1]) + Math.abs(cube[2]) + Math.abs(cube[3]);
                break;
            }

            // Loop in each of the 8 sub-cubes
            for (int i = 0; i < 8; ++i) {
                // Get the coordinates
                int x = cube[1];
                int y = cube[2];
                int z = cube[3];
                // Radius is half the previous cube's radius
                int r = cube[4] / 2;
                // Adjust the coordinates to be a unique sub-cube
                if (i % 2 == 1) {
                    x += cube[4] - r;
                }
                if (i / 2 % 2 == 1) {
                    y += cube[4] - r;
                }
                if (i / 4 % 2 == 1) {
                    z += cube[4] - r;
                }

                // The number of bots within range of the cube
                int count = 0;
                // Loop through each nanobot
                for (Nanobot nanobot : nanobots) {
                    // Get the maximum range from the cube to the nanobot and compare it to the
                    // nanobot's range
                    int[] pos = nanobot.pos().getArray();
                    if ((Math.max(Math.abs(pos[0] - x), Math.abs(pos[0] - (x + r))) < r ? 0
                            : Math.min(Math.abs(pos[0] - x), Math.abs(pos[0] - (x + r))))
                            + (Math.max(Math.abs(pos[1] - y), Math.abs(pos[1] - (y + r))) < r ? 0
                                    : Math.min(Math.abs(pos[1] - y), Math.abs(pos[1] - (y + r))))
                            + (Math.max(Math.abs(pos[2] - z), Math.abs(pos[2] - (z + r))) < r ? 0
                                    : Math.min(Math.abs(pos[2] - z),
                                            Math.abs(pos[2] - (z + r)))) <= nanobot.range()) {
                        ++count;
                    }
                }
                // If it's a relevant cube, save it
                if (count > 0) {
                    cubes.add(new int[] { count, x, y, z, r });
                }
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}