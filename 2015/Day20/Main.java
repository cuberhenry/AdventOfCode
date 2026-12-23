import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 20: Infinite Elves and Infinite Houses";

    public static void main(String[] args) {
        // The number to find
        int number = Library.getInt(args);

        // Part 1 has elves deliver 10 times the presents to infinite houses
        int part1 = solve(number, 10, number / 10);
        // Part 2 has elves deliver 11 times the presents to 50 houses
        int part2 = solve(number, 11, 50);

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    private static int solve(int number, int perHouse, int numDeliveries) {
        // The number of presents delivered to each house
        int[] presents = new int[number / 10];
        // The answer to the problem
        int index = presents.length;

        // Loop through every relevant elf
        for (int i = 1; i < index; ++i) {
            // Loop through every relevant house to be delivered to
            for (int j = i; j < index; j += i) {
                // Deliver only to 50 houses
                if ((j - i) / i == numDeliveries) {
                    break;
                }

                // Deliver presents
                presents[j] += i;

                // If it passes the minimum and is earlier than the current answer
                if (presents[j] >= number / perHouse && j < index) {
                    // Save the index
                    index = j;
                }
            }
        }

        return index;
    }
}