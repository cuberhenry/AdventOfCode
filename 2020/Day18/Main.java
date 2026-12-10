import java.util.Stack;

import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 18: Operation Order";

    public static void main(String[] args) {
        // Take in the input
        String[] input = Library.getStringArray(args);
        // The sum of each expression
        long part1 = 0;
        long part2 = 0;
        // Loop through every expression
        for (String problem : input) {
            // Part 1 performs addition and mulitiplication left to right
            // Used when entering or exiting parentheses
            Stack<Long> stack = new Stack<>();
            // The value of this expression
            long value = 0;
            // The operation to perform
            long op = 0;

            // Parse the input
            for (int i = 0; i < problem.length(); ++i) {
                // Perform an action based on the character
                switch (problem.charAt(i)) {
                    // Skip spaces
                    case ' ' -> {}
                    case '(' -> {
                        // Save pre-paren value and op
                        stack.push(value);
                        stack.push(op);

                        // Start from scratch inside parens
                        value = 0;
                        op = 0;
                    }
                    case ')' -> {
                        // Combine paren value with pre-paren value
                        if (stack.pop() == 0) {
                            value += stack.pop();
                        } else {
                            value *= stack.pop();
                        }
                    }
                    case '+' -> {
                        // Set the operator
                        op = 0;
                    }
                    case '*' -> {
                        // Set the operator
                        op = 1;
                    }
                    // Number
                    default -> {
                        // Add or multiply the new number
                        if (op == 0) {
                            value += problem.charAt(i) - '0';
                        } else {
                            value *= problem.charAt(i) - '0';
                        }
                    }
                }
            }
            // Resolve any queued multiplication
            while (!stack.empty()) {
                if (stack.pop() == 0) {
                    value += stack.pop();
                } else {
                    value *= stack.pop();
                }
            }

            // Add the result to the total
            part1 += value;

            // Part 2 performs addition first, then multiplication
            // Used when entering or exiting parentheses
            stack = new Stack<>();
            // The value of this expression
            value = 0;
            // The operation to perform
            op = 0;

            // Parse the input
            for (int i = 0; i < problem.length(); ++i) {
                // Perform an action based on the character
                switch (problem.charAt(i)) {
                    // Skip spaces
                    case ' ' -> {}
                    case '(' -> {
                        // Save pre-paren value and op
                        stack.push(value);
                        stack.push(op);

                        // Add a paren flag
                        stack.push(-1L);

                        // Start from scratch inside parens
                        value = 0;
                        op = 0;
                    }
                    case ')' -> {
                        // Perform all the queued multiplication
                        while (stack.pop() != -1) {
                            value *= stack.pop();
                        }

                        // Combine paren value with pre-paren value
                        if (stack.pop() == 0) {
                            value += stack.pop();
                        } else {
                            value *= stack.pop();
                        }
                    }
                    case '+' -> {
                        // Set the operator
                        op = 0;
                    }
                    case '*' -> {
                        // Make sure to do all addition first
                        stack.push(value);
                        stack.push(1L);
                        value = 0;
                        op = 0;
                    }
                    // Number
                    default -> {
                        // Add or multiply the new number
                        if (op == 0) {
                            value += problem.charAt(i) - '0';
                        } else {
                            value *= problem.charAt(i) - '0';
                        }
                    }
                }
            }
            // Resolve any queued multiplication
            while (!stack.empty()) {
                if (stack.pop() == 0) {
                    value += stack.pop();
                } else {
                    value *= stack.pop();
                }
            }

            // Add the result to the total
            part2 += value;
        }

        // Print the answer
        Library.print(part1, part2, name);
    }
}