import java.util.List;

import com.aoc.mylibrary.IntCode;
import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.PermutationList;

public class Main {
    private static final String NAME = "Day 7: Amplification Circuit";

    public static void main(String[] args) {
        // Take in the input
        long[] input = Library.getLongArray(args);

        // Find all permutations of the phase settings
        PermutationList<Integer> permutations = new PermutationList<>();
        for (int i = 0; i < 5; ++i) {
            permutations.add(i);
        }

        // The highest result
        long part1 = Integer.MIN_VALUE;
        long part2 = Integer.MIN_VALUE;
        // Loop through every permutation
        for (List<Integer> settings : permutations) {
            // The result of the amplification
            long output = 0;
            // The IntCode programs
            IntCode[] programs = new IntCode[5];
            for (int i = 0; i < 5; ++i) {
                programs[i] = new IntCode(input);
                programs[i].addInput(settings.get(i));
            }
            // Part 1 finds the highest amplification through one go
            for (int i = 0; i < 5; ++i) {
                programs[i].addInput(output);
                output = programs[i].run().get(0);
            }

            // Save the highest output
            part1 = Math.max(part1, output);

            // Part 2 finds the highest amplification from a feedback loop
            // Reset the variables
            output = 0;
            programs = new IntCode[5];
            for (int i = 0; i < 5; ++i) {
                programs[i] = new IntCode(input);
                programs[i].addInput(settings.get(i) + 5L);
            }
            while (!programs[0].isFinished()) {
                for (int i = 0; i < 5; ++i) {
                    programs[i].addInput(output);
                    output = programs[i].run().get(0);
                }
            }

            // Save the highest output
            part2 = Math.max(part2, output);
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}