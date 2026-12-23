import java.util.ArrayList;
import java.util.Arrays;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 20: Particle Swarm";

    public static void main(String[] args) {
        int[][] input = Library.getIntMatrix(args);

        // The list of particles
        ArrayList<int[][]> particles = new ArrayList<>();

        // The answer to the problem
        int part1 = 0;
        int part2 = 0;

        // Add every particle
        for (int[] line : input) {
            // The particle's stats
            int[][] particle = new int[3][3];
            for (int i = 0; i < 9; ++i) {
                particle[i / 3][i % 3] = line[i];
            }

            // Add the particle
            particles.add(particle);

            // Compare to find the minimum acceleration total
            if (Library.absSum(particle[2]) < Library.absSum(particles.get(part1)[2])) {
                part1 = particles.size() - 1;
            }
        }

        // Continue until all particles have either collided or permanently escaped collision
        while (!particles.isEmpty()) {
            // Loop through every particle
            for (int[][] particle : particles) {
                // Simulate its change in velocity and then position
                for (int i = 1; i >= 0; --i) {
                    for (int j = 2; j >= 0; --j) {
                        particle[i][j] += particle[i + 1][j];
                    }
                }
            }

            // Loop through every particle
            for (int i = 0; i < particles.size(); ++i) {
                // Whether the current particle has collided with any others
                boolean collided = false;
                // Loop through every unchecked particle
                for (int j = particles.size() - 1; j > i; --j) {
                    // If the particles have the same position, remove the second one
                    if (Arrays.equals(particles.get(i)[0], particles.get(j)[0])) {
                        collided = true;
                        particles.remove(j);
                    }
                }
                // Remove the current particle if it collided with at least one other particle
                if (collided) {
                    particles.remove(i);
                    --i;
                }
            }

            // Loop through each of the three dimensions
            for (int i = 0; i < 3; ++i) {
                // Get the maxes and mins of each of position, velocity, and acceleration
                int[] maxes = new int[3];
                int[] mins = new int[3];
                for (int[][] particle : particles) {
                    for (int j = 0; j < 3; ++j) {
                        maxes[j] = Math.max(particle[j][i], maxes[j]);
                        mins[j] = Math.min(particle[j][i], mins[j]);
                    }
                }
                // Loop through every particle
                for (int j = particles.size() - 1; j >= 0; --j) {
                    int[][] particle = particles.get(j);
                    // If the particle has the greatest of all three in this dimension, it can't hit
                    // anything
                    if (particle[0][i] == maxes[0] && particle[1][i] == maxes[1]
                            && particle[2][i] == maxes[2]
                            || particle[0][i] == mins[0] && particle[1][i] == mins[1]
                                    && particle[2][i] == mins[2]) {
                        particles.remove(j);
                        ++part2;
                    }
                }
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}