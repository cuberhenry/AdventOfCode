import java.util.ArrayList;
import java.util.Scanner;

import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 16: Ticket Translation";

    public static void main(String[] args) {
        Scanner sc = Library.getScanner(args);
        // The names of the fields and their respective ranges
        ArrayList<String> fields = new ArrayList<>();
        ArrayList<int[]> ranges = new ArrayList<>();
        // The possible field for each outer index
        ArrayList<ArrayList<String>> possibilities = new ArrayList<>();
        String line = sc.nextLine();

        // Take in all the fields
        while (!line.equals("")) {
            // Get the ranges
            String[] split = line.substring(line.indexOf(':') + 2).split(" or |\\-");
            ranges.add(new int[] { Integer.parseInt(split[0]), Integer.parseInt(split[1]) });
            ranges.add(new int[] { Integer.parseInt(split[2]), Integer.parseInt(split[3]) });

            // Part 1 finds the number of invalid tickets
            // Part 2 finds which field represents which index
            // Get and add the field's name
            String field = line.substring(0, line.indexOf(':'));
            fields.add(field);

            // Add the new field name as a possibility to every index
            if (possibilities.size() == 0) {
                possibilities.add(new ArrayList<>());
                possibilities.get(0).add(field);
            } else {
                for (int i = 0; i < possibilities.size(); ++i) {
                    possibilities.get(i).add(field);
                }
                possibilities.add(new ArrayList<>(possibilities.get(0)));
            }

            line = sc.nextLine();
        }

        // Skip extra lines, but save your ticket
        sc.nextLine();
        String[] ticket = sc.nextLine().split(",");
        sc.nextLine();
        sc.nextLine();

        // The total sum of invalid values
        int part1 = 0;
        // Take in each other ticket
        while (sc.hasNext()) {
            // Take in its values
            String[] split = sc.nextLine().split(",");
            int[] values = new int[split.length];
            for (int i = 0; i < values.length; ++i) {
                values[i] = Integer.parseInt(split[i]);
            }

            // Whether the ticket is valid
            boolean valid = true;
            // Loop through every value
            for (int num : values) {
                // Whether the value falls into a range
                boolean found = false;
                // Loop through every range
                for (int[] range : ranges) {
                    // If it falls in the range
                    if (num <= range[1] && num >= range[0]) {
                        found = true;
                        break;
                    }
                }
                // If it didn't fall into any ranges
                if (!found) {
                    part1 += num;
                    valid = false;
                }
            }

            // If the ticket is valid, use it to identify the fields
            if (valid) {
                // Loop through every present value
                for (int i = 0; i < values.length; ++i) {
                    // Loop through every field
                    for (int j = 0; j < fields.size(); ++j) {
                        // If the value doesn't fall within either range
                        if ((values[i] < ranges.get(j * 2)[0] || values[i] > ranges.get(j * 2)[1])
                                && (values[i] < ranges.get(j * 2 + 1)[0]
                                        || values[i] > ranges.get(j * 2 + 1)[1])) {
                            // This value's index cannot represent this field
                            possibilities.get(i).remove(fields.get(j));
                        }
                    }
                }
            }
        }

        // The index for each field
        String[] fieldNames = new String[fields.size()];
        // Loop through every index
        for (int i = 0; i < possibilities.size(); ++i) {
            // If there is only one possibility
            if (possibilities.get(i).size() == 1) {
                fieldNames[i] = possibilities.get(i).get(0);
                // No other index can be this field
                for (int j = 0; j < possibilities.size(); ++j) {
                    possibilities.get(j).remove(fieldNames[i]);
                }
                // Start the search over
                i = -1;
            }
        }

        // The product of all fields on your ticket starting with "departure"
        long part2 = 1;
        // Loop through every field
        for (int i = 0; i < fieldNames.length; ++i) {
            // Save the value
            if (fieldNames[i].startsWith("departure")) {
                part2 *= Integer.parseInt(ticket[i]);
            }
        }

        // Print the answer
        Library.print(part1, part2, name);
    }
}