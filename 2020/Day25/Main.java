import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 25: Combo Breaker";

    public static void main(String[] args) {
        // Take in the input
        long[] input = Library.getLongArray(args);

        // Get the two public keys
        long cardPublicKey = input[0];
        long doorPublicKey = input[1];
        // Subject is always 7
        long subject = 7;
        // The first transform
        long part1 = 1;
        // The number of loops required
        long cardLoop = 0;
        // Get the number of loops to create the card's public key
        while (part1 != cardPublicKey) {
            part1 = part1 * subject % 20201227;
            ++cardLoop;
        }

        // Use that to get the encryption key
        part1 = 1;
        for (long i = 0; i < cardLoop; ++i) {
            part1 = part1 * doorPublicKey % 20201227;
        }

        // Part 2 doesn't require code
        String part2 = "Pay The Deposit";

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}