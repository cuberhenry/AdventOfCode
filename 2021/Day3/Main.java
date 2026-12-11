import java.util.ArrayList;

import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 3: Binary Diagnostic";

    public static void main(String[] args) {
        // Take in the input
        int[][] report = Library.getDigitMatrix(args);

        // The values to be found
        int gamma = 0;
        int epsilon = 0;

        // Structure for narrowing down ogr and csr
        ArrayList<int[]> ogr = new ArrayList<>();

        // Count ones for each position
        int[] ones = new int[report[0].length];
        for (int[] num : report) {
            ogr.add(num);
            for (int i = 0; i < num.length; ++i) {
                ones[i] += num[i];
            }
        }

        // Copy for csr
        ArrayList<int[]> csr = new ArrayList<>(ogr);

        // Loop through each digit
        for (int i = 0; i < ones.length; ++i) {
            // Determine gamma and epsilon
            gamma <<= 1;
            epsilon <<= 1;
            if (ones[i] > report.length / 2) {
                ++gamma;
            } else {
                ++epsilon;
            }

            final int index = i;

            int ogrOnes = 0;
            for (int[] num : ogr) {
                ogrOnes += num[i];
            }
            if (ogrOnes > ogr.size()) {
                ogr.removeIf(num -> num[index] == 0);
            } else {
                ogr.removeIf(num -> num[index] == 1);
            }

            int csrOnes = 0;
            for (int[] num : csr) {
                csrOnes += num[i];
            }
            if (csrOnes > csr.size()) {
                csr.removeIf(num -> num[index] == 1);
            } else {
                csr.removeIf(num -> num[index] == 0);
            }
        }

        // Calculate the answers
        // Part 1 finds the power consumption by multiplying the gamma rate by the epsilon rate
        int part1 = gamma * epsilon;
        // Part 2 finds the life support rating by multiplying the oxygen generator rating by the
        // CO2 scrubber rating
        int part2 = Library.concatenateInt(ogr.getFirst(), 2)
                * Library.concatenateInt(csr.getFirst(), 2);

        // Print the answer
        Library.print(part1, part2, name);
    }
}