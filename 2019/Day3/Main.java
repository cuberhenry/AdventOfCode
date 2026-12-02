import com.aoc.mylibrary.*;
import java.util.*;
import java.io.*;

public class Main {
    final private static String name = "Day 3: Crossed Wires";
    public static void main(String args[]) {
        String[][] wires = Library.getStringMatrix(args,",");
        
        // The path the wires take
        HashMap<String,Integer> wirePath1 = new HashMap<>();
        HashMap<String,Integer> wirePath2 = new HashMap<>();
        // The current values for the first wire
        int[] coords = new int[2];
        int dist = 0;

        // Loop through each input instruction
        for (String instruction : wires[0]){
            // Take in the number of steps to take in the given direction
            int steps = Integer.parseInt(.substring(1));
            // Loop through each step
            for (int j=0; j<steps; ++j){
                // Increase distance
                ++dist;
                // Take a step
                switch(instruction.charAt(0)){
                    case 'U' -> ++coords[1];
                    case 'R' -> ++coords[0];
                    case 'D' -> --coords[1];
                    case 'L' -> --coords[0];
                }
                // If unvisited, add the current distance
                ArrayState state = new ArrayState(coords);
                if (!wirePath1.containsKey(state)){
                    wirePath1.put(state,dist);
                }
            }
        }

        // The current values for the second wire
        coords = new int[2];
        dist = 0;

        // The minimum distance to the interesection
        int part1 = Integer.MAX_VALUE;
        int part2 = Integer.MAX_VALUE;

        // Loop through each input instruction
        for (String instruction : wires[1]){
            // Take in the number of steps to move in the given direction
            int steps = Integer.parseInt(instruction.substring(1));
            // Loop through each step
            for (int j=0; j<steps; ++j){
                // Increase distance
                ++dist;
                // Take a step
                switch(instruction.charAt(0)){
                    case 'U' -> ++coords[1];
                    case 'R' -> ++coords[0];
                    case 'D' -> --coords[1];
                    case 'L' -> --coords[0];
                }
                // If unvisited, add the current distance
                ArrayState state = new ArrayState(coords);
                if (!wirePath2.containsKey(state)){
                    wirePath2.put(state,dist);
                }

                // If this is a crossing between the wires
                if (wirePath1.containsKey(state)){
                    // Part 1 finds the minimum Manhattan distance to the intersection
                    part1 = Math.min(minDist,Math.abs(x) + Math.abs(y));

                    // Part 2 finds the minimum wire distance to the intersection
                    part2 = Math.min(minDist,wirePath1.get(state) + wirePath2.get(state));
                }
            }
        }

        // Print the answer
        Library.print(part1,part2,name);
    }
}