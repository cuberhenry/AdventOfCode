import java.util.ArrayList;
import java.util.Arrays;

import com.aoc.mylibrary.IntCode;
import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 17: Set and Forget";
    public static void main(String args[]) {
        // Take in the program
        IntCode program = Library.getIntCode(args);
        program.updateProgram(0,2);

        ////////////////////////////////////////////////////////
        /// Step 1: Get the scan
        ////////////////////////////////////////////////////////
        // Get the initial map
        ArrayList<Long> output = program.run();

        StringBuilder scan = new StringBuilder();

        // The index of the robot in the output string
        int index = 0;
        int dir = 0;
        // Loop through every output value
        for (long out : output){
            char c = (char)out;
            if ("^>v<".contains(""+c)){
                index = scan.length();
                dir = "^>v<".indexOf(c);
            }else if (c == '\n'){
                if (scan.lastIndexOf("\n") == scan.length()-1){
                    break;
                }
            }
            scan.append(c);
        }

        // Save the scan
        char[][] grid = Library.getCharMatrix(scan.toString().trim());

        // The initial position and orientation of the robot
        int y = index / (grid[0].length + 1);
        int x = index % (grid[0].length + 1);

        // Part 1 finds the alignment parameters
        int part1 = 0;
        // Loop through every inner tile in the scan
        for (int j=1; j<grid.length-1; ++j){
            for (int k=1; k<grid[j].length-1; ++k){
                // If it is and is surrounded by scaffolding
                if (grid[j][k] == '#' &&
                    grid[j-1][k] == '#' &&
                    grid[j+1][k] == '#' &&
                    grid[j][k-1] == '#' &&
                    grid[j][k+1] == '#')
                {
                        // Add the parameter
                        part1 += j * k;
                }
            }
        }

        ////////////////////////////////////////////////////////
        /// Step 2: Find the whole path
        ////////////////////////////////////////////////////////
        // Part 2 finds the amount of dust collected by the robot
        // Each individual move by the robot
        StringBuilder instructions = new StringBuilder();
        // Continue until the end of the scaffolding is found
        while (true){
            // The coordinates of the robot after one move
            int newX = x;
            int newY = y;
            switch(dir){
                case 0 -> {--newY;}
                case 1 -> {++newX;}
                case 2 -> {++newY;}
                case 3 -> {--newX;}
            }
            // If it would move onto scaffolding
            if (newX >= 0 && newY >= 0 && newX < grid[0].length && newY < grid.length && grid[newY][newX] == '#'){
                // While it would move onto scaffolding
                while (newX >= 0 && newY >= 0 && newX < grid[0].length && newY < grid.length && grid[newY][newX] == '#'){
                    switch(dir){
                        case 0 -> {--newY;}
                        case 1 -> {++newX;}
                        case 2 -> {++newY;}
                        case 3 -> {--newX;}
                    }
                    // Indicate one move forward
                    instructions.append("F");
                }
                // Save the new x or y value
                switch(dir){
                    case 0 -> {y = newY + 1;}
                    case 1 -> {x = newX - 1;}
                    case 2 -> {y = newY - 1;}
                    case 3 -> {x = newX + 1;}
                }
            // Otherwise, look for a turn
            }else if (y > 0 && grid[y-1][x] == '#' && dir != 2){
                instructions.append(dir == 1 ? "L" : "R");
                dir = 0;
            }else if (x < grid[0].length-1 && grid[y][x+1] == '#' && dir != 3){
                instructions.append(dir == 2 ? "L" : "R");
                dir = 1;
            }else if (y < grid.length-1 && grid[y+1][x] == '#' && dir != 0){
                instructions.append(dir == 3 ? "L" : "R");
                dir = 2;
            }else if (x > 0 && grid[y][x-1] == '#' && dir != 1){
                instructions.append(dir == 0 ? "L" : "R");
                dir = 3;
            }else{
                // Otherwise, the end has been found
                break;
            }
        }

        ////////////////////////////////////////////////////////
        /// Step 3: Split into functions
        ////////////////////////////////////////////////////////
        // The three movement functions
        String functionA = "";
        String functionB = "";
        String functionC = "";
        // The main movement routine
        String order = "";

        // Whether a valid movement routine has been found
        boolean found = false;
        // Loop through each instruction
        for (int i=0; i<instructions.length() && !found; ++i){
            // Add the instruction to function A
            functionA += instructions.charAt(i);
            functionB = "";
            int jStart = i+1;
            // Skip any repeats of function A
            while (jStart<instructions.length() && instructions.indexOf(functionA,jStart) == jStart){
                jStart += functionA.length();
            }
            int bSize = 0;
            int bFs = 0;
            // Loop through every following instruction
            for (int j=jStart; j<instructions.length() && !found; ++j){
                // Calculate the size of the function
                if (instructions.charAt(j) == 'F'){
                    if (bFs == 0){
                        if (bSize > 0){
                            ++bSize;
                        }
                        ++bSize;
                    }
                    ++bFs;
                    if (bFs == 10){
                        ++bSize;
                    }
                }else{
                    if (bFs != 0){
                        ++bSize;
                    }
                    ++bSize;
                    bFs = 0;
                }
                // If the function is more than 20 characters, it's invalid
                if (bSize > 20){
                    break;
                }
                // Add the instruction to function B
                functionB += instructions.charAt(j);
                functionC = "";
                int kStart = j+1;
                // Skip any repeats of functions A or B
                while (kStart<instructions.length()){
                    if (instructions.indexOf(functionA,kStart) == kStart){
                        kStart += functionA.length();
                    }else if (instructions.indexOf(functionB,kStart) == kStart){
                        kStart += functionB.length();
                    }else{
                        break;
                    }
                }
                int cSize = 0;
                int cFs = 0;
                // Loop through every following instruction
                for (int k=kStart; k<instructions.length() && !found; ++k){
                    // Calculate the size of the function
                    if (instructions.charAt(k) == 'F'){
                        if (cFs == 0){
                            if (cSize > 0){
                                ++cSize;
                            }
                            ++cSize;
                        }
                        ++cFs;
                        if (cFs == 10){
                            ++cSize;
                        }
                    }else{
                        if (cFs != 0){
                            ++cSize;
                        }
                        ++cSize;
                        cFs = 0;
                    }
                    // If the function is more than 20 characters, it's invalid
                    if (cSize > 20){
                        break;
                    }
                    // Add the instruction to function C
                    functionC += instructions.charAt(k);

                    // Assume validity
                    found = true;
                    order = "";

                    // Loop through every instruction
                    for (int l=0; l<instructions.length();){
                        // If the function is too long, break
                        if (order.length() == 10){
                            found = false;
                            break;
                        }
                        // Check if it matches a function, and if it does, skip ahead
                        if (instructions.indexOf(functionA,l) == l){
                            l += functionA.length();
                            order += "A";
                        }else if (instructions.indexOf(functionB,l) == l){
                            l += functionB.length();
                            order += "B";
                        }else if (instructions.indexOf(functionC,l) == l){
                            l += functionC.length();
                            order += "C";
                        }else{
                            // No function matched, impossible to perform necessary actions
                            found = false;
                            break;
                        }
                    }
                }
            }
        }

        ////////////////////////////////////////////////////////
        /// Step 4: Instruct the robot
        ////////////////////////////////////////////////////////
        // Add the main function
        program.addInput(order.charAt(0));
        for (int i=1; i<order.length(); ++i){
            program.addInput(',');
            program.addInput(order.charAt(i));
        }
        program.addInput(10);

        // Translate each function into ASCII input
        String[] functions = {functionA,functionB,functionC};
        for (int i=0; i<3; ++i){
            int pointer = 0;
            while (pointer < functions[i].length()){
                // Don't send Fs, translate into the number of Fs
                if (functions[i].charAt(pointer) == 'F'){
                    int num = 0;
                    while (pointer < functions[i].length() && functions[i].charAt(pointer) == 'F'){
                        ++num;
                        ++pointer;
                    }
                    String str = Integer.toString(num);
                    for (int j=0; j<str.length(); ++j){
                        program.addInput(str.charAt(j));
                    }
                }else{
                    // Send the turn letter
                    program.addInput(functions[i].charAt(pointer));
                    ++pointer;
                }
                if (pointer < functions[i].length()){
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
        Library.print(part1,part2,name);
    }
}