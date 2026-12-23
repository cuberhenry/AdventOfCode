import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.RangeSolver;

public class Main {
    private static final String NAME = "Day 20: Firewall Rules";

    public static void main(String[] args) {
        // Get a solver
        RangeSolver solver = Library.getRangeSolver(args);

        // The answer to the problem
        long part1 = solver.getRanges().getFirst()[1] + 1;
        long part2 = 4294967296L - solver.size();

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}