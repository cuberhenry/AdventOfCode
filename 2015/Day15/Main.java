import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.SumCombinationList;

public class Main {
    private static final String NAME = "Day 15: Science for Hungry People";

    public static void main(String[] args) {
        // Take in the list of ingredients
        int[][] ingredients = Library.getIntMatrix(args);

        int part1 = 0;
        int part2 = 0;

        // Loop through every possible combination
        for (ArrayState combination : new SumCombinationList(100, ingredients.length)) {
            int[] amounts = combination.getArray();

            // The score of the current combination
            int score = 1;
            // Loop through every attribute
            for (int i = 0; i < 4; ++i) {
                // The score for the attribute
                int total = 0;
                // Loop through every ingredient
                for (int j = 0; j < ingredients.length; ++j) {
                    // Add the attribute's score contributed by this ingredient
                    total += ingredients[j][i] * amounts[j];
                }
                // If the total is 0, immediately disqualify this combination
                if (total <= 0) {
                    score = 0;
                    break;
                }
                // Contribute the attribute to the total score
                score *= total;
            }
            // Part 1 finds the highest-scoring cookie recipe
            part1 = Math.max(part1, score);

            // Part 2 finds the highest-scoring cookie recipe that's exactly 500 calories
            // The number of calories in this combination
            int numCalories = 0;
            // Loop through every ingredient
            for (int i = 0; i < ingredients.length; ++i) {
                // Add the number of calories contributed by that ingredient
                numCalories += ingredients[i][4] * amounts[i];
            }
            // Only count combinations that are 500 calories
            if (numCalories == 500) {
                part2 = Math.max(part2, score);
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}