import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 4: Secure Container";

    public static void main(String[] args) {
        // Take in the input
        int[] range = Library.getIntArray(args);

        // The number of valid passwords
        int part1 = 0;
        int part2 = 0;

        // Loop through every password in the range
        for (int i = range[0]; i < range[1]; ++i) {
            // Whether the password meets the criteria
            boolean isValid1 = false;
            boolean isValid2 = false;
            // Save the potential password as a string
            String num = "" + i;
            // Loop through every pair of characters
            for (int j = 1; j < 6; ++j) {
                // Non-decreasing digits
                if (num.charAt(j) < num.charAt(j - 1)) {
                    isValid1 = isValid2 = false;
                    break;
                    // Must have at least one consecutive pair of the same digit
                } else if (num.charAt(j) == num.charAt(j - 1)) {
                    // Part 1 requires two consecutive identical digits
                    isValid1 = true;

                    // Part 2 requires that the pair not be in a group of more than 2
                    if ((j == 1 || num.charAt(j - 2) != num.charAt(j))
                            && (j == 5 || num.charAt(j + 1) != num.charAt(j))) {
                        isValid2 = true;
                    }
                }
            }
            // Include the password if it's valid
            if (isValid1) {
                ++part1;
                if (isValid2) {
                    ++part2;
                }
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}