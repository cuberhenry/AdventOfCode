import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 21: Allergen Assessment";

    public static void main(String args[]) {
        String[] input = Library.getStringArray(args);
        // // The list of all allergens
        // ArrayList<String> allergens = new ArrayList<>();
        // The possible sources for each allergen
        HashMap<String, ArrayList<String>> possibilities = new HashMap<>();
        // The amount of times each ingredient appears
        HashMap<String, Integer> ingredientCounts = new HashMap<>();

        // Continue through every item
        for (String food : input) {
            // Split up the two parts to the item
            String[] ingredientList = food.substring(0, food.indexOf('(') - 1).split(" ");
            String[] allergenInfo = food.substring(food.indexOf('(') + 10, food.length() - 1)
                    .split(", ");

            // Copy the Array into an ArrayList
            ArrayList<String> ingredients = new ArrayList<String>();
            for (String ingredient : ingredientList) {
                ingredients.add(ingredient);
                // Add to the ingredient counts
                if (ingredientCounts.containsKey(ingredient)) {
                    ingredientCounts.put(ingredient, ingredientCounts.get(ingredient) + 1);
                } else {
                    ingredientCounts.put(ingredient, 1);
                }
            }

            // Loop through every allergen
            for (String allergen : allergenInfo) {
                // If it's already been added
                if (possibilities.containsKey(allergen)) {
                    // Remove all the ingredients that aren't in this item
                    possibilities.get(allergen).retainAll(ingredients);
                } else {
                    // Add a copy of the ingredients as the potential list for this allergen
                    possibilities.put(allergen, new ArrayList<>(ingredients));
                }
            }
        }

        // Part 1 finds the count of each ingredient that doesn't have an allergen
        ArrayList<String> ingredients = new ArrayList<>(ingredientCounts.keySet());
        // Remove ingredients that have allergens
        for (String allergen : possibilities.keySet()) {
            ingredients.removeAll(possibilities.get(allergen));
        }

        // Sum up the counts of each ingredient's appearances
        long part1 = 0;
        for (String ingredient : ingredients) {
            part1 += ingredientCounts.get(ingredient);
        }

        // Part 2 finds the ingredient containing each allergen
        // Get an alphabetized list of allergens
        ArrayList<String> allergens = new ArrayList<>(possibilities.keySet());
        Collections.sort(allergens);
        // The final answer on which ingredients contain each allergen
        String[] answers = new String[allergens.size()];

        // Loop through every allergen's possibilities
        for (int i = 0; i < allergens.size(); ++i) {
            String allergen = allergens.get(i);
            // If there's only one
            if (possibilities.get(allergen).size() == 1) {
                // Declare it
                answers[i] = possibilities.get(allergen).getFirst();
                // It can only have one allergen, so remove it from the others
                for (ArrayList<String> list : possibilities.values()) {
                    list.remove(answers[i]);
                }
                // Start over
                i = -1;
            }
        }

        // Get the canonical dangerous ingredient list
        String part2 = answers[0];
        for (int i = 1; i < answers.length; ++i) {
            part2 += ',' + answers[i];
        }

        // Print the answer
        Library.print(part1, part2, name);
    }
}