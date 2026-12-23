import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 1: Inverse Captcha";

    public static void main(String[] args) {
        // Get the input
        int[] input = Library.getDigitArray(args);

        // Part 1 finds the sum of digits that match the next digit
        int part1 = 0;
        // Part 2 finds the sum of digits that match the opposite digit
        int part2 = 0;

        // Loop through every digit in the input
        for (int i = 0; i < input.length; ++i) {
            // Adds to the total digits that match the next digit
            if (input[i] == input[(i + 1) % input.length]) {
                part1 += input[i];
            }

            // Add to the total digits that match the opposite digit
            if (input[i] == input[(i + input.length / 2) % input.length]) {
                part2 += input[i];
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}