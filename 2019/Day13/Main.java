import java.util.List;

import com.aoc.mylibrary.IntCode;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 13: Care Package";

    public static void main(String[] args) {
        // Take in the input
        long[] input = Library.getLongArray(args);

        // The number of blocks
        int part1 = 0;
        // Where the ball is
        long ball = 0;
        // Where the paddle is
        long paddle = 0;
        // The current score
        long part2 = 0;

        // Part 1 finds the number of blocks placed
        // Create the program
        IntCode program = new IntCode(input);
        // Continue until the program is finished
        while (!program.isFinished()) {
            // Get the output
            List<Long> output = program.run();

            // Loop through every three outputs
            for (int i = 0; i < output.size(); i += 3) {
                if (output.get(i + 2) == 2) {
                    // Block
                    ++part1;
                }
            }
        }

        // Part 2 finds the final score after destroying all the blocks
        program = new IntCode(input);
        program.updateProgram(0, 2);

        // Continue until the program is finished
        while (!program.isFinished()) {
            // Get the output
            List<Long> output = program.run();

            // Loop through every three outputs
            for (int i = 0; i < output.size(); i += 3) {
                if (output.get(i) == -1) {
                    // Score
                    part2 = output.get(i + 2);
                } else if (output.get(i + 2) == 4) {
                    // Ball
                    ball = output.get(i);
                } else if (output.get(i + 2) == 3) {
                    // Paddle
                    paddle = output.get(i);
                }
            }

            // Move the paddle closer to the ball
            if (ball < paddle) {
                program.addInput(-1);
            } else if (ball > paddle) {
                program.addInput(1);
            } else {
                program.addInput(0);
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}