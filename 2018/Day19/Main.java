import java.util.ArrayList;
import java.util.Scanner;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 19: Go With The Flow";

    public static void main(String[] args) {
        // Get a scanner over the input
        Scanner sc = Library.getScanner(args);

        // The program to be executed
        ArrayList<String[]> program = new ArrayList<>();
        // The instruction pointer
        int ip = sc.nextLine().charAt(4) - '0';
        // Take in all the instructions
        while (sc.hasNext()) {
            program.add(sc.nextLine().split(" "));
        }

        // Part 1 finds the value in register 0 after the process runs
        long part1 = run(program, ip, false);
        // Part 2 finds the same value when register 0 starts as 1
        long part2 = run(program, ip, true);

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    /**
     * Run the program.
     * 
     * @param program the program to run
     * @param ip      the starting instruction pointer
     * @param part2   whether part 2 should be solved
     * @return the ending value in register 0
     */
    private static long run(ArrayList<String[]> program, int ip, boolean part2) {
        // The registers during the program
        long[] regs = new long[6];
        if (part2) {
            regs[0] = 1;
        }

        // Loop until the instructions have been completed
        while (regs[ip] < program.size()) {
            // Take in the operation as ints
            String[] split = program.get((int) regs[ip]);
            int[] opp = new int[4];
            for (int i = 1; i < 4; ++i) {
                opp[i] = Integer.parseInt(split[i]);
            }

            if (part2 && regs[ip] == 1) {
                // The index of the register that bounds the search
                int bound = Integer.parseInt(program.get(4)[2]);
                // Loop through every possible factor of the bound register
                for (int i = 1; i <= regs[bound]; ++i) {
                    if (regs[bound] % i == 0) {
                        regs[0] += i;
                    }
                }

                // That's all the code does, so break out
                return regs[0];
            }

            // Perform the given operation
            // O A B C
            // x represents a value rather than a register
            regs[opp[3]] = switch (split[0]) {
                // C <- A + B
                case "addr" -> regs[opp[1]] + regs[opp[2]];
                // C <- A + x
                case "addi" -> regs[opp[1]] + opp[2];
                // C <- A * B
                case "mulr" -> regs[opp[1]] * regs[opp[2]];
                // C <- A * x
                case "muli" -> regs[opp[1]] * opp[2];
                // C <- A & B
                case "banr" -> (regs[opp[1]] & regs[opp[2]]);
                // C <- A & x
                case "bani" -> (regs[opp[1]] & opp[2]);
                // C <- A | B
                case "borr" -> (regs[opp[1]] | regs[opp[2]]);
                // C <- A | x
                case "bori" -> (regs[opp[1]] | opp[2]);
                // C <- A
                case "setr" -> regs[opp[1]];
                // C <- x
                case "seti" -> opp[1];
                // C <- x > B
                case "gtir" -> opp[1] > regs[opp[2]] ? 1 : 0;
                // C <- A > x
                case "gtri" -> regs[opp[1]] > opp[2] ? 1 : 0;
                // C <- A > B
                case "gtrr" -> regs[opp[1]] > regs[opp[2]] ? 1 : 0;
                // C <- x == B
                case "eqir" -> opp[1] == regs[opp[2]] ? 1 : 0;
                // C <- A == x
                case "eqri" -> regs[opp[1]] == opp[2] ? 1 : 0;
                // C <- A == B (eqrr)
                default -> regs[opp[1]] == regs[opp[2]] ? 1 : 0;
            };

            // Increment the instruction pointer
            ++regs[ip];
        }

        return regs[0];
    }
}