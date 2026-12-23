import java.util.ArrayList;
import java.util.HashMap;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 6: Universal Orbit Map";

    public static void main(String[] args) {
        // Take in the input
        String[][] input = Library.getStringMatrix(args, "\\)");

        // A list of all objects
        ArrayList<String> objects = new ArrayList<>();
        // A lookup to see what an object is orbiting
        HashMap<String, String> orbits = new HashMap<>();

        // Take in every line
        for (String[] orbit : input) {
            // Add new objects
            if (!objects.contains(orbit[0])) {
                objects.add(orbit[0]);
            }
            if (!objects.contains(orbit[1])) {
                objects.add(orbit[1]);
            }
            // Add the orbit info
            orbits.put(orbit[1], orbit[0]);
        }

        // A lookup for how many orbits (direct or indirect) an object has
        HashMap<String, Integer> countO = new HashMap<>();
        countO.put("COM", 0);
        objects.remove("COM");
        // The total number of direct and indirect orbits
        int part1 = 0;

        // Continue until every object has been found
        while (!objects.isEmpty()) {
            // Loop through all remaining objects
            for (int i = objects.size() - 1; i >= 0; --i) {
                // If a count of orbits has been identified for the orbited object
                if (countO.containsKey(orbits.get(objects.get(i)))) {
                    // Increase that number by one for the orbiting object
                    int numOrbits = countO.get(orbits.get(objects.get(i))) + 1;
                    // Part 1 finds the total number of orbits, both direct and indirect
                    part1 += numOrbits;
                    countO.put(objects.remove(i), numOrbits);
                }
            }
        }

        // Part 2 finds the orbital distance between YOU and SAN
        // Find the orbital path from COM to SAN
        ArrayList<String> san = new ArrayList<>();
        san.add("SAN");
        while (orbits.containsKey(san.get(0))) {
            san.add(0, orbits.get(san.get(0)));
        }
        // Find the orbital path from COM to YOU
        ArrayList<String> you = new ArrayList<>();
        you.add("YOU");
        while (orbits.containsKey(you.get(0))) {
            you.add(0, orbits.get(you.get(0)));
        }

        // Identify where the paths differ
        while (san.get(0).equals(you.get(0))) {
            san.remove(0);
            you.remove(0);
        }

        // Print the answer
        int part2 = san.size() + you.size() - 2;
        Library.print(part1, part2, NAME);
    }
}