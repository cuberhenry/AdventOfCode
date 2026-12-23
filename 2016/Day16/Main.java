import java.util.HashMap;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 16: Dragon Checksum";

    // The starting list of characters
    private static char[] input;
    // A stored hash map of dragon numbers
    private static final HashMap<Integer, Boolean> dragon = new HashMap<>();

    public static void main(String[] args) {
        // Get the input
        input = Library.getCharArray(args);

        // Part 1 finds the checksum of the disk of length 272
        String part1 = dragonChecksum(272);
        // Part 1 finds the checksum of the disk of length 35,651,584
        String part2 = dragonChecksum(35651584);

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    // Finds the checksum with the given input and length
    private static String dragonChecksum(int size) {
        // The number of bits represented by a single checksum bit
        int groupSize = 1 << Integer.numberOfTrailingZeros(size);
        // The number of checksum bits
        int numGroups = size / groupSize;

        // The checksum
        StringBuilder checksum = new StringBuilder();
        // The size of one repeating chunk (start dragonNumber(i) start' dragonNumber(i+1))
        int chunkSize = input.length * 2 + 2;
        // Loop through each group
        for (int i = 0; i < numGroups; ++i) {
            // The checksum value
            boolean even = true;
            // The index within the group
            int index = 0;
            // Continue until the start of chunk is found
            while (index < groupSize && (i * groupSize + index) % chunkSize != 0) {
                // Include the result of this character
                even ^= dragon(i * groupSize + index);
                ++index;
            }
            // Calculate chunks until another chunk exits the group
            while (index + chunkSize <= groupSize) {
                // If the input is an odd length, even toggles
                even ^= input.length % 2 == 1;
                // Move to the first dragon number in the chunk
                index += input.length;
                // Calculate it
                even ^= dragonNumber((i * groupSize + index + 1) / (input.length + 1));
                // Move to the other dragon number
                index += chunkSize / 2;
                // Calculate it
                even ^= dragonNumber((i * groupSize + index + 1) / (input.length + 1));
                // Proceed to the next chunk
                ++index;
            }
            // Continue until the group is complete
            while (index < groupSize) {
                // Include the result of this character
                even ^= dragon(i * groupSize + index);
                ++index;
            }
            // Add the checksum value
            checksum.append(even ? '1' : '0');
        }
        return checksum.toString();
    }

    // Finds the value in the total dragon number at the given index
    private static boolean dragon(int index) {
        // Get the chunk size
        int chunkSize = input.length * 2 + 2;
        // The index within the chunk
        int mod = index % chunkSize;
        // It's within start
        if (mod < input.length) {
            return input[mod] == '1';
        }
        // It's within start'
        if (mod > input.length && mod < chunkSize - 1) {
            // Reverse and invert
            return input[chunkSize - 2 - mod] == '0';
        }
        // It's a dragon number
        return dragonNumber((index + 1) * 2 / chunkSize);
    }

    // Gets the value of the dragon number with the given 1-indexed index
    private static boolean dragonNumber(int dragonIndex) {
        // Dragon numbers at powers of two are always 0
        if (Integer.bitCount(dragonIndex) == 1) {
            return false;
        }
        // If we already have the answer
        if (dragon.containsKey(dragonIndex)) {
            return dragon.get(dragonIndex);
        }
        // The power of two just less than this
        int prevPow = 1 << 31 - Integer.numberOfLeadingZeros(dragonIndex);
        // The opposite of the dragon number flipped over prevPow
        boolean dragonNumber = !dragonNumber(prevPow - (dragonIndex - prevPow));
        dragon.put(dragonIndex, dragonNumber);
        // Return the opposite of the dragon number flipped over prevPow
        return dragonNumber;
    }
}