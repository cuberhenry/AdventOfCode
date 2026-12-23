import java.util.Arrays;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 8: Two-Factor Authentication";

    public static void main(String[] args) {
        String[] instructions = Library.getStringArray(args);

        // The screen of pixels
        boolean[][] screen = new boolean[6][50];

        // Loop through every instruction
        for (String instr : instructions) {
            String[] split = instr.split(" ");
            int[] numbers = Library.intSplit(instr);
            if (split[0].equals("rect")) {
                // Light up a rectangle
                // Light the rectangle
                for (int i = 0; i < numbers[1]; ++i) {
                    for (int j = 0; j < numbers[0]; ++j) {
                        screen[i][j] = true;
                    }
                }
            } else if (instr.substring(7, 10).equals("row")) {
                // Spin a row to the right
                // Get the numbers from the instruction
                int row = numbers[0];
                int num = numbers[1];
                // Repeat num times
                for (int i = 0; i < num % 50; ++i) {
                    // Save the edge
                    boolean save = screen[row][49];
                    // Move the row
                    for (int j = 49; j > 0; --j) {
                        screen[row][j] = screen[row][j - 1];
                    }
                    // Put the edge back
                    screen[row][0] = save;
                }
            } else {
                // Spin a column down
                // Get the numbers from the instruction
                int col = numbers[0];
                int num = numbers[1];
                // Repeat num times
                for (int i = 0; i < num % 6; ++i) {
                    // Save the edge
                    boolean save = screen[5][col];
                    // Move the column
                    for (int j = 5; j > 0; --j) {
                        screen[j][col] = screen[j - 1][col];
                    }
                    // Put the edge back
                    screen[0][col] = save;
                }
            }
        }

        // Part 1 finds the number of pixels that are on after all the instructions
        int part1 = Library.count(screen);
        // Part 2 finds the message on the screen
        String part2 = Library.read(screen);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}