import java.util.HashMap;
import java.util.Scanner;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 19: Monster Messages";

    public static void main(String[] args) {
        // Get a scanner for the input
        Scanner sc = Library.getScanner(args);
        // The map representing the replacement rules
        HashMap<String, String> rules = new HashMap<>();

        // Take in the first line
        String line = sc.nextLine();
        // Continue until the end of the rules
        while (!line.equals("")) {
            // Split and save the line
            String[] split = line.split(": ");
            rules.put(split[0], split[1]);
            line = sc.nextLine();
        }

        // Start with rule 0
        String[] regexes = { "0", "0" };
        for (int i = 0; i < 2; ++i) {
            // Continue until there are no more rule replacements
            while (true) {
                // Whether no replacements have been done
                boolean done = true;
                // Split on any number of spaces
                String[] split = regexes[i].split(" +");

                // Loop through each token
                for (int j = 0; j < split.length; ++j) {
                    // If it's a number
                    if (Character.isDigit(split[j].charAt(0))) {
                        // Replace it with its next rule
                        split[j] = "( " + rules.get(split[j]) + " )";
                        // A replacement has been done
                        done = false;
                    }
                }

                // Return to a string
                regexes[i] = split[0];
                for (int j = 1; j < split.length; ++j) {
                    regexes[i] += " " + split[j];
                }

                // No replacements means it's a valid regex
                if (done) {
                    break;
                }
            }

            // Part 1 finds the number of strings that match rule 0
            // Part 2 replaces rules 8 and 11 to use recursion
            // 8: 42 | 42 8
            // Use the + to indicate one or more 42s
            rules.put("8", "42 +");
            // 11: 42 31 | 42 11 31
            // Approximate the solution by saying this is "good enough"
            rules.put("11", "42 ( 42 ( 42 ( 42 ( 42 ( 42 31 )? 31 )? 31 )? 31 )? 31 )? 31");
        }
        // Remove unneeded characters
        regexes[0] = regexes[0].replaceAll("[ \"]", "");
        regexes[1] = regexes[1].replaceAll("[ \"]", "");

        // The answer to the problem
        int part1 = 0;
        int part2 = 0;

        // Loop through each string
        while (sc.hasNext()) {
            line = sc.nextLine();
            // Count if it matches
            if (line.matches(regexes[0])) {
                ++part1;
            }
            if (line.matches(regexes[1])) {
                ++part2;
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}