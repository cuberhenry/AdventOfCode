import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.RangeSolver;

public class Main {
    private static final String NAME = "Day 5: Cafeteria";

    public static void main(String[] args) {
        // Take in the input
        String[][] input = Library.getStringMatrix(args, "\n\n", "\n");
        // The list of ranges of fresh ingredients
        RangeSolver fresh = new RangeSolver();
        // Loop through every range
        for (String range : input[0]) {
            fresh.addRange(Library.longSplit(range));
        }

        // Part 1 finds the number of available ingredients that are fresh
        int part1 = 0;
        for (String ingredient : input[1]) {
            if (fresh.contains(Long.parseLong(ingredient))) {
                ++part1;
            }
        }

        // Part 2 finds the total number of fresh ingredients
        long part2 = fresh.size();

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}