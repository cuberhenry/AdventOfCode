import java.util.ArrayList;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 4: Giant Squid";

    /**
     * A bingo board.
     */
    private static class BingoBoard {
        /**
         * An array of integer representations of each possible solved configuration.
         */
        private static final int[] BINGOS = {
                // Horizontal
                31, 992, 31744, 1015808, 32505856,
                // Vertical
                1082401, 2164802, 4329604, 8659208, 17318416
        };

        /**
         * The numbers on the board.
         */
        private final int[][] board;
        /**
         * An integer serialization of the marked spots on the board.
         */
        private int marked = 0;

        /**
         * Constructor that takes in the board.
         * 
         * @param board the board of numbers
         */
        public BingoBoard(int[][] board) {
            this.board = board;
        }

        /**
         * Finds the number if it exists on the board and marks it, then returns whether there was a
         * bingo.
         * 
         * @param num the number drawn
         * @return whether the board has a bingo
         */
        public boolean draw(int num) {
            for (int i = 0; i < board.length; ++i) {
                for (int j = 0; j < board[i].length; ++j) {
                    if (board[i][j] == num) {
                        marked |= 1 << i * board[i].length + j;
                        return bingo();
                    }
                }
            }

            return false;
        }

        /**
         * Finds whether the board has a bingo.
         * 
         * @return whether the board has a bingo
         */
        private boolean bingo() {
            for (int bingo : BINGOS) {
                if ((marked & bingo) == bingo) {
                    return true;
                }
            }

            return false;
        }

        /**
         * Calculates the score of the board.
         * 
         * @return the score of the board
         */
        public int score() {
            int sum = 0;
            for (int i = 0; i < board.length; ++i) {
                for (int j = 0; j < board[i].length; ++j) {
                    if ((marked | (1 << i * board[i].length + j)) != marked) {
                        sum += board[i][j];
                    }
                }
            }
            return sum;
        }
    }

    public static void main(String[] args) {
        // Get the input
        String[][] input = Library.getStringMatrix(args, "\n\n", "\n");
        // Get the numbers that are called
        int[] numbers = Library.intSplit(input[0][0]);

        // Take in all the boards
        ArrayList<BingoBoard> boards = new ArrayList<>();
        for (int i = 1; i < input.length; ++i) {
            int[][] board = new int[5][];
            for (int j = 0; j < input[i].length; ++j) {
                board[j] = Library.intSplit(input[i][j]);
            }

            boards.add(new BingoBoard(board));
        }

        // The answer to the problem
        int part1 = 0;
        int part2 = 0;

        // Loop through each called number
        for (int number : numbers) {
            // Loop through every board
            for (int i = boards.size() - 1; i >= 0; --i) {
                BingoBoard board = boards.get(i);
                // Check whether the number resulted in the board winning
                if (board.draw(number)) {
                    // Part 1 finds the score of the first winning board
                    if (part1 == 0) {
                        part1 = board.score() * number;
                    }
                    // Part 2 finds the score of the last winning board
                    if (boards.size() == 1) {
                        part2 = board.score() * number;
                    }

                    boards.remove(i);
                }
            }

            if (boards.isEmpty()) {
                break;
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}