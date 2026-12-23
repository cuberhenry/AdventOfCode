import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 4: The Ideal Stocking Stuffer";

    public static void main(String[] args) {
        // Take in the input
        String secretKey = Library.getString(args);
        // The answer to the problem
        int part1 = 0;
        int part2 = 0;

        // Until both answers are found
        for (int i = 1; part2 == 0; ++i) {
            String hash = Library.md5(secretKey + i);

            // Part 1 finds the first hash with five leading zeroes
            if (part1 == 0 && hash.length() < 28) {
                part1 = i;
            }

            // Part 2 finds the first hash with six leading zeroes
            if (hash.length() < 27) {
                part2 = i;
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}