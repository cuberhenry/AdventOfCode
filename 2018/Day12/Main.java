import java.util.HashMap;
import java.util.Scanner;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 12: Subterranean Sustainability";

    public static void main(String[] args) {
        // Get a scanner over the input
        Scanner sc = Library.getScanner(args);

        // Take in the initial state
        StringBuilder plants = new StringBuilder(sc.nextLine().split(" ")[2]);
        sc.nextLine();
        // The index of the leftmost plant
        long left = 0;

        // The rules deciding whether plants grow
        HashMap<String, String> rules = new HashMap<>();
        // Take in all the rules
        while (sc.hasNext()) {
            String[] line = sc.nextLine().split(" ");
            rules.put(line[0], line[2]);
        }

        // The answer to the problem
        long part1 = 0;
        long part2 = 0;

        // Repeat for every generation
        for (long i = 0; i < 50000000000L; ++i) {
            // Part 1 finds the sum of the indexes of plants after 20 generations
            if (i == 20) {
                for (int j = 0; j < plants.length(); ++j) {
                    if (plants.charAt(j) == '#') {
                        // Add the plant's index
                        part1 += j + left;
                    }
                }
            }

            // Add buffers
            plants = new StringBuilder("...." + plants + "....");
            // The next generation
            StringBuilder newPlants = new StringBuilder();
            long newLeft = left - 2;

            // Repeat for every possible plant pot
            for (int j = 2; j < plants.length() - 2; ++j) {
                // Add the pot's new state
                if (rules.containsKey(plants.substring(j - 2, j + 3))) {
                    newPlants.append(rules.get(plants.substring(j - 2, j + 3)));
                } else {
                    newPlants.append(".");
                }
            }

            // Trim unnecessary buffers
            while (newPlants.charAt(0) == '.') {
                newPlants.deleteCharAt(0);
                ++newLeft;
            }
            while (newPlants.charAt(newPlants.length() - 1) == '.') {
                newPlants.deleteCharAt(newPlants.length() - 1);
            }

            // Part 1 finds the sum of the indexes of plants after 50 billion generations
            if (plants.toString().equals("...." + newPlants.toString() + "....")) {
                // Add the difference until you get to the desired generation
                left = 50000000000L - (i + 1) + newLeft;

                // The sum of the indexes of the plants
                for (int j = 0; j < newPlants.length(); ++j) {
                    if (newPlants.charAt(j) == '#') {
                        // Add the plant's index
                        part2 += j + left;
                    }
                }
                break;
            }

            // Move on
            plants = newPlants;
            left = newLeft;
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}