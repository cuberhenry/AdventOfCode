import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 8: Matchsticks";

    public static void main(String[] args) {
        // Take in the input
        String[] strings = Library.getStringArray(args);

        // Initialize with values for all the quotation marks
        // Part 1 finds the number of characters decoding the strings removes
        int part1 = 2 * strings.length;
        // Part 2 finds the number of characters encoding the strings adds
        int part2 = 4 * strings.length;

        // For each line of input
        for (String string : strings) {
            // Loop through every inner character
            for (int i = 1; i < string.length() - 1; ++i) {
                // Save the current character
                char c = string.charAt(i);

                // If there's an escape character
                if (c == '\\') {
                    // An x indicates skipping more characters
                    if (string.charAt(i + 1) == 'x') {
                        part1 += 3;
                    } else {
                        ++part1;
                        ++part2;
                        ++i;
                    }
                }

                // Encode backslashes and quotations marks
                if (c == '\\' || c == '"') {
                    ++part2;
                }
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}