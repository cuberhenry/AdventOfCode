import java.util.ArrayList;
import java.util.Scanner;

import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 4: Giant Squid";

    public static void main(String[] args) {
        // Get a scanner
        Scanner sc = Library.getScanner(args);
        // Get the numbers that are called
        String[] split = sc.nextLine().split(",");
        int[] numbers = new int[split.length];
        for (int i = 0; i < split.length; ++i) {
            numbers[i] = Integer.parseInt(split[i]);
        }

        // Take in all the boards
        ArrayList<int[][]> boards = new ArrayList<>();
        while (sc.hasNextLine()) {
            int[][] board = new int[5][5];
            // Skip the newline
            sc.nextLine();
            // Loop through each row
            for (int i = 0; i < 5; ++i) {
                // Clean up the input
                split = sc.nextLine().trim().replace("  ", " ").split(" ");
                // Loop through each number
                for (int j = 0; j < 5; ++j) {
                    board[i][j] = Integer.parseInt(split[j]);
                }
            }
            boards.add(board);
        }

        // Loop through each called number
        for (int number : numbers) {
            // Loop through every board
            for (int i = 0; i < boards.size(); ++i) {
                // Loop through every square in the board
                for (int j = 0; j < 5; ++j) {
                    for (int k = 0; k < 5; ++k) {
                        // If there's a match
                        if (boards.get(i)[j][k] == number) {
                            // Mark it
                            boards.get(i)[j][k] = -1;
                            // Look for a horizontal win
                            boolean win = true;
                            for (int l = 0; l < 5; ++l) {
                                if (boards.get(i)[j][l] != -1) {
                                    win = false;
                                    break;
                                }
                            }
                            // Look for a vertical win
                            if (!win) {
                                win = true;
                                for (int l = 0; l < 5; ++l) {
                                    if (boards.get(i)[l][k] != -1) {
                                        win = false;
                                        break;
                                    }
                                }
                            }

                            // If it was a win
                            if (win) {
                                // Part 1 finds the score of the first winning board
                                if (PART == 1) {
                                    // Add up all the unmarked values
                                    int sum = 0;
                                    for (int l = 0; l < 5; ++l) {
                                        for (int m = 0; m < 5; ++m) {
                                            if (boards.get(i)[l][m] != -1) {
                                                sum += boards.get(i)[l][m];
                                            }
                                        }
                                    }

                                    // Print the answer
                                    System.out.println(sum * number);
                                    return;
                                }

                                // Part 2 finds the score of the last winning board
                                if (PART == 2) {
                                    // Only if it's the last board
                                    if (boards.size() == 1) {
                                        // Add up all the unmarked values
                                        int sum = 0;
                                        for (int l = 0; l < 5; ++l) {
                                            for (int m = 0; m < 5; ++m) {
                                                if (boards.get(i)[l][m] != -1) {
                                                    sum += boards.get(i)[l][m];
                                                }
                                            }
                                        }

                                        // Print the answer
                                        System.out.println(sum * number);
                                        return;
                                    }
                                }

                                // Remove the winning board
                                boards.remove(i);

                                // Do looping cleanup
                                if (i == boards.size()) {
                                    j = 5;
                                    break;
                                }
                                j = 0;
                                k = -1;
                            }
                        }
                    }
                }
            }
        }
    }
}