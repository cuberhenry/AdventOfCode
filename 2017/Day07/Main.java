import java.util.ArrayList;
import java.util.HashMap;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 7: Recursive Circus";

    /**
     * A program in the balancing act.
     */
    private static class Program {
        /**
         * The name of the program.
         */
        private final String name;
        /**
         * The size of the program itself.
         */
        private int size;
        /**
         * The size of the program and all the programs above it.
         */
        private int towerSize;
        /**
         * The programs that are above it.
         */
        private final ArrayList<Program> above = new ArrayList<>();
        /**
         * The program holding this program up.
         */
        private Program below;

        /**
         * Constructor that passes in the name.
         * 
         * @param name the name of the program
         */
        public Program(String name) {
            this.name = name;
        }

        /**
         * Get the wrong weight above this program, or -1 if they're all right.
         * 
         * @return the wrong weight above this program, or -1 if they're all right
         */
        public int findWrongWeight() {
            // Can't be wrong if nothing is balancing on this program
            if (above.isEmpty()) {
                return -1;
            }

            // See if any program in a tower above is unbalanced
            for (Program p : above) {
                int aboveSize = p.findWrongWeight();
                if (aboveSize != -1) {
                    return aboveSize;
                }
            }

            // If the first and last program differ, the second one is correct
            if (above.getFirst().towerSize() != above.getLast().towerSize()) {
                if (above.getFirst().towerSize() == above.get(1).towerSize()) {
                    return above.getFirst().towerSize() - above.getLast().towerSize()
                            + above.getLast().size;
                }
                return above.getLast().towerSize() - above.getFirst().towerSize()
                        + above.getFirst().size;
            }
            // If the first and last are the same, that's correct if there's one that doesn't match
            for (int i = 1; i < above.size() - 1; ++i) {
                if (above.get(i).towerSize() != above.getFirst().towerSize()) {
                    return above.getLast().towerSize() - above.get(i).towerSize()
                            + above.get(i).size;
                }
            }

            // Return -1 if all weights are correct
            return -1;
        }

        /**
         * Calculate the tower size, or return it if it already exists.
         * 
         * @return the size of this program and all those above it
         */
        public int towerSize() {
            if (towerSize != 0) {
                return towerSize;
            }
            towerSize = size;
            for (Program p : above) {
                towerSize += p.towerSize();
            }
            return towerSize;
        }
    }

    public static void main(String[] args) {
        // Take in the input
        String[][] input = Library.getStringMatrix(args, "\\W+");

        // Map each program's name to the program
        HashMap<String, Program> map = new HashMap<>();
        // Loop through each program
        for (String[] line : input) {
            // Get or create it
            Program program;
            if (map.containsKey(line[0])) {
                program = map.get(line[0]);
            } else {
                program = new Program(line[0]);
                map.put(line[0], program);
            }
            // Set its size
            program.size = Integer.parseInt(line[1]);
            // Add every program above it
            for (int i = 2; i < line.length; ++i) {
                // Get or create the program
                Program other;
                if (map.containsKey(line[i])) {
                    other = map.get(line[i]);
                } else {
                    other = new Program(line[i]);
                    map.put(line[i], other);
                }
                // Add it in both directions
                program.above.add(other);
                other.below = program;
            }
        }

        // Find the root program
        Program root = map.get(input[0][0]);
        while (root.below != null) {
            root = root.below;
        }

        // Part 1 finds the root program's name
        String part1 = root.name;
        // Part 2 finds the correct weight of the incorrect program
        int part2 = root.findWrongWeight();

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}