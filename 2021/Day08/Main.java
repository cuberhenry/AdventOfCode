import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 8: Seven Segment Search";

    public static void main(String[] args) {
        // Take in the input
        String[][][] input = Library.getStringTensor(args, " \\| ");
        // The answer to the problem
        int part1 = 0;
        int part2 = 0;

        // Loop through every set of displays
        for (String[][] display : input) {
            // This set's total
            int subtotal = 0;
            // Loop through each displayed digit
            for (String digit : display[1]) {
                // Part 1 finds the number of 1s, 4s, 7s, and 8s
                // If the length matches one of those numbers, add one
                if ("2347".contains("" + digit.length())) {
                    ++part1;
                }

                // Part 2 finds the sum of all displays
                // Shift left
                subtotal *= 10;

                if (digit.length() == 2) {
                    // Digit is 1
                    ++subtotal;
                } else if (digit.length() == 3) {
                    // Digit is 7
                    subtotal += 7;
                } else if (digit.length() == 4) {
                    // Digit is 4
                    subtotal += 4;
                } else if (digit.length() == 7) {
                    // Digit is 8
                    subtotal += 8;
                } else if (digit.length() == 5) {
                    // Collect the 1 and 4 from the left side
                    String one = "";
                    String four = "";
                    for (String dig : display[0]) {
                        if (dig.length() == 2) {
                            one = dig;
                        } else if (dig.length() == 4) {
                            four = dig;
                        }
                    }
                    // If it contains both segments from 1, it must be 3
                    if (digit.indexOf(one.charAt(0)) != -1
                            && digit.indexOf(one.charAt(1)) != -1) {
                        subtotal += 3;
                    } else {
                        // Count the number of matches against 4
                        int count = 0;
                        for (int i = 0; i < 4; ++i) {
                            if (digit.contains("" + four.charAt(i))) {
                                ++count;
                            }
                        }
                        // If it matches 2, it must be 2, otherwise 5
                        if (count == 2) {
                            subtotal += 2;
                        } else {
                            subtotal += 5;
                        }
                    }
                } else {
                    // Collect the segments from 4 and 7
                    StringBuilder fourSeven = new StringBuilder();
                    for (String dig : display[0]) {
                        if (dig.length() == 3 || dig.length() == 4) {
                            fourSeven.append(dig);
                            if (fourSeven.length() == 7) {
                                break;
                            }
                        }
                    }
                    // Count the number of matches against both
                    int count = 0;
                    for (int i = 0; i < 7; ++i) {
                        if (digit.contains("" + fourSeven.charAt(i))) {
                            ++count;
                        }
                    }
                    // If it matches all 7, it must be 9
                    // If it matches 5, it must be 6
                    // 6 matches means 0, but that can be ignored
                    if (count == 7) {
                        subtotal += 9;
                    } else if (count == 5) {
                        subtotal += 6;
                    }
                }
            }

            // Add the subtotal
            part2 += subtotal;
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}