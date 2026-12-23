import java.util.HashSet;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 8: Handheld Halting";

    private record ProgramResult(boolean completed, int accumulator) {}

    public static void main(String[] args) {
        // Take in the input
        String[][] code = Library.getStringMatrix(args);

        // Part 1 finds the value of acc when the first loop finishes
        int part1 = run(code).accumulator();

        // Part 2 finds the value of acc after fixing the console
        int part2 = 0;
        // Loop through every instruction
        for (int i = 0; i < code.length; ++i) {
            // Only jmp or nop can be broken
            if (code[i][0].equals("acc")) {
                continue;
            }
            // Swap the instruction
            code[i][0] = code[i][0].equals("nop") ? "jmp" : "nop";

            // See if the change makes the program complete
            ProgramResult result = run(code);
            if (result.completed()) {
                part2 = result.accumulator();
                break;
            }

            // Revert the instruction
            code[i][0] = code[i][0].equals("nop") ? "jmp" : "nop";
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    private static ProgramResult run(String[][] code) {
        // The instructions that have been executed
        HashSet<Integer> executed = new HashSet<>();
        int accumulator = 0;
        int programCounter = 0;
        // Execute the code
        while (programCounter < code.length) {
            if (executed.contains(programCounter)) {
                return new ProgramResult(false, accumulator);
            }
            executed.add(programCounter);
            if (code[programCounter][0].equals("acc")) {
                accumulator += Integer.parseInt(code[programCounter][1]);
                ++programCounter;
            } else if (code[programCounter][0].equals("jmp")) {
                programCounter += Integer.parseInt(code[programCounter][1]);
            } else {
                ++programCounter;
            }
        }

        // The program completed
        return new ProgramResult(true, accumulator);
    }
}