import java.util.HashMap;
import java.util.Map.Entry;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 1: Dusty Shed";

    public static void main(String[] args) {
        int[] input = Library.getIntArray(args);

        // Convert the input into a map of counts for each id
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int id : input) {
            if (!map.containsKey(id)) {
                map.put(id, 0);
            }
            map.put(id, map.get(id) + 1);
        }

        // The answer to the problem
        int part1 = 1;
        int part2 = 1;

        // Stores the most and least common ids
        int[] most = new int[3];
        int[] least = new int[3];

        // Loop through every unique id
        for (Entry<Integer, Integer> entry : map.entrySet()) {
            // Loop through each of the three most common ids so far
            for (int i = 0; i < most.length; ++i) {
                // If we have less than three ids or it's greater than the current one
                if (!map.containsKey(most[i]) || entry.getValue() > map.get(most[i])) {
                    // Move them all over and save the new id
                    for (int j = most.length - 1; j > i; --j) {
                        most[j] = most[j - 1];
                    }
                    most[i] = entry.getKey();
                    break;
                }
            }

            // Loop through each of the three least common ids so far
            for (int i = 0; i < least.length; ++i) {
                // If we have less than three ids or it's less than the current one
                if (!map.containsKey(least[i]) || entry.getValue() < map.get(least[i])) {
                    // Move them all over and save the new id
                    for (int j = least.length - 1; j > i; --j) {
                        least[j] = least[j - 1];
                    }
                    least[i] = entry.getKey();
                    break;
                }
            }
        }

        // Find the answers
        for (int i = 0; i < 3; ++i) {
            part1 *= most[i];
            part2 *= least[i];
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}