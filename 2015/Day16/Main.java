import java.util.HashMap;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 16: Aunt Sue";

    public static void main(String[] args) {
        String[][] sues = Library.getStringMatrix(args, ": |, ");

        // Used to find the value of the desired Aunt Sue
        HashMap<String, Integer> hashmap = new HashMap<>();
        // Input the values from the MFCSAM
        hashmap.put("children", 3);
        hashmap.put("cats", 7);
        hashmap.put("samoyeds", 2);
        hashmap.put("pomeranians", 3);
        hashmap.put("akitas", 0);
        hashmap.put("vizslas", 0);
        hashmap.put("goldfish", 5);
        hashmap.put("trees", 3);
        hashmap.put("cars", 2);
        hashmap.put("perfumes", 1);

        // The index of the Aunt Sue
        int part1 = -1;
        int part2 = -1;
        // Loop through every Aunt Sue
        for (int i = 0; part1 == -1 || part2 == -1; ++i) {
            // Take in and split the line
            String[] sue = sues[i];
            // Whether the correct Aunt Sue has been found
            boolean found1 = true;
            boolean found2 = true;
            // Loop through every attribute of the candidate Aunt Sue
            for (int j = 1; j < sue.length && (found1 || found2); j += 2) {
                // Check exact matches
                if (hashmap.get(sue[j]) != Integer.parseInt(sue[j + 1])) {
                    found1 = false;
                }

                // Part 2 adjusts some attributes based on new informatino
                if (sue[j].equals("cats") || sue[j].equals("trees")) {
                    // Must be more than the given number of cats or trees
                    if (hashmap.get(sue[j]) >= Integer.parseInt(sue[j + 1])) {
                        found2 = false;
                    }
                } else if (sue[j].equals("pomeranians") || sue[j].equals("goldfish")) {
                    // Must be less than the given number of pomeranians or goldfish
                    if (hashmap.get(sue[j]) <= Integer.parseInt(sue[j + 1])) {
                        found2 = false;
                    }
                } else if (hashmap.get(sue[j]) != Integer.parseInt(sue[j + 1])) {
                    // Must be equal to everything else
                    found2 = false;
                }
            }

            // Save if found
            if (found1) {
                part1 = i + 1;
            }
            if (found2) {
                part2 = i + 1;
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}