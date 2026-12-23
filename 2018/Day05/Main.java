import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 5: Alchemical Reduction";

    public static void main(String[] args) {
        // Take in the polymer
        String polymer = Library.getString(args);

        // Part 1 finds the length of the polymer after it finishes reacting
        polymer = react(polymer);
        // Save the length
        int part1 = polymer.length();

        // Part 2 finds the minimum length of the polymer after completely removing one unit type
        int part2 = part1;
        // Loop through every letter
        for (int i = 0; i < 26; ++i) {
            // Find the new min if all of that letter were removed
            part2 = Math.min(part2,
                    react(polymer.replaceAll("[" + (char) ('a' + i) + (char) ('A' + i) + "]", ""))
                            .length());
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    /**
     * Finds the new polymer after all reactions have occurred.
     * 
     * @param polymer the starting polymer
     * @return the polymer after all reactions have occurred
     */
    private static String react(String polymer) {
        // Loop through every pair of characters in reverse
        for (int i = polymer.length() - 2; i >= 0; --i) {
            // If the characters are the same letter of different cases
            if (i < polymer.length() - 1
                    && Math.abs(polymer.charAt(i) - polymer.charAt(i + 1)) == 32) {
                // Remove both
                polymer = polymer.substring(0, i) + polymer.substring(i + 2);
            }
        }
        return polymer;
    }
}