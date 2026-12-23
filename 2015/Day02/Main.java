import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 2: I Was Told There Would Be No Math";

    public static void main(String[] args) {
        // Take in the input
        int[][] presents = Library.getIntMatrix(args);

        // The answer to the problem
        int part1 = 0;
        int part2 = 0;
        // For every present
        for (int[] dimensions : presents) {
            // Part 1 finds the area of wrapping paper needed
            int front = dimensions[0] * dimensions[1];
            int side = dimensions[1] * dimensions[2];
            int top = dimensions[2] * dimensions[0];
            // Surface area of the present
            part1 += 2 * (front + side + top);
            // Extra wrapping paper the size of the smallest size
            part1 += Math.min(Math.min(front, side), top);

            // Part 2 finds the length of ribbon needed for all the presents
            part2 += 2 * (Library.sum(dimensions) - Library.max(dimensions));
            // Extra ribbon for the bow
            part2 += dimensions[0] * dimensions[1] * dimensions[2];
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}