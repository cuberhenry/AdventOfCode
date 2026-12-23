import java.util.Arrays;
import java.util.HashSet;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 4: High-Entropy Passphrases";

    public static void main(String[] args) {
        String[][] passphrases = Library.getStringMatrix(args);

        // The number of valid passphrases
        int part1 = 0;
        int part2 = 0;

        // Loop through every line of input
        for (String[] passphrase : passphrases) {
            // Part 1 finds the number of passphrases with no duplicate words
            HashSet<String> words = new HashSet<>(Arrays.asList(passphrase));
            // If no items were lost in the unique set
            if (passphrase.length == words.size()) {
                ++part1;

                // Part 2 finds the number of passphrases with no anagram words
                // Sort all words to find anagrams
                HashSet<String> sorted = new HashSet<>();
                for (String word : words) {
                    char[] array = word.toCharArray();
                    Arrays.sort(array);
                    // If that anagram already exists
                    if (!sorted.add(String.valueOf(array))) {
                        // Isn't valid
                        break;
                    }
                }
                // If no items were lost in the unique set
                if (passphrase.length == sorted.size()) {
                    ++part2;
                }
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}