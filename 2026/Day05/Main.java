import java.util.HashSet;
import java.util.LinkedList;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 5: Rhythmic Factory";

    public static void main(String[] args) {
        // Take in the buttons
        String[] buttons = Library.getStringArray(args, " ");

        // The answer to the problem
        long part1 = 0;
        long part2 = 0;

        // All of the possible results
        HashSet<Integer> results = new HashSet<>();

        // Part 1 finds the sum of all results of 3 or fewer presses
        // Loop through each combination of three buttons, saving each result
        for (String iButton : buttons) {
            int iNum = push(0, iButton);
            results.add(iNum);
            for (String jButton : buttons) {
                int jNum = push(iNum, jButton);
                results.add(jNum);
                for (String kButton : buttons) {
                    int kNum = push(jNum, kButton);
                    results.add(kNum);
                }
            }
        }

        // Sum the results
        for (int result : results) {
            part1 += result;
        }

        // Part 2 finds the sum of all possible results
        LinkedList<Integer> queue = new LinkedList<>(results);
        // Loop through each existing result
        while (!queue.isEmpty()) {
            // Loop through each button
            for (int i = 0; i < buttons.length; ++i) {
                // If the button produces a new result, save and investigate
                int press = push(queue.peek(), buttons[i]);
                if (!results.contains(press)) {
                    results.add(press);
                    queue.add(press);
                }
            }
            queue.pop();
        }

        // Sum the results
        for (int result : results) {
            part2 += result;
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    // Given the current value, get the result of pushing the given button
    private static int push(int number, String button) {
        // Save the initial value
        int origNum = number;
        // Strip the extra brackets
        button = button.substring(1, button.length() - 1);
        if (button.equals("bksp")) {
            // Remove the last digit
            return number / 10;
        } else if (button.equals("oct")) {
            // Convert the decimal number to octal
            number = Integer.parseInt(Integer.toOctalString(number));
        } else if (button.contains("->")) {
            // Convert all left of the arrow to right of the arrow
            String[] split = button.split("->");
            return Integer.parseInt(Integer.toString(number).replaceAll(split[0], split[1]));
        } else if (button.charAt(0) == '/') {
            // Divide by the given number
            return number / Integer.parseInt(button.substring(1));
        } else if (button.charAt(0) == '*') {
            // Multiply by the given number
            number *= Integer.parseInt(button.substring(1));
        } else {
            // Append the given number
            number = number * 10 + Integer.parseInt(button);
        }

        // Ensure no result goes over four digits
        return number > 9999 ? origNum : number;
    }
}