import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.Assembunny;
import com.aoc.mylibrary.ArrayState;
import java.util.HashSet;

public class Main {
    private static final String NAME = "Day 25: Clock Signal";

    public static void main(String[] args) {
        // The program to be run
        Assembunny program = Library.getAssembunny(args);

        // The answer to the problem
        int part1 = -1;

        // Start at 1, increasing until the input is found
        for (int number = 1; part1 == -1; ++number) {
            program.reset();
            program.setRegister('a', number);
            // History to find oscillation
            HashSet<ArrayState> history = new HashSet<>();
            // The expected next output
            boolean high = false;

            // Continue until a signal is confirmed or broken
            for (int out = program.run(); high && out == 1
                    || !high && out == 0; out = program.run()) {
                // The state of registers
                ArrayState state = new ArrayState(program.getRegisters().clone());
                // Loop found, guaranteed clock signal
                if (history.contains(state)) {
                    part1 = number;
                    break;
                }
                // Add the state
                history.add(state);
                // Look for alternate clock
                high = !high;
            }
        }

        // Part 2 doesn't require code
        String part2 = "Transmit the Signal";

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}