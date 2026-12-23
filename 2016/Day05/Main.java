import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 5: How About a Nice Game of Chess?";

    public static void main(String[] args) {
        // Take in the input
        String doorID = Library.getString(args);
        // The password
        StringBuilder builder = new StringBuilder();
        char[] second = new char[8];
        int filled = 0;

        // Until the password has been discovered
        for (int index = 0; filled < 8; ++index) {
            String hash = Library.md5(doorID + index);

            // If there are 5 leading zeroes
            if (hash.length() < 28) {
                // Add leading zeroes up to where relevant
                hash = Library.pad(hash, '0', 27, true);

                // Part 1 fills the found characters in order
                if (builder.length() < 8) {
                    // Add the character to the password
                    builder.append(hash.charAt(0));
                }

                // Part 2 fills the characters based on the index character in the hash
                if (filled < 8) {
                    // The index in the password
                    int first = hash.charAt(0) - '0';
                    // If the index is within the password's range and is not yet found
                    if (first >= 0 && first < 8 && second[first] == 0) {
                        // Add the character to the password
                        second[first] = hash.charAt(1);
                        ++filled;
                    }
                }
            }
        }

        String part1 = builder.toString();
        String part2 = String.valueOf(second);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}