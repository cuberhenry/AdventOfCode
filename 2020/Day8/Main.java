import java.util.HashSet;

import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 8: Handheld Halting";

    private record ProgramResult(boolean completed, int accumulator) {
    }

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
        Library.print(part1, part2, name);
    }

    private static ProgramResult run(String[][] code) {
        // The instructions that have been executed
        HashSet<Integer> executed = new HashSet<>();
        // The accumulator
        int acc = 0;
        // Execute the code
        for (int i = 0; i < code.length; ++i) {
            if (executed.contains(i)) {
                return new ProgramResult(false, acc);
            }
            executed.add(i);
            switch (code[i][0]) {
                case "acc" -> acc += Integer.parseInt(code[i][1]);
                case "jmp" -> i += Integer.parseInt(code[i][1]) - 1;
            }
        }

        // The program completed
        return new ProgramResult(true, acc);
    }
}