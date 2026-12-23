import java.util.List;

import com.aoc.mylibrary.IntCode;
import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.Pose;

public class Main {
    private static final String NAME = "Day 17: Set and Forget";

    public static void main(String[] args) {
        // Take in the program
        IntCode program = Library.getIntCode(args);
        program.updateProgram(0, 2);

        // ======================================================
        // Step 1: Get the scan
        // ======================================================
        // Get the initial map
        List<Long> output = program.run();

        StringBuilder scan = new StringBuilder();

        // The index of the robot in the output string
        int index = 0;
        char dir = 0;
        // Loop through every output value
        for (Long out : output) {
            char c = (char) out.longValue();
            if ("^>v<".contains("" + c)) {
                index = scan.length();
                dir = c;
            } else if (c == '\n' && scan.lastIndexOf("\n") == scan.length() - 1) {
                break;
            }

            scan.append(c);
        }

        // Save the scan
        char[][] grid = Library.toCharMatrix(scan.toString().trim());

        // The initial position and orientation of the robot
        Pose pose = new Pose(index % (grid[0].length + 1), index / (grid[0].length + 1));
        pose.turn(dir);

        // Part 1 finds the alignment parameters
        int part1 = 0;
        // Loop through every inner tile in the scan
        for (int j = 1; j < grid.length - 1; ++j) {
            for (int k = 1; k < grid[j].length - 1; ++k) {
                // If it is and is surrounded by scaffolding
                if (grid[j][k] == '#' &&
                        grid[j - 1][k] == '#' &&
                        grid[j + 1][k] == '#' &&
                        grid[j][k - 1] == '#' &&
                        grid[j][k + 1] == '#') {
                    // Add the parameter
                    part1 += j * k;
                }
            }
        }

        // ======================================================
        // Step 2: Find the whole path
        // ======================================================
        // Part 2 finds the amount of dust collected by the robot
        // Each individual move by the robot
        StringBuilder instructions = new StringBuilder();
        // Continue until the end of the scaffolding is found
        while (true) {
            // If it would move onto scaffolding
            int[] newPos = pose.peek().getArray();
            int newX = newPos[0];
            int newY = newPos[1];
            // As long as there's scaffolding ahead, keep moving forward
            while (newX >= 0 && newY >= 0 && newX < grid[0].length && newY < grid.length
                    && grid[newY][newX] == '#') {
                instructions.append('F');
                pose.move();
                newPos = pose.peek().getArray();
                newX = newPos[0];
                newY = newPos[1];
            }
            // Otherwise, look for a turn
            int[] leftPos = pose.peek(pose.dir().turnLeft()).getArray();
            int[] rightPos = pose.peek(pose.dir().turnRight()).getArray();
            if (grid[leftPos[1]][leftPos[0]] == '#') {
                instructions.append('L');
                pose.turnLeft();
            } else if (grid[rightPos[1]][rightPos[0]] == '#') {
                instructions.append('R');
                pose.turnRight();
            } else {
                // Nowhere to go, the end has been found
                break;
            }
        }

        // ======================================================
        // Step 3: Split into functions
        // ======================================================
        // The three movement functions
        StringBuilder functionA = new StringBuilder();
        StringBuilder functionB = new StringBuilder();
        StringBuilder functionC = new StringBuilder();
        // The main movement routine
        StringBuilder order = new StringBuilder();

        // Whether a valid movement routine has been found
        boolean found = false;
        // Loop through each instruction
        for (int i = 0; i < instructions.length() && !found; ++i) {
            // Add the instruction to function A
            functionA.append(instructions.charAt(i));
            functionB = new StringBuilder();
            int jStart = i + 1;
            // Skip any repeats of function A
            while (jStart < instructions.length()
                    && instructions.indexOf(functionA.toString(), jStart) == jStart) {
                jStart += functionA.length();
            }
            int bSize = 0;
            int bFs = 0;
            // Loop through every following instruction
            for (int j = jStart; j < instructions.length() && !found; ++j) {
                // Calculate the size of the function
                if (instructions.charAt(j) == 'F') {
                    if (bFs == 0) {
                        if (bSize > 0) {
                            ++bSize;
                        }
                        ++bSize;
                    }
                    ++bFs;
                    if (bFs == 10) {
                        ++bSize;
                    }
                } else {
                    if (bFs != 0) {
                        ++bSize;
                    }
                    ++bSize;
                    bFs = 0;
                }
                // If the function is more than 20 characters, it's invalid
                if (bSize > 20) {
                    break;
                }
                // Add the instruction to function B
                functionB.append(instructions.charAt(j));
                functionC = new StringBuilder();
                int kStart = j + 1;
                // Skip any repeats of functions A or B
                while (kStart < instructions.length()) {
                    if (instructions.indexOf(functionA.toString(), kStart) == kStart) {
                        kStart += functionA.length();
                    } else if (instructions.indexOf(functionB.toString(), kStart) == kStart) {
                        kStart += functionB.length();
                    } else {
                        break;
                    }
                }
                int cSize = 0;
                int cFs = 0;
                // Loop through every following instruction
                for (int k = kStart; k < instructions.length() && !found; ++k) {
                    // Calculate the size of the function
                    if (instructions.charAt(k) == 'F') {
                        if (cFs == 0) {
                            if (cSize > 0) {
                                ++cSize;
                            }
                            ++cSize;
                        }
                        ++cFs;
                        if (cFs == 10) {
                            ++cSize;
                        }
                    } else {
                        if (cFs != 0) {
                            ++cSize;
                        }
                        ++cSize;
                        cFs = 0;
                    }
                    // If the function is more than 20 characters, it's invalid
                    if (cSize > 20) {
                        break;
                    }
                    // Add the instruction to function C
                    functionC.append(instructions.charAt(k));

                    // Assume validity
                    found = true;
                    order = new StringBuilder();

                    // Loop through every instruction
                    int l = 0;
                    while (l < instructions.length() && found) {
                        // If the function is too long, break
                        if (order.length() == 10) {
                            found = false;
                            break;
                        }
                        // Check if it matches a function, and if it does, skip ahead
                        if (instructions.indexOf(functionA.toString(), l) == l) {
                            l += functionA.length();
                            order.append("A");
                        } else if (instructions.indexOf(functionB.toString(), l) == l) {
                            l += functionB.length();
                            order.append("B");
                        } else if (instructions.indexOf(functionC.toString(), l) == l) {
                            l += functionC.length();
                            order.append("C");
                        } else {
                            // No function matched, impossible to perform necessary actions
                            found = false;
                        }
                    }
                }
            }
        }

        // ======================================================
        // Step 4: Instruct the robot
        // ======================================================
        // Add the main function
        program.addInput(order.charAt(0));
        for (int i = 1; i < order.length(); ++i) {
            program.addInput(',');
            program.addInput(order.charAt(i));
        }
        program.addInput(10);

        // Translate each function into ASCII input
        String[] functions = { functionA.toString(), functionB.toString(), functionC.toString() };
        for (int i = 0; i < 3; ++i) {
            int pointer = 0;
            while (pointer < functions[i].length()) {
                // Don't send Fs, translate into the number of Fs
                if (functions[i].charAt(pointer) == 'F') {
                    int num = 0;
                    while (pointer < functions[i].length() && functions[i].charAt(pointer) == 'F') {
                        ++num;
                        ++pointer;
                    }
                    String str = Integer.toString(num);
                    for (int j = 0; j < str.length(); ++j) {
                        program.addInput(str.charAt(j));
                    }
                } else {
                    // Send the turn letter
                    program.addInput(functions[i].charAt(pointer));
                    ++pointer;
                }
                if (pointer < functions[i].length()) {
                    program.addInput(',');
                }
            }

            // Replace the last comma with a new line
            program.addInput(10);
        }

        // Don't read out the scan every time
        program.addInput('n');
        program.addInput(10);

        // Run the program
        long part2 = program.run().getLast();

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}