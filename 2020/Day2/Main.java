import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 2: Password Philosophy";

    public static void main(String[] args) {
        String[] input = Library.getStringArray(args);

        // The number of valid passwords
        int part1 = 0;
        int part2 = 0;

        // Loop through every password
        for (String line : input) {
            // Split the information from the line
            String[] split = line.split(" ");
            char letter = split[1].charAt(0);
            int[] bounds = Library.intSplit(split[0], "-");

            // Part 1 finds the number of passwords that have the given letter
            // within the range number of times
            int count = 0;
            // Loop through every character
            for (int i = 0; i < split[2].length(); ++i) {
                // Record if it matches the letter
                if (split[2].charAt(i) == letter) {
                    ++count;
                }
            }
            // If the count is within the bounds, it's valid
            if (count >= bounds[0] && count <= bounds[1]) {
                ++part1;
            }

            // Part 2 finds the number of passwords where exactly one of the given
            // indexes points to the given letter
            if (split[2].charAt(bounds[0] - 1) == letter
                    ^ split[2].charAt(bounds[1] - 1) == letter) {
                ++part2;
            }
        }

        // Print the answer
        Library.print(part1, part2, name);
    }
}