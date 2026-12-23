import java.util.ArrayList;
import java.util.List;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 18: Duet";

    /**
     * A program with its own program counter and registers.
     */
    private static class Duet {
        /**
         * The array of registers.
         */
        private final long[] registers = new long[26];
        /**
         * The array of instructions.
         */
        private final String[][] instructions;
        /**
         * The index of the current instruction.
         */
        private int index;

        /**
         * Constructor just for instructions.
         * 
         * @param i the program's instructions
         */
        public Duet(String[][] i) {
            instructions = i;
        }

        /**
         * Constructor including the program's ID to set register 'p' to.
         * 
         * @param i         the program's instructions
         * @param programID the ID of the program to initialize register 'p' to
         */
        public Duet(String[][] i, int programID) {
            this(i);
            registers[15] = programID;
        }

        /**
         * Runs the program until it's done or until it's waiting on input.
         * 
         * @param input the signals or sounds to read in
         * @return the signals or sounds it puts out
         */
        public List<Long> run(List<Long> input) {
            List<Long> output = new ArrayList<>();

            // Loop through all instructions until the index drops out
            while (true) {
                // Take in the instruction
                String[] instruction = instructions[index];

                // Perform the instruction
                switch (instruction[0]) {
                    // Sound / Send
                    case "snd" -> output.add(getValue(instruction[1]));
                    // Set a register to a value
                    case "set" ->
                        registers[instruction[1].charAt(0) - 'a'] = getValue(instruction[2]);
                    // Add a value to a register
                    case "add" ->
                        registers[instruction[1].charAt(0) - 'a'] = getValue(instruction[1])
                                + getValue(instruction[2]);
                    // Multiply a value to a register
                    case "mul" ->
                        registers[instruction[1].charAt(0) - 'a'] = getValue(instruction[1])
                                * getValue(instruction[2]);
                    // Modulo a value from a register
                    case "mod" ->
                        registers[instruction[1].charAt(0) - 'a'] = getValue(instruction[1])
                                % getValue(instruction[2]);
                    // Recover / Receive
                    case "rcv" -> {
                        if (input.isEmpty()) {
                            return output;
                        }
                        registers[instruction[1].charAt(0) - 'a'] = input.removeFirst();
                    }
                    // Jump Greater than Zero
                    case "jgz" -> {
                        if (getValue(instruction[1]) > 0) {
                            index += getValue(instruction[2]) - 1;
                        }
                    }
                }
                ++index;
            }
        }

        /**
         * Gets a value from either a long number or a register
         * 
         * @param s the string to parse
         * @return the value of the string as a number or a register
         */
        private long getValue(String s) {
            try {
                return Long.parseLong(s);
            } catch (NumberFormatException _) {/* It's not a number */}
            return registers[s.charAt(0) - 'a'];
        }
    }

    public static void main(String[] args) {
        // The list of instructions
        String[][] assembly = Library.getStringMatrix(args);

        // Part 1 finds the program's output with the misunderstood instructions
        Duet sounds = new Duet(assembly);
        // The last sound played
        long part1 = sounds.run(new ArrayList<>()).getLast();

        // Part 2 finds the number of outputs from the second of two programs
        Duet zero = new Duet(assembly);
        Duet one = new Duet(assembly, 1);

        // Initialize the signals between the two programs
        List<Long> signals = zero.run(new ArrayList<>());
        signals = one.run(signals);
        // The number of times program one sent a value
        int part2 = signals.size();

        // Run until a deadlock happens
        while (!signals.isEmpty()) {
            signals = zero.run(signals);
            signals = one.run(signals);
            part2 += signals.size();
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}