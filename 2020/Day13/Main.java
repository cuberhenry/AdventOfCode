import java.util.ArrayList;
import java.util.Scanner;

import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 13: Shuttle Search";

    public static void main(String[] args) {
        Scanner sc = Library.getScanner(args);
        // The earliest leave time
        int leaveTime = sc.nextInt();
        sc.nextLine();
        // Take in the buses
        String[] split = sc.nextLine().split(",");

        // Take in the bus numbers and indeces
        ArrayList<int[]> buses = new ArrayList<>();
        for (int i = 0; i < split.length; ++i) {
            if (!split[i].equals("x")) {
                buses.add(new int[] { Integer.parseInt(split[i]), i });
            }
        }

        // Part 1 finds the earliest you can board a bus
        int part1 = 0;
        // Loop through every time after leaveTime to find a bus
        for (int i = leaveTime; part1 == 0; ++i) {
            for (int[] bus : buses) {
                // If there's a bus leaving at that time
                if (i % bus[0] == 0) {
                    // Print the answer
                    part1 = (i - leaveTime) * bus[0];
                    break;
                }
            }
        }

        // Part 2 finds the earliest time that a bus leaves every minute
        // The product of the bus numbers so far
        long product = 1;
        // The timestamp
        long part2 = 1;
        // Loop through every bus
        for (int[] bus : buses) {
            // Keep searching until the buses leave sequentially
            while ((part2 + bus[1]) % bus[0] != 0) {
                part2 += product;
            }
            // Doing this ensures that the current buses will always leave sequentially
            product *= bus[0];
        }

        // Print the answer
        Library.print(part1, part2, name);
    }
}