import java.util.Stack;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 24: Electromagnetic Moat";

    /**
     * The answers to the problem.
     * 
     * @param part1   the strength of the strongest bridge
     * @param part2   the strength of the strongest longest bridge
     * @param longest the length of the longest bridge
     */
    private static record Answers(int part1, int part2, int longest) {}

    /**
     * An array of all the parts.
     */
    private static int[][] parts;
    /**
     * The current working bridge.
     */
    private static final Stack<int[]> bridge = new Stack<>();

    public static void main(String[] args) {
        // Take in the parts
        parts = Library.getIntMatrix(args);

        // Get the answers
        Answers answers = findBridges(0, 0);

        // Print the answer
        Library.print(answers.part1(), answers.part2(), NAME);
    }

    /**
     * Finds the answers to the problem using recursion.
     * 
     * @param port the current open port to connect to a new part
     * @param size the current size of the bridge
     * @return the answers to the problem
     */
    private static Answers findBridges(int port, int size) {
        // Start with blank answers
        Answers answers = new Answers(size, size, bridge.size());
        // Loop through every part
        for (int i = 0; i < parts.length; ++i) {
            // Can't add the same piece twice
            if (bridge.contains(parts[i])) {
                continue;
            }

            // If the piece has a matching port, attach it and find any new answers
            if (parts[i][0] == port) {
                bridge.push(parts[i]);
                answers = mergeAnswers(answers,
                        findBridges(parts[i][1], size + parts[i][0] + parts[i][1]));
                bridge.pop();
            } else if (parts[i][1] == port) {
                bridge.push(parts[i]);
                answers = mergeAnswers(answers,
                        findBridges(parts[i][0], size + parts[i][0] + parts[i][1]));
                bridge.pop();
            }
        }

        return answers;
    }

    /**
     * Finds the best answers for each of the two parts.
     * 
     * @param answers    the first of the answers to merge
     * @param newAnswers the second of the answers to merge
     * @return the best answers for each part
     */
    private static Answers mergeAnswers(Answers answers, Answers newAnswers) {
        // Calculate the new part 2 based on the length of each
        int newPart2;
        if (answers.longest() > newAnswers.longest()) {
            newPart2 = answers.part2();
        } else if (answers.longest() < newAnswers.longest()) {
            newPart2 = newAnswers.part2();
        } else {
            // If the lengths are the same, use the strongest
            newPart2 = Math.max(answers.part2(), newAnswers.part2());
        }

        // Combine the answers
        return new Answers(Math.max(answers.part1(), newAnswers.part1()), newPart2,
                Math.max(answers.longest(), newAnswers.longest()));
    }
}