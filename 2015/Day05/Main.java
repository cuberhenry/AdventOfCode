import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 5: Doesn't He Have Intern-Elves For This?";

    public static void main(String[] args) {
        // Take in the input
        String[] strings = Library.getStringArray(args);

        // The number of nice strings
        int part1 = 0;
        int part2 = 0;

        // For every input
        for (String string : strings) {
            // Part 1 finds strings that have at least three vowels,
            boolean threeVowels = string.matches(".*([aeiou].*){3}");
            // a pair of subsequent matching letters,
            boolean pair = string.matches(".*(.)\\1.*");
            // and does not contain a forbidden pair of letters
            boolean forbidden = string.contains("ab") || string.contains("cd")
                    || string.contains("pq") || string.contains("xy");
            if (threeVowels && pair && !forbidden) {
                ++part1;
            }

            // Part 2 finds strings that contain a non-overlapping copied pair of letters
            boolean duplicatePair = string.matches(".*(.{2}).*\\1.*");
            // and a pair of matching letters with exactly one between them
            boolean sandwich = string.matches(".*(.).\\1.*");
            if (duplicatePair && sandwich) {
                ++part2;
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}