import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.IntCode;
import com.aoc.mylibrary.Library;
import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    final private static String name = "Day 11: Space Police";
    public static void main(String args[]) {
        // Get the input
        String input = Library.getString(args);

        // The list of white panels
        HashMap<ArrayState,Boolean> painted = new HashMap<>();
        // Part 1 finds the number of squares painted starting on black
        paint(painted,input);
        int part1 = painted.size();

        // Part 2 finds the message painted starting on white
        painted.clear();
        painted.put(new ArrayState(new int[] {0,0}),true);
        paint(painted,input);

        // Find the bounds of the white paint
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;
        for (ArrayState panel : painted.keySet()){
            if (painted.get(panel)){
                int x = panel.getArray()[0];
                int y = panel.getArray()[1];
                // Save the new boundaries
                minX = Math.min(minX,x);
                maxX = Math.max(maxX,x);
                minY = Math.min(minY,y);
                maxY = Math.max(maxY,y);
            }
        }

        // Convert the painted panels into a grid
        boolean[][] grid = new boolean[maxY-minY+1][maxX-minX+1];
        for (int i=maxY; i>=minY; --i){
            for (int j=minX; j<=maxX; ++j){
                ArrayState pos = new ArrayState(new int[] {j,i});
                grid[grid.length-i+minY-1][j-minX] = painted.getOrDefault(pos,false);
            }
        }
        // Read the message
        String part2 = Library.read(grid);

        // Print the answer
        Library.print(part1,part2,name);
    }

    private static void paint(HashMap<ArrayState,Boolean> painted, String instructions){
        // Create the program
        IntCode program = new IntCode(instructions);

        // The coordinates of the robot
        int x = 0;
        int y = 0;
        int dir = 0;

        // Continue until the program finishes
        while (!program.isFinished()){
            ArrayState pos = new ArrayState(new int[] {x,y});
            // Give the robot whether it's on white or black
            program.addInput(painted.getOrDefault(pos,false) ? 1 : 0);
            // Get the output
            ArrayList<Long> output = program.run();
            // Add whether the spot is painted white or black
            painted.put(pos,output.getFirst() == 1);
            // Move the droid in the given direction
            dir = (int)(dir + 2 * output.getLast() + 3) % 4;
            switch(dir){
                case 0 -> {++y;}
                case 1 -> {++x;}
                case 2 -> {--y;}
                case 3 -> {--x;}
            }
        }
    }
}