import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 14: One-Time Pad";

    public static void main(String[] args) {
        // Take in the input
        String salt = Library.getString(args);

        // The indeces of keys
        ArrayList<Integer> indices1 = new ArrayList<>();
        ArrayList<Integer> indices2 = new ArrayList<>();
        // Possible keys: [index, character]
        ArrayList<int[]> repetitions1 = new ArrayList<>();
        ArrayList<int[]> repetitions2 = new ArrayList<>();

        // Until a break is found
        for (int index = 0; indices1.size() < 64 || !repetitions1.isEmpty() || indices2.size() < 64
                || !repetitions2.isEmpty(); ++index) {
            // Remove expired repetitions
            if (!repetitions1.isEmpty() && repetitions1.getFirst()[0] + 1000 < index) {
                repetitions1.removeFirst();
            }
            if (!repetitions2.isEmpty() && repetitions2.getFirst()[0] + 1000 < index) {
                repetitions2.removeFirst();
            }
            // The input string
            String hash = Library.md5(salt + index, true);
            String stretched = hash;
            for (int i = 0; i < 2016; ++i) {
                // Find the hash of the string
                stretched = Library.md5(stretched, true);
            }

            // The first sequence of three
            Pattern pattern = Pattern.compile("((\\w)\\2{2})");
            if (indices1.size() < 64) {
                Matcher matcher = pattern.matcher(hash);
                if (matcher.find()) {
                    repetitions1.add(new int[] { index, matcher.group(1).charAt(0) });
                }
            }
            if (indices2.size() < 64) {
                Matcher matcher = pattern.matcher(stretched);
                if (matcher.find()) {
                    repetitions2.add(new int[] { index, matcher.group(1).charAt(0) });
                }
            }

            // Check for sequences of five
            pattern = Pattern.compile("((\\w)\\2{4})");
            Matcher matcher = pattern.matcher(hash);
            // For each sequence of five
            while (matcher.find()) {
                // Loop through every previous sequence of three
                for (int i = repetitions1.size() - 2; i >= 0; --i) {
                    // If they match characters, the previous hash was a key
                    if (repetitions1.get(i)[1] == matcher.group(1).charAt(0)) {
                        indices1.add(repetitions1.remove(i)[0]);
                    }
                }
            }
            matcher = pattern.matcher(stretched);
            // For each sequence of five
            while (matcher.find()) {
                // Loop through every previous sequence of three
                for (int i = repetitions2.size() - 2; i >= 0; --i) {
                    // If they match characters, the previous hash was a key
                    if (repetitions2.get(i)[1] == matcher.group(1).charAt(0)) {
                        indices2.add(repetitions2.remove(i)[0]);
                    }
                }
            }
        }

        // Sort the list
        indices1.sort(null);
        indices2.sort(null);

        int part1 = indices1.get(63);
        int part2 = indices2.get(63);

        // Print the 64th key
        Library.print(part1, part2, NAME);
    }
}