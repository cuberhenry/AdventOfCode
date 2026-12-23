import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 14: Extended Polymerization";

    public static void main(String[] args) {
        // Get a Scanner over the input
        Scanner sc = Library.getScanner(args);
        // Take in the initial polymer
        String polymer = sc.nextLine();
        sc.nextLine();

        // The rules given
        HashMap<String, String> insertions = new HashMap<>();
        // Each possible pair
        ArrayList<String> pairs = new ArrayList<>();
        while (sc.hasNext()) {
            String[] split = sc.nextLine().split(" -> ");
            insertions.put(split[0], split[1]);
            pairs.add(split[0]);
        }

        // The number of instances of each pair
        long[] pairCounts = new long[pairs.size()];
        // Add the initial pairs to counts
        for (int i = 0; i < polymer.length() - 1; ++i) {
            ++pairCounts[pairs.indexOf(polymer.substring(i, i + 2))];
        }

        long part1 = 0;

        // Loop through each round
        for (int i = 0; i < 40; ++i) {
            // Part 1 finds the difference after 10 rounds
            if (i == 10) {
                part1 = calculateDifference(polymer, pairs, pairCounts);
            }
            long[] newCounts = new long[pairCounts.length];
            // Replace the pairs with the new pairs given the insertions
            for (int j = 0; j < pairCounts.length; ++j) {
                newCounts[pairs.indexOf(
                        pairs.get(j).charAt(0) + insertions.get(pairs.get(j)))] += pairCounts[j];
                newCounts[pairs.indexOf(
                        insertions.get(pairs.get(j)) + pairs.get(j).charAt(1))] += pairCounts[j];
            }
            pairCounts = newCounts;
        }

        // Part 2 finds the difference after 40 rounds
        long part2 = calculateDifference(polymer, pairs, pairCounts);

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    private static long calculateDifference(String polymer, ArrayList<String> pairs,
            long[] pairCounts) {
        // Count the number of each character doubled
        long[] letterCounts = new long[26];
        // Start with the ends
        ++letterCounts[polymer.charAt(0) - 'A'];
        ++letterCounts[polymer.charAt(polymer.length() - 1) - 'A'];
        for (int i = 0; i < pairCounts.length; ++i) {
            // Add each character from each pair
            letterCounts[pairs.get(i).charAt(0) - 'A'] += pairCounts[i];
            letterCounts[pairs.get(i).charAt(1) - 'A'] += pairCounts[i];
        }

        // Get the minimum and maximum
        long max = 0;
        long min = Long.MAX_VALUE;
        for (long c : letterCounts) {
            if (c != 0) {
                max = Math.max(c, max);
                min = Math.min(c, min);
            }
        }

        return (max - min) / 2;
    }
}