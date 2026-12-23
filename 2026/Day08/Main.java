import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 8: Word Pass";

    public static void main(String[] args) {
        // Take in the input
        String[][] input = Library.getStringMatrix(args);

        // The pass password word
        StringBuilder part1 = new StringBuilder();
        StringBuilder part2 = new StringBuilder();

        // The initial letters
        String seed = input[0][1];
        // The index the password starts at (0-index)
        long start = Integer.parseInt(input[1][2]) - 1L;
        // The length of the password
        int length = Integer.parseInt(input[2][2]);

        // Part 1 finds the password starting at start
        // Loop through each letter in the password
        for (int i = 0; i < length; ++i) {
            // Get the initial index of that letter
            long index = start + i;
            // Continue until the seeded letter is identified
            while (index >= seed.length()) {
                // Subtract to identify the nth letter added
                index -= seed.length();
                // Identify which step added this letter using reverse Gauss's formula
                long step = (long) (Math.sqrt(1.0 + 8 * index) - 1) / 2 + 1;
                // Get the position within that step
                long position = index - step * (step - 1) / 2;
                // Identify the index of the letter that was copied here
                index = (step - 1) * 2 - position;
            }

            // Add the original letter from the seed
            part1.append(seed.charAt((int) index));
        }

        // Part 2 finds the password starting 100000000000000 beyond start
        start += 100000000000000L;

        // Loop through each letter in the password
        for (int i = 0; i < length; ++i) {
            // Get the initial index of that letter
            long index = start + i;
            // Continue until the seeded letter is identified
            while (index >= seed.length()) {
                // Subtract to identify the nth letter added
                index -= seed.length();
                // Identify which step added this letter using reverse Gauss's formula
                long step = (long) (Math.sqrt(1.0 + 8 * index) - 1) / 2 + 1;
                // Get the position within that step
                long position = index - step * (step - 1) / 2;
                // Identify the index of the letter that was copied here
                index = (step - 1) * 2 - position;
            }

            // Add the original letter from the seed
            part2.append(seed.charAt((int) index));
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}