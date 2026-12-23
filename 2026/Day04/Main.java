import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 4: Perilous Pier";

    public static void main(String[] args) {
        String input = Library.getString(args);
        // Part 1 finds the minimum instructions for all barcodes
        String[] barcodes = input.split("\n");
        // Part 2 finds the minimum instructions for one huge barcode
        String barcode = input.replace("\n", "");

        // The answer to the problem
        int part1 = 0;
        int part2 = 0;

        // Loop through each barcode
        for (String line : barcodes) {
            // Whether the current instruction length is valid
            boolean valid = false;
            // Loop through every instruction length
            for (int i = 1; i < line.length(); ++i) {
                valid = true;
                // What each color in the instruction has to be so far
                char[] set = new char[i];
                // Loop through each color in the barcode
                for (int j = 0; j < line.length(); ++j) {
                    // If the new color is known
                    if (line.charAt(j) != '?') {
                        // If any color matches the pattern, set it to this color
                        if (set[j % set.length] == 0) {
                            set[j % set.length] = line.charAt(j);
                        } else if (set[j % set.length] != line.charAt(j)) {
                            // The colors mismatch; invalid instruction length
                            valid = false;
                            break;
                        }
                    }
                }
                // A valid pattern was found of size i
                if (valid) {
                    part1 += i;
                    break;
                }
            }
            // No valid pattern was found, which leaves the full barcode
            if (!valid) {
                part1 += line.length();
            }
        }

        // Loop through every instruction length
        for (part2 = 1; part2 < barcode.length(); ++part2) {
            // What each color in the instruction has to be so far
            char[] set = new char[part2];
            boolean valid = true;
            // Loop through each color in the barcode
            for (int i = 0; i < barcode.length(); ++i) {
                // If the new color is known
                if (barcode.charAt(i) != '?') {
                    // If any color matches the pattern, set it to this color
                    if (set[i % set.length] == 0) {
                        set[i % set.length] = barcode.charAt(i);
                    } else if (set[i % set.length] != barcode.charAt(i)) {
                        // The colors mismatch; invalid instruction length
                        valid = false;
                        break;
                    }
                }
            }
            // A valid pattern was found
            if (valid) {
                break;
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}