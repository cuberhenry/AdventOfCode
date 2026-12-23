import java.math.BigInteger;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 22: Slam Shuffle";

    public static void main(String[] args) {
        String[][] shuffle = Library.getStringMatrix(args);

        // The answer to the problem
        long part1 = 0;
        long part2 = 0;

        // The first card in the deck
        long offset = 0;
        // The difference between each card and the next (positive with modulo)
        long increment = 1;

        // The number of cards in the deck
        long deckSize = 10007;

        // Part 1 finds the position of card 2019
        // Continue through each suffle instruction
        for (String[] line : shuffle) {
            if (line[1].equals("into")) {
                // Reverse the deck after the first card
                increment = deckSize - increment;
                // Move the top card to the bottom
                offset = (offset + increment) % deckSize;
            } else if (line[0].charAt(0) == 'c') {
                // Get the card at position c
                offset = (Integer.parseInt(line[1]) * increment + offset) % deckSize;
                // Make sure the offset is positive
                if (offset < 0) {
                    offset += deckSize;
                }
            } else {
                int num = Integer.parseInt(line[3]);
                // Multiply the two increments together
                increment = (new BigInteger("" + increment)
                        .multiply(new BigInteger("" + modInverse(num, deckSize)))
                        .mod(new BigInteger("" + deckSize))).longValue();
            }
        }

        // Loop through each position
        for (int i = 0; i < deckSize; ++i) {
            // If the card there is 2019
            if ((offset + increment * i) % deckSize == 2019) {
                // Print the answer
                part1 = i;
                break;
            }
        }

        // Part 2 finds the card at position 2020
        offset = 0;
        increment = 1;
        deckSize = 119315717514047L;
        // Shuffle many times
        long shuffles = 101741582076661L;

        // Continue through each suffle instruction
        for (String[] line : shuffle) {
            if (line[1].equals("into")) {
                // Reverse the deck after the first card
                increment = deckSize - increment;
                // Move the top card to the bottom
                offset = (offset + increment) % deckSize;
            } else if (line[0].charAt(0) == 'c') {
                // Get the card at position c
                offset = (Integer.parseInt(line[1]) * increment + offset) % deckSize;
                // Make sure the offset is positive
                if (offset < 0) {
                    offset += deckSize;
                }
            } else {
                int num = Integer.parseInt(line[3]);
                // Multiply the two increments together
                increment = (new BigInteger("" + increment)
                        .multiply(new BigInteger("" + modInverse(num, deckSize)))
                        .mod(new BigInteger("" + deckSize))).longValue();
            }
        }

        // Calculate the new offset and increment
        offset = geometricSum(offset, increment, shuffles, deckSize);
        increment = modExponent(increment, shuffles, deckSize);
        // Print the answer
        part2 = (offset + increment * 2020) % deckSize;

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    // A quick method to return the modular inverse assuming a and b are coprime
    private static long modInverse(long a, long b) {
        return a == 1 ? 1 : ((a - modInverse(b % a, a)) * b + 1) / a;
    }

    // A wrapper of BigInteger.modPow() for longs
    private static long modExponent(long base, long exponent, long mod) {
        BigInteger b = new BigInteger("" + base);
        BigInteger e = new BigInteger("" + exponent);
        BigInteger m = new BigInteger("" + mod);

        return b.modPow(e, m).longValue();
    }

    // Calculates a massive geometric sum
    private static long geometricSum(long coefficient, long base, long exponent, long mod) {
        // Turn the values into BigIntegers
        BigInteger c = new BigInteger("" + coefficient);
        BigInteger b = new BigInteger("" + base);
        BigInteger e = new BigInteger("" + exponent);
        BigInteger m = new BigInteger("" + mod);

        // Get the top and bottom
        BigInteger numerator = c.multiply(b.modPow(e, m).subtract(BigInteger.ONE)).mod(m);
        BigInteger denominator = b.subtract(BigInteger.ONE).mod(m).modInverse(m);

        // Return the result
        return numerator.multiply(denominator).mod(m).longValue();
    }
}