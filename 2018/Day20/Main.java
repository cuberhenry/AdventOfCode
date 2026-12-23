import java.util.Collections;
import java.util.HashMap;
import java.util.Stack;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.Pose;

public class Main {
    private static final String NAME = "Day 20: A Regular Map";

    public static void main(String[] args) {
        // Take in the regular expression
        String regex = Library.getString(args);
        // The distance to each of the crossroads
        Stack<Pose> branches = new Stack<>();
        // Your current position
        Pose pos = new Pose();
        // The distances to each room
        HashMap<ArrayState, Integer> dists = new HashMap<>();
        dists.put(pos.getPosition(), 0);

        // Loop through each character between the bookends
        for (char c : regex.substring(1, regex.length() - 1).toCharArray()) {
            switch (c) {
                // Save the start of a new branch
                case '(' -> branches.push(new Pose(pos));
                // Switching to a different branch
                case '|' -> pos = new Pose(branches.peek());
                // Ending a branch
                case ')' -> pos = branches.pop();
                // Character representing a new room
                default -> {
                    ArrayState prevState = pos.getPosition();
                    // Move in the given direction
                    pos.move(c);

                    // Save the new move if it doesn't double back
                    ArrayState newState = pos.getPosition();
                    if (!dists.containsKey(newState)) {
                        dists.put(newState, dists.get(prevState) + 1);
                    }
                }
            }
        }

        // The answer to the problem
        int part1 = Collections.max(dists.values());
        long part2 = dists.values().stream().filter(value -> value >= 1000).count();

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}