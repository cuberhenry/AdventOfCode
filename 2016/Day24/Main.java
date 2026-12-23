import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.PermutationList;

public class Main {
    private static final String NAME = "Day 24: Air Duct Spelunking";

    @SuppressWarnings("java:S2692")
    public static void main(String[] args) {
        // The map of whether each point is accessible
        char[][] map = Library.getCharMatrix(args);
        // The list of destinations
        ArrayList<ArrayState> dests = new ArrayList<>();

        // Loop through the whole map
        for (int i = 0; i < map.length; ++i) {
            for (int j = 0; j < map[i].length; ++j) {
                if (map[i][j] == '0') {
                    dests.add(0, new ArrayState(new int[] { j, i }));
                } else if (Character.isDigit(map[i][j])) {
                    dests.add(new ArrayState(new int[] { j, i }));
                }
            }
        }

        // Fill dead ends
        Library.fillDeadEnds(map);

        // The distance between every two destinations and the start
        int[][] dists = new int[dests.size()][dests.size()];
        // Loop through every start and destination
        for (int i = 0; i < dists.length - 1; ++i) {
            Set<ArrayState> queue = new HashSet<>();
            HashSet<ArrayState> history = new HashSet<>();

            // Start at the given destination
            queue.add(dests.get(i));
            history.add(dests.get(i));

            // Find all destinations later than this one
            int destsNeeded = dests.size() - 1 - i;

            // Take steps until all locations have been found
            for (int steps = 1; !queue.isEmpty() && destsNeeded > 0; ++steps) {
                // Move in every direction at once
                queue = queue.stream().map(s -> s.getAdjacent())
                        .flatMap(Set::stream).distinct()
                        .filter(state -> !history.contains(state)
                                && map[state.getArray()[1]][state.getArray()[0]] != '#')
                        .collect(Collectors.toSet());
                history.addAll(queue);

                // If a destination was found, save the distances
                for (ArrayState state : queue) {
                    if (dests.indexOf(state) > i) {
                        --destsNeeded;
                        dists[i][dests.indexOf(state)] = steps;
                        dists[dests.indexOf(state)][i] = steps;
                    }
                }
            }
        }

        // Get all permutations
        PermutationList<Integer> permutations = new PermutationList<>();
        for (int i = 1; i < dests.size(); ++i) {
            permutations.add(i);
        }

        // The answer to the problem
        int part1 = Integer.MAX_VALUE;
        int part2 = Integer.MAX_VALUE;
        // Loop through every permutation
        for (List<Integer> perm : permutations) {
            // Put zero at the front
            perm.add(0, 0);
            // Add the distance for each leg of the journey
            int dist = 0;
            for (int i = 1; i < perm.size(); ++i) {
                dist += dists[perm.get(i - 1)][perm.get(i)];
            }

            part1 = Math.min(dist, part1);
            dist += dists[perm.getLast()][0];
            part2 = Math.min(dist, part2);
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}