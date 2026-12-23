import java.util.ArrayList;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 17: Spinlock";

    public static void main(String[] args) {
        // The number of steps to move forward each time
        int steps = Library.getInt(args);
        // The current pointer
        int position = 0;

        // Create a data structure
        ArrayList<Integer> spinlock = new ArrayList<>();
        // Add the initial value
        spinlock.add(0);

        // Loop through every value to add
        for (int i = 1; i <= 2017; ++i) {
            // Move forward step number of values
            position = (position + steps) % i + 1;
            // Insert the new value
            spinlock.add(position, i);
        }

        // Part 1 finds the number after 2017 with 2017 numbers
        int part1 = spinlock.get((spinlock.indexOf(2017) + 1) % spinlock.size());
        // Part 2 finds the number after 0 with 50 million numbers
        int part2 = spinlock.get(1);

        // Loop through every value to add
        for (int i = 2018; i <= 50_000_000; ++i) {
            // Move forward step number of values
            position = (position + steps) % i + 1;
            // Update the second value if applicable
            if (position == 1) {
                part2 = i;
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}