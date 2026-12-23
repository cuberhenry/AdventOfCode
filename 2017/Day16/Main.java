import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.LoopDetector;

public class Main {
    private static final String NAME = "Day 16: Permutation Promenade";

    public static void main(String[] args) {
        // The list of all moves
        String[] moves = Library.getStringArray(args, ",");
        // The positions of the programs
        char[] programs = new char[16];
        // Initialize the programs
        for (int i = 0; i < programs.length; ++i) {
            programs[i] = (char) (i + 'a');
        }

        // Create a loop detector
        LoopDetector<String> loopDetector = new LoopDetector<>();

        while (!loopDetector.add(String.valueOf(programs))) {
            // Go through every move
            for (String move : moves) {
                // Perform the specific move
                switch (move.charAt(0)) {
                    // Spin
                    case 's' -> {
                        // The number of times to spin
                        int num = Integer.parseInt(move.substring(1));
                        // Repeat that many times
                        for (int i = 0; i < num; ++i) {
                            // Grab the last program
                            char help = programs[15];
                            // Shift all of the programs back
                            for (int j = 15; j > 0; --j) {
                                programs[j] = programs[j - 1];
                            }
                            // Put the last program at the front
                            programs[0] = help;
                        }
                    }
                    // Exchange
                    case 'x' -> {
                        // The two positions that are switching
                        String[] positions = move.substring(1).split("/");
                        int one = Integer.parseInt(positions[0]);
                        int two = Integer.parseInt(positions[1]);
                        // Switch the positions
                        char help = programs[one];
                        programs[one] = programs[two];
                        programs[two] = help;
                    }
                    // Partner
                    case 'p' -> {
                        // The two programs that are switching
                        String[] swaps = move.substring(1).split("/");
                        // Find the positions of the two programs
                        int one = -1;
                        int two = -1;
                        for (int i = 0; i < programs.length; ++i) {
                            if (swaps[0].charAt(0) == programs[i]) {
                                one = i;
                            }
                            if (swaps[1].charAt(0) == programs[i]) {
                                two = i;
                            }
                        }
                        // Switch the programs
                        char help = programs[one];
                        programs[one] = programs[two];
                        programs[two] = help;
                    }
                }
            }
        }

        // Part 1 finds the result after one dance
        String part1 = loopDetector.get(1);
        // Part 2 finds the result after one billion dances
        String part2 = loopDetector.get(1_000_000_000);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}