import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 14: Docking Data";

    public static void main(String[] args) {
        // Take in the input
        String[][] program = Library.getStringMatrix(args, "]? = ");
        // The two parts to the mask
        long andMask = 0;
        long orMask = 0;
        // The memory being written to
        HashMap<Long, Long> memory1 = new HashMap<>();
        HashMap<Long, Long> memory2 = new HashMap<>();

        // Loop through every input
        for (String[] line : program) {
            // Update the mask
            if (line[0].equals("mask")) {
                andMask = Long.parseLong(line[1].replaceAll("X", "1"), 2);
                orMask = Long.parseLong(line[1].replaceAll("X", "0"), 2);
            } else {
                // The address being written to
                long address = Long.parseLong(line[0].substring(4));
                // The value being written
                long value = Long.parseLong(line[1]);

                // Part 1 masks the value by forcing 1s and 0s and leaving Xs
                // Force the 0s
                long maskValue = value & andMask;
                // Force the 1s
                maskValue |= orMask;
                // Store the memory
                memory1.put(address, maskValue);

                // Part 2 masks the address by forcing 1s and fluctuating Xs
                // Force the 1s
                address |= orMask;
                // The addresses being written to
                ArrayList<Long> addresses = new ArrayList<>();
                // The default address will be written to
                addresses.add(address);
                // Copy the masks
                long andCopy = andMask;
                long orCopy = orMask;
                // The power of 2 being compared
                long power = 1;

                // Continue until the masks don't differ
                while (andCopy != orCopy) {
                    // If they differ
                    if (andCopy % 2 != orCopy % 2) {
                        // Duplicate each address, fluctuating the current bit
                        for (int i = addresses.size() - 1; i >= 0; --i) {
                            addresses.add(addresses.get(i) ^ power);
                        }
                    }
                    // Proceed to the next bit
                    power <<= 1;
                    andCopy >>= 1;
                    orCopy >>= 1;
                }

                // Write to all memory addresses
                for (long add : addresses) {
                    memory2.put(add, value);
                }
            }
        }

        // The sum of all numbers in memory
        long part1 = 0;
        long part2 = 0;
        // Loop through every address that stores a value
        for (long address : memory1.keySet()) {
            part1 += memory1.get(address);
        }
        for (long address : memory2.keySet()) {
            part2 += memory2.get(address);
        }

        // Print the answer
        Library.print(part1, part2, name);
    }
}