import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 3: No Matter How You Slice It";

    public static void main(String[] args) {
        int[][] claims = Library.getIntMatrix(args);
        // The number of claims for each square of fabric
        int[][] fabric = new int[1000][1000];

        // The answer to the problem
        int part1 = 0;
        int part2 = 0;

        // Loop through every claim for each claim
        for (int[] claim : claims) {
            // Increase the number of claims for each square
            for (int i = claim[1]; i < claim[1] + claim[3]; ++i) {
                for (int j = claim[2]; j < claim[2] + claim[4]; ++j) {
                    if (fabric[i][j] == 1) {
                        ++part1;
                    }
                    ++fabric[i][j];
                }
            }
        }

        // Loop through every claim
        for (int[] claim : claims) {
            boolean found = true;
            // Loop through every square in the claim
            for (int j = claim[1]; j < claim[1] + claim[3] && found; ++j) {
                for (int k = claim[2]; k < claim[2] + claim[4]; ++k) {
                    // If claimed more than once, break out
                    if (fabric[j][k] > 1) {
                        found = false;
                        break;
                    }
                }
            }

            // If this is the claim, print the ID
            if (found) {
                part2 = claim[0];
                break;
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}