import java.util.ArrayDeque;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 9: Marble Mania";

    public static void main(String[] args) {
        // Dissect the input
        int[] input = Library.getIntArray(args);
        int players = input[0];
        int marbles = input[1] + 1;
        int moreMarbles = (marbles - 1) * 100 + 1;

        // The placed marbles
        ArrayDeque<Integer> circle = new ArrayDeque<>();
        circle.add(0);
        // The scores (ordering is irrelevant)
        long[] scores = new long[players];

        // The answer to the problem
        long part1 = 0;

        // Loop through every marble after the first
        for (int i = 1; i < moreMarbles; ++i) {
            if (i == marbles) {
                part1 = Library.max(scores);
            }

            // Decide what to do
            if (i % 23 == 0) {
                // Loop back 6 times
                circle.addFirst(circle.removeLast());
                circle.addFirst(circle.removeLast());
                circle.addFirst(circle.removeLast());
                circle.addFirst(circle.removeLast());
                circle.addFirst(circle.removeLast());
                circle.addFirst(circle.removeLast());
                // Add the score to the current elf's score
                scores[i % scores.length] += i + circle.removeLast();
            } else {
                // Loop forward twice
                circle.addLast(circle.removeFirst());
                circle.addLast(circle.removeFirst());
                // Add the new marble
                circle.addFirst(i);
            }
        }

        // Find the max score
        long part2 = Library.max(scores);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}