import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 23: Coprocessor Conflagration";

    public static void main(String[] args) {
        // Get the assembly instructions
        String[][] assembly = Library.getStringMatrix(args);
        // The array of registers
        long[] registers = new long[8];

        // Part 1 finds how many times the mul instruction is called in debug mode
        int part1 = 0;
        int programCounter = 0;
        // Loop through all instructions until the index drops out
        while (programCounter < assembly.length && programCounter >= 0) {
            // Take in the instruction
            String[] line = assembly[programCounter];
            // The first value
            long x;
            // Decide its value
            if (Character.isAlphabetic(line[1].charAt(0))) {
                // Register
                x = registers[line[1].charAt(0) - 'a'];
            } else {
                // Numeric value
                x = Long.parseLong(line[1]);
            }
            // The second value
            long y = 0;
            // Make sure there is a second value
            if (line.length > 2) {
                // Decide its value
                if (Character.isAlphabetic(line[2].charAt(0))) {
                    // Register
                    y = registers[line[2].charAt(0) - 'a'];
                } else {
                    // Numeric value
                    y = Long.parseLong(line[2]);
                }
            }

            // Perform the instruction
            switch (line[0]) {
                // Set a register to a value
                case "set" -> registers[line[1].charAt(0) - 'a'] = y;
                // Subtract a value from a register
                case "sub" -> registers[line[1].charAt(0) - 'a'] -= y;
                // Multiply a value to a register
                case "mul" -> {
                    registers[line[1].charAt(0) - 'a'] *= y;
                    ++part1;
                }
                // Jump Not Zero
                case "jnz" -> {
                    // If the value is not equal to zero
                    if (x != 0) {
                        // Change the instruction index
                        programCounter += y - 1;
                    }
                }
            }

            ++programCounter;
        }

        // Part 2 finds the value of register h when register a starts at 1
        int part2 = 0;
        // Get the initial value
        int num = Integer.parseInt(assembly[0][2]);
        // Loop register b through every 17th number between a certain range
        for (int b = num * 100 + 100000; b <= num * 100 + 117000; b += 17) {
            // Calculate whether the number is prime using register d
            for (int d = 2; d < b / 2; ++d) {
                if (b % d == 0) {
                    // If the number isn't prime, increment h
                    ++part2;
                    break;
                }
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}