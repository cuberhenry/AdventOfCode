import com.aoc.mylibrary.IntCode;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 2: 1202 Program Alarm";

    public static void main(String[] args) {
        // Take in the input
        long[] input = Library.getLongArray(args);

        // Part 1 finds the result of the program
        long part1 = getProgramOutput(input, 12, 2);

        // Part 2 finds the necessary inputs to result in an output of 19690720
        int part2 = 0;
        for (int i = 0; i < 100 && part2 == 0; ++i) {
            for (int j = 0; j < 100; ++j) {
                // Save the answer
                if (getProgramOutput(input, i, j) == 19690720) {
                    part2 = 100 * i + j;
                    break;
                }
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    /**
     * Runs the program and returns value 0 after setting values 1 and 2.
     * 
     * @param input  the program to run
     * @param input1 the value to put in 1
     * @param input2 the value to put in 2
     * @return the value in 0
     */
    private static long getProgramOutput(long[] input, int input1, int input2) {
        IntCode program = new IntCode(input);
        // Set the initial values
        program.updateProgram(1, input1);
        program.updateProgram(2, input2);

        program.run();

        // Return the answer
        return program.getValue(0);
    }
}