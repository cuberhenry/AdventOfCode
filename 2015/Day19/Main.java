import java.util.HashSet;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 19: Medicine for Rudolph";

    public static void main(String[] args) {
        // Take in the input
        String[] input = Library.getStringArray(args, "\n\n");

        // The list of all replacements
        String[][] replacements = Library.toStringMatrix(input[0], " => ");
        // The goal molecule
        String molecule = input[1];

        // Part 2 finds the number of replacements to go from "e" to the molecule
        int part2 = 0;
        // Whether the next character should be counted
        boolean count = false;
        // Loop through every character of the input
        for (int i = 0; i < molecule.length(); ++i) {
            // The atom to be looked at
            String atom = "" + molecule.charAt(i);
            // If the atom includes a lower-case character
            if (molecule.length() > i + 1 && Character.isLowerCase(molecule.charAt(i + 1))) {
                // Add the next character
                ++i;
                atom += molecule.charAt(i);
            }
            // Decide based on the atom
            switch (atom) {
                // Part of another replacement
                case "Rn", "Y" -> {
                    count = false;
                }
                // Count one for nesting
                case "Ar" -> {
                    ++part2;
                    count = true;
                }
                // Count one for concatenation
                default -> {
                    // Only count if it's not the first one
                    if (count) {
                        ++part2;
                    } else {
                        count = true;
                    }
                }
            }
        }

        // Part 1 finds the number of molecules that can be created from one replacement of molecule
        HashSet<String> molecules = new HashSet<>();
        // Loop through every character of the input
        for (int i = 0; i < molecule.length(); ++i) {
            // Loop through every possible replacement
            for (String[] replace : replacements) {
                // If the current index matches the left side of the replacement
                if (molecule.indexOf(replace[0], i) == i) {
                    // Create the new molecule
                    String newMol = molecule.substring(0, i) + replace[1]
                            + molecule.substring(i + replace[0].length());
                    // If it's a unique molecule, add it
                    molecules.add(newMol);
                }
            }
        }
        int part1 = molecules.size();

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}