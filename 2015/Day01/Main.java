import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 1: Not Quite Lisp";

    public static void main(String[] args) {
        // Take in the input
        String instructions = Library.getString(args);
        // Part 1 finds the floor at the end of the instructions
        int part1 = 0;
        // Part 2 finds the instruction that first enters the basement
        int part2 = -1;

        // Loop through every parenthesis
        for (int i = 0; i < instructions.length(); ++i) {
            // Go up or down depending on the character
            if (instructions.charAt(i) == '(') {
                ++part1;
            } else {
                --part1;
                // Check for basement
                if (part1 < 0 && part2 == -1) {
                    part2 = i + 1;
                }
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}