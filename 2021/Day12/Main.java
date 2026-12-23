import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 12: Passage Pathing";

    private static final String START = "start";
    private static final String END = "end";

    public static void main(String[] args) {
        String[][] input = Library.getStringMatrix(args, "-");
        // All the caves each cave is connected to
        HashMap<String, HashSet<String>> edges = new HashMap<>();
        // Loop through each path between caves
        for (String[] line : input) {
            // If not leaving end or arriving at start, add each cave to the other
            if (!(line[0].equals(END) || line[1].equals(START))) {
                if (!edges.containsKey(line[0])) {
                    edges.put(line[0], new HashSet<>());
                }
                edges.get(line[0]).add(line[1]);
            }
            if (!(line[0].equals(START) || line[1].equals(END))) {
                if (!edges.containsKey(line[1])) {
                    edges.put(line[1], new HashSet<>());
                }
                edges.get(line[1]).add(line[0]);
            }
        }

        record Path(Set<String> prev, String current, boolean duplicate) {}

        // All of the current BFS paths
        ArrayDeque<Path> openPaths = new ArrayDeque<>();
        // All paths start at start
        openPaths.add(new Path(Set.of(START), START, false));
        // The number of unique completed paths
        int part1 = 0;
        int part2 = 0;
        // Continue until all paths have been completed
        while (!openPaths.isEmpty()) {
            // Look at the next path
            Path path = openPaths.remove();
            // Loop through every possible destination
            for (String cave : edges.get(path.current())) {
                // End finishes the path immediately
                if (cave.equals(END)) {
                    // Part 1 enters each small cave at most once
                    // Part 2 can enter up to one small cave twice and the rest once
                    ++part2;
                    if (!path.duplicate()) {
                        ++part1;
                    }
                    continue;
                }

                boolean duplicate = path.duplicate();

                // Trim for repeated small caves
                if (Character.isLowerCase(cave.charAt(0)) && path.prev().contains(cave)) {
                    if (duplicate) {
                        continue;
                    }
                    duplicate = true;
                }

                // Add the new path
                HashSet<String> newPrev = new HashSet<>(path.prev());
                newPrev.add(cave);
                openPaths.add(new Path(newPrev, cave, duplicate));
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}