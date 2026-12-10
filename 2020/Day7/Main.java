import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;

import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 7: Handy Haversacks";

    public static void main(String[] args) {
        // Take in the input
        String[] input = Library.getStringArray(args);
        // The color bags within each color bag
        HashMap<String, HashSet<String>> inside = new HashMap<>();
        // The color bags that contain each color bag
        HashMap<String, HashSet<String>> outside = new HashMap<>();

        // Take in every rule
        for (String line : input) {
            // Split the rule
            String[] split = line.substring(0, line.lastIndexOf(" bag"))
                    .split(" bags contain | bags?, ");
            inside.put(split[0], new HashSet<>());
            if (!outside.containsKey(split[0])) {
                outside.put(split[0], new HashSet<>());
            }
            // Skip bags that don't have any inner bags
            if (split[1].equals("no other")) {
                continue;
            }
            // Add each of the inner bag colors
            for (int i = 1; i < split.length; ++i) {
                inside.get(split[0]).add(split[i]);
                String color = split[i].substring(split[i].indexOf(' ') + 1);
                if (!outside.containsKey(color)) {
                    outside.put(color, new HashSet<>());
                }
                outside.get(color).add(split[0]);
            }
        }

        // Part 1 finds the number of bags that can contain a shiny gold bag
        // The colors that can contain a shiny gold bag
        HashSet<String> containGold = new HashSet<>(outside.get("shiny gold"));
        // The colors to be checked
        LinkedList<String> queue = new LinkedList<>(containGold);

        // Keep going until all have been found
        while (!queue.isEmpty()) {
            HashSet<String> copy = outside.get(queue.pop());
            if (copy == null) {
                continue;
            }
            copy.removeAll(containGold);
            containGold.addAll(copy);
            queue.addAll(copy);
        }

        int part1 = containGold.size();

        // Part 2 finds the number of bags that one shiny gold bag contains
        // The number of bags
        int part2 = 0;
        // The number of bags each color bag contains
        HashMap<String, Integer> containing = new HashMap<>();
        // The bags whose contents have not yet been quantified
        HashSet<String> remaining = new HashSet<>(inside.keySet());

        // Loop until gold is counted
        while (part2 == 0) {
            for (String color : remaining) {
                if (containing.keySet().containsAll(inside.get(color)
                        .stream()
                        .map(x -> x.substring(x.indexOf(" ") + 1))
                        .toList())) {
                    int total = 0;
                    for (String inner : inside.get(color)) {
                        String[] split = inner.split(" ");
                        int num = Integer.parseInt(split[0]);
                        total += (containing.get(split[1] + " " + split[2]) + 1) * num;
                    }
                    if (color.equals("shiny gold")) {
                        part2 = total;
                        break;
                    }
                    containing.put(color, total);
                }
            }

            remaining.removeAll(containing.keySet());
        }

        // Print the answer
        Library.print(part1, part2, name);
    }
}