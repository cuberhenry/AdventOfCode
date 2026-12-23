import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 19: An Elephant Named Joseph";

    public static void main(String[] args) {
        // The number of elves in the circle
        int number = Library.getInt(args);

        // The answer to the problem
        // Josephus problem
        int part1 = (number - (1 << 31 - Integer.numberOfLeadingZeros(number)) << 1)
                + 1;
        int part2 = 0;

        // O(1) solution for stealing across
        int lastPow = Math.powExact(3, (int) Math.floor(Math.log(number) / Math.log(3)));
        if (number == lastPow) {
            part2 = number;
        } else if (number - lastPow <= lastPow) {
            part2 = number - lastPow;
        } else {
            part2 = number * 2 - lastPow * 3;
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}