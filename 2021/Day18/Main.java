import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 18: Snailfish";

    // An abstraction of a snailfish number
    private static class SnailfishNumber {
        // Whether the number represents an integer
        private boolean isInt;
        // The value of the number, if an integer
        private int value;
        // The two sub-numbers, if not an integer
        private SnailfishNumber left;
        private SnailfishNumber right;
        // The parent snailfish number
        private SnailfishNumber parent;

        // Default constructor for parsing child numbers
        public SnailfishNumber() {}

        // String constructor for outermost numbers
        public SnailfishNumber(String s) {
            parse(s, 0);
        }

        // Left and right constructor for adding
        public SnailfishNumber(SnailfishNumber l, SnailfishNumber r) {
            left = l;
            right = r;
            left.parent = this;
            right.parent = this;
            explode(0);
            while (split(0)) {
                explode(0);
            }
        }

        // Value constructor for splitting
        public SnailfishNumber(int v, SnailfishNumber p) {
            isInt = true;
            value = v;
            parent = p;
        }

        // Parse the snailfish number, returning the pointer afterwards
        public int parse(String s, int pointer) {
            if (s.charAt(pointer) == '[') {
                isInt = false;
                left = new SnailfishNumber();
                right = new SnailfishNumber();
                ++pointer;
                pointer = left.parse(s, pointer);
                left.parent = this;
                ++pointer;
                pointer = right.parse(s, pointer);
                right.parent = this;
            } else {
                isInt = true;
                value = s.charAt(pointer) - '0';
            }
            return pointer + 1;
        }

        // Add two snailfish numbers
        public SnailfishNumber add(SnailfishNumber other) {
            // Combine them into one bigger number
            return new SnailfishNumber(this, other);
        }

        // Check for and perform an explosion
        public SnailfishNumber[] explode(int depth) {
            // Explosions only happen to pairs
            if (!isInt) {
                // Depth of 4 means explosion
                if (depth == 4) {
                    // Pass the children out
                    SnailfishNumber[] children = { left, right };
                    // Set to an int of 0
                    isInt = true;
                    left = null;
                    right = null;
                    value = 0;
                    return children;
                } else {
                    // Check for an explosion on the left
                    SnailfishNumber[] children = left.explode(depth + 1);
                    // If an explosion happened
                    if (children.length != 0) {
                        // Add the left snailfish number
                        parent.addLeft(children[0], this);
                        // Add the right snailfish number
                        right.addRight(children[1]);
                    }
                    // Check for an explosion on the right
                    children = right.explode(depth + 1);
                    if (children.length != 0) {
                        left.addLeft(children[0]);
                        parent.addRight(children[1], this);
                    }
                }
            }
            // Didn't explode
            return new SnailfishNumber[0];
        }

        // Bring the left value up until there's a left child
        public void addLeft(SnailfishNumber num, SnailfishNumber from) {
            // If there's a left child
            if (from == right) {
                // Pass it there
                left.addLeft(num);
            } else if (parent != null) {
                // Otherwise, pass it up
                parent.addLeft(num, this);
            }
        }

        // Add the value to the next left literal
        public void addLeft(SnailfishNumber num) {
            // If it's an integer
            if (isInt) {
                // Add the values
                value += num.value;
            } else {
                // Otherwise, pass it down
                right.addLeft(num);
            }
        }

        // Bring the right value up until there's a right child
        public void addRight(SnailfishNumber num, SnailfishNumber from) {
            // If there's a right child
            if (from == left) {
                // Pass it there
                right.addRight(num);
            } else if (parent != null) {
                // Otherwise, pass it up
                parent.addRight(num, this);
            }
        }

        // Add the value to the next right literal
        public void addRight(SnailfishNumber num) {
            // If it's an integer
            if (isInt) {
                // Add the values
                value += num.value;
            } else {
                // Otherwise, pass it down
                left.addRight(num);
            }
        }

        // Split values that are at least 10, returns whether it should explode
        public boolean split(int depth) {
            // If it's a number and it's at least 10
            if (isInt && value >= 10) {
                // Left is half rounded down
                left = new SnailfishNumber(value / 2, this);
                // Right is the rest
                right = new SnailfishNumber(value / 2 + value % 2, this);
                // Turn into a pair
                isInt = false;
                value = 0;
                // If there's now a pair at depth 4, it should explode
                if (depth == 4) {
                    return true;
                }
            }
            // If it's a pair
            if (!isInt) {
                // Check children for splits
                return left.split(depth + 1) || right.split(depth + 1);
            }
            // No explosion imminent
            return false;
        }

        // Calculate the magnitude
        public int magnitude() {
            // Ints are just their value
            if (isInt) {
                return value;
            }
            // Pairs magnitude calculation
            return 3 * left.magnitude() + 2 * right.magnitude();
        }
    }

    public static void main(String[] args) {
        // Take in the input
        String[] input = Library.getStringArray(args);

        // The answers to the problem
        SnailfishNumber part1 = new SnailfishNumber(input[0]);
        int part2 = 0;

        // Loop through every subsequent number
        for (int i = 1; i < input.length; ++i) {
            // Part 1 finds the magnitude of the sum of all snailfish numbers
            part1 = part1.add(new SnailfishNumber(input[i]));

            // Part 2 finds the max sum magnitude of two numbers
            for (int j = 0; j < i; ++j) {
                // Check if either i + j or j + i is a new greatest magnitude
                part2 = Math.max(part2,
                        Math.max(
                                new SnailfishNumber(input[i]).add(new SnailfishNumber(input[j]))
                                        .magnitude(),
                                new SnailfishNumber(input[j]).add(new SnailfishNumber(input[i]))
                                        .magnitude()));
            }
        }

        // Print the answer
        Library.print(part1.magnitude(), part2, NAME);
    }
}