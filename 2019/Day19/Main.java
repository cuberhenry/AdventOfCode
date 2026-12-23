import com.aoc.mylibrary.IntCode;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 19: Tractor Beam";

    public static void main(String[] args) {
        // Take in the program
        String input = Library.getString(args);

        // Part 1 finds the number of squares within the 50x50 beam
        int part1 = 0;

        // The left bound of the beam
        int leftBound = 0;
        // Loop through every square in the first 50x50
        for (int i = 0; i < 50; ++i) {
            for (int j = leftBound; j < 50; ++j) {
                // Run the program
                IntCode program = new IntCode(input);
                program.addInput(j);
                program.addInput(i);

                // If it is being pulled, add
                if (program.run().getFirst() == 0) {
                    if (j != leftBound) {
                        break;
                    }
                    ++leftBound;
                } else {
                    ++part1;
                }
            }
        }

        // Part 2 finds the first place to fit a 100x100 within the beam
        int part2 = 0;
        // Must be at least 100 to the right
        int x = 100;
        int y = 0;

        // Continue until a square is found
        while (true) {
            // Continue until the top right corner is in the beam
            while (true) {
                // Run the program with the coordinates
                IntCode program = new IntCode(input);
                program.addInput(x);
                program.addInput(y);
                if (program.run().getFirst() == 1) {
                    break;
                }
                ++y;
            }

            // Check the coordinate at the bottom left of the 100x100 square
            IntCode program = new IntCode(input);
            program.addInput(x - 99L);
            program.addInput(y + 99L);
            if (program.run().get(0) == 1) {
                // Print the answer
                part2 = (x - 99) * 10000 + y;
                break;
            }

            // Move to the right
            ++x;
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}