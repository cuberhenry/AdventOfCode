import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 6: Signals and Noise";

    public static void main(String[] args) {
        // Get all the input
        String[] input = Library.getStringArray(args, "\n");

        // The frequency of each letter
        int[][] chars = new int[input[0].length()][26];
        // Loop through each line of input
        for (String line : input) {
            // Loop through every character
            for (int i = 0; i < line.length(); ++i) {
                // Add the character to the frequencies
                ++chars[i][line.charAt(i) - 'a'];
            }
        }

        // The message
        StringBuilder part1 = new StringBuilder();
        StringBuilder part2 = new StringBuilder();
        // Loop through every character
        for (int[] charCount : chars) {
            // Add the character to the message
            part1.append((char) (Library.maxIndex(charCount) + 'a'));
            part2.append((char) (Library.minIndex(charCount) + 'a'));
        }

        // Print the message
        Library.print(part1.toString(), part2.toString(), NAME);
    }
}