import java.util.ArrayList;
import java.util.Stack;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 10: Syntax Scoring";

    public static void main(String[] args) {
        // Take in the input
        String[] input = Library.getStringArray(args);
        // The syntax error score
        long part1 = 0;
        // The completion string scores
        ArrayList<Long> scores = new ArrayList<>();

        // Loop through every line
        for (String line : input) {
            // Create a stack for the characters
            Stack<Character> stack = new Stack<>();
            // Loop through every character
            for (int i = 0; i < line.length(); ++i) {
                switch (line.charAt(i)) {
                    // If it's an open, push the close onto the stack
                    case '(' -> stack.push(')');
                    case '[' -> stack.push(']');
                    case '{' -> stack.push('}');
                    case '<' -> stack.push('>');
                    default -> {
                        // Part 1 finds the sum of scores for each corrupted line
                        if (line.charAt(i) != stack.pop()) {
                            // No close means corrupted, add the score and break
                            part1 += switch (line.charAt(i)) {
                                case ')' -> 3;
                                case ']' -> 57;
                                case '}' -> 1197;
                                case '>' -> 25137;
                                default -> 0;
                            };
                            line = "";
                        }
                    }
                }
            }

            // Part 2 finds the middle score of the incomplete lines
            if (!line.isEmpty()) {
                // Calculate the completion score
                long score = 0;
                // Continue until each open has a close
                while (!stack.isEmpty()) {
                    score *= 5;
                    score += switch (stack.pop()) {
                        case ')' -> 1;
                        case ']' -> 2;
                        case '}' -> 3;
                        case '>' -> 4;
                        default -> 0;
                    };
                }
                scores.add(score);
            }
        }

        // Sort the scores
        scores.sort(null);
        long part2 = scores.get(scores.size() / 2);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}