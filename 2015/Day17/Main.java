import java.util.List;

import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.SubsetList;

public class Main {
    private static final String NAME = "Day 17: No Such Thing as Too Much";

    public static void main(String[] args) {
        // All of the containers
        int[] containers = Library.getIntArray(args);
        // The answer to the problem
        int part1 = 0;
        int part2 = 0;

        // The current minimum number of containers
        int min = Integer.MAX_VALUE;

        // Loop through every subset
        SubsetList<Integer> subsets = new SubsetList<>();
        for (int container : containers) {
            subsets.add(container);
        }
        for (List<Integer> subset : subsets) {
            // The number of liters the given subset can hold
            int liters = 0;
            // Add together the subset's containers
            for (int size : subset) {
                liters += size;
            }

            // If this combination perfectly contains 150 liters
            if (liters == 150) {
                // Increase the total
                ++part1;

                // If it uses the minimum number of containers
                if (subset.size() == min) {
                    // Increase the total
                    ++part2;
                    // If it uses a new minimum number
                } else if (subset.size() < min) {
                    // Reset the count
                    part2 = 1;
                    // Save the new min
                    min = subset.size();
                }
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}