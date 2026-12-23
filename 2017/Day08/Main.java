import java.util.HashMap;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 8: I Heard You Like Registers";

    public static void main(String[] args) {
        // Take in the program
        String[][] program = Library.getStringMatrix(args);

        // The collection of all registers and their values
        HashMap<String, Integer> registers = new HashMap<>();
        // The maximum value
        int part2 = 0;
        // For every instruction
        for (String[] instruction : program) {
            int compare = registers.getOrDefault(instruction[4], 0);
            int value = Integer.parseInt(instruction[6]);

            // If the condition is true
            if (switch (instruction[5]) {
                case ">" -> compare > value;
                case "<" -> compare < value;
                case ">=" -> compare >= value;
                case "<=" -> compare <= value;
                case "==" -> compare == value;
                default -> compare != value;
            }) {
                // Check whether to increase or decrease
                if (instruction[1].equals("dec")) {
                    // Update the register's value
                    registers.put(instruction[0], registers.getOrDefault(instruction[0], 0)
                            - Integer.parseInt(instruction[2]));
                } else {
                    // Update the register's value
                    registers.put(instruction[0], registers.getOrDefault(instruction[0], 0)
                            + Integer.parseInt(instruction[2]));
                }

                // Compare and update the current register to the max
                part2 = Math.max(part2, registers.get(instruction[0]));
            }
        }

        // Find the maximum ending value
        int part1 = 0;
        for (int i : registers.values()) {
            // Compare and update the current register to the max
            part1 = Math.max(part1, i);
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}