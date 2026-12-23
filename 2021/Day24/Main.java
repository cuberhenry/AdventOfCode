import java.util.Scanner;
import java.util.Stack;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 24: Arithmetic Logic Unit";

    public static void main(String[] args) {
        // Get a scanner over the input
        Scanner sc = Library.getScanner(args);
        // The relevant input
        int[][] input = new int[14][2];

        // Loop through each set of instructions and get the input
        for (int i = 0; i < 14; ++i) {
            sc.nextLine();
            sc.nextLine();
            sc.nextLine();
            sc.nextLine();
            sc.nextLine();
            input[i][0] = Integer.parseInt(sc.nextLine().split(" ")[2]);
            sc.nextLine();
            sc.nextLine();
            sc.nextLine();
            sc.nextLine();
            sc.nextLine();
            sc.nextLine();
            sc.nextLine();
            sc.nextLine();
            sc.nextLine();
            input[i][1] = Integer.parseInt(sc.nextLine().split(" ")[2]);
            sc.nextLine();
            sc.nextLine();
        }

        // The stack of pushed indices
        Stack<Integer> stack = new Stack<>();
        // The answer
        int[] highest = new int[14];
        int[] lowest = new int[14];
        // Loop through each instruction
        for (int i = 0; i < 14; ++i) {
            // If the first input is 0, push
            if (input[i][0] > 0) {
                stack.push(i);
            } else {
                // Get the previous index
                int index = stack.pop();
                // Get the change between the two parameters
                int delta = input[index][1] + input[i][0];
                // Find the lowest or highest value allowed for both indices
                highest[index] = Math.min(9, 9 - delta);
                highest[i] = Math.min(9, 9 + delta);
                lowest[index] = Math.max(1, 1 - delta);
                lowest[i] = Math.max(1, 1 + delta);
            }
        }

        // Part 1 finds the highest valid number
        long part1 = Library.concatenateLong(highest);
        // Part 2 finds the lowest valid number
        long part2 = Library.concatenateLong(lowest);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}