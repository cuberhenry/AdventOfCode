import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 16: Flawed Frequency Transmission";

    public static void main(String[] args) {
        // Part 1 finds the first 8 digits after descrambling
        int[] list1 = Library.getDigitArray(args);

        // Part 2 finds the first 8 digits at the offset after descrambling
        // Take in the initial input
        String input = Library.getString(args);
        // Grab the offset
        int offset = Integer.parseInt(input.substring(0, 7));
        // The new input
        StringBuilder newInput = new StringBuilder();
        // Continue adding until the input is at least the amount left
        while (newInput.length() < 10000 * input.length() - offset) {
            newInput.append(input);
        }
        // Remove the unneeded front
        input = newInput.substring(newInput.length() - 10000 * input.length() + offset);

        // Turn the input into a list
        int[] list2 = new int[input.length()];
        for (int i = 0; i < list2.length; ++i) {
            list2[i] = input.charAt(i) - '0';
        }

        // Loop through all 100 phases
        for (int i = 0; i < 100; ++i) {
            // Create a new list
            int[] newList1 = new int[list1.length];
            int[] newList2 = new int[list2.length];

            // Loop through every number
            for (int j = 0; j < list1.length; ++j) {
                // The current pointer, starting from the current number (skipping the first zero)
                int pointer = j;
                while (pointer < list1.length) {
                    // Add all the 1s
                    for (int k = 0; k <= j && pointer < list1.length; ++k, ++pointer) {
                        newList1[j] += list1[pointer];
                    }
                    // Skip 0s
                    pointer += j + 1;
                    // Add all the -1s
                    for (int k = 0; k <= j && pointer < list1.length; ++k, ++pointer) {
                        newList1[j] -= list1[pointer];
                    }
                    // Skip 0s
                    pointer += j + 1;
                }
                // Modulo 10
                newList1[j] = Math.abs(newList1[j]) % 10;
            }

            // Part 2 assumes that the offset is more than half of the length
            // (which it has to be in order to complete it in a reasonable amount
            // of memory and time)
            // The current sum
            int sum = 0;
            // Proceed backwards, adding all of the following numbers as the current one
            for (int j = list2.length - 1; j >= 0; --j) {
                sum += list2[j];
                newList2[j] = sum % 10;
            }

            // Update the list
            list1 = newList1;
            list2 = newList2;
        }

        // The answer to the problem
        StringBuilder part1 = new StringBuilder();
        StringBuilder part2 = new StringBuilder();

        // Get the first 8 digits
        for (int i = 0; i < 8; ++i) {
            part1.append(list1[i]);
            part2.append(list2[i]);
        }

        // Print the answer
        Library.print(part1.toString(), part2.toString(), NAME);
    }
}