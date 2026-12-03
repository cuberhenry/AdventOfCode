import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.IntCode;
import com.aoc.mylibrary.Library;
import java.util.HashMap;
import java.util.Stack;

public class Main {
    final private static String name = "Day 15: Oxygen System";
    public static void main(String args[]) {
        // Create the program
        IntCode program = Library.getIntCode(args);

        // The map of grid pieces found so far
        HashMap<ArrayState,Character> map = new HashMap<>();
        // The coordinates of the droid
        int x = 0;
        int y = 0;
        // Starts on an open spot
        map.put(new ArrayState(new int[2]),'.');

        // All of the moves performed from the starting spot
        Stack<Integer> moves = new Stack<>();

        // The coordinates of the oxygen tank
        int oxygenX = 0;
        int oxygenY = 0;

        // Continue until every unknown spot has been identified
        while (true){
            // The direction in which to look
            int dir;
            if (!map.containsKey(new ArrayState(new int[] {x,y+1}))){
                // Look north
                dir = 1;
            }else if (!map.containsKey(new ArrayState(new int[] {x,y-1}))){
                // Look south
                dir = 2;
            }else if (!map.containsKey(new ArrayState(new int[] {x-1,y}))){
                // Look west
                dir = 3;
            }else if (!map.containsKey(new ArrayState(new int[] {x+1,y}))){
                // Look east
                dir = 4;
            }else{
                // If this happens, the entire map has been filled in
                if (moves.isEmpty()){
                    break;
                }
                // Back up one move
                dir = moves.pop();
                program.addInput(dir % 2 == 1 ? dir + 1 : dir - 1);
                switch(dir){
                    case 1 -> {--y;}
                    case 2 -> {++y;}
                    case 3 -> {++x;}
                    case 4 -> {--x;}
                }
                continue;
            }

            // Add the input
            program.addInput(dir);
            // Get the response
            long response = program.run().getLast();
            // The coordinates being examined
            int newX = x;
            int newY = y;
            // Move in the given direction
            switch(dir){
                case 1 -> {++newY;}
                case 2 -> {--newY;}
                case 3 -> {--newX;}
                case 4 -> {++newX;}
            }
            ArrayState state = new ArrayState(new int[] {newX,newY});
            // Wall, don't move
            if (response == 0){
                // Add a wall there
                map.put(state,'#');
            }else{
                // The move actually happened
                moves.push(dir);
                x = newX;
                y = newY;
                // Add an open spot
                map.put(state,'.');
                // If it's the oxygen tank, save the coordinates
                if (response == 2){
                    oxygenX = x;
                    oxygenY = y;
                }
            }
        }
        
        // Part 1 finds the distance from start to the oxygen tank
        long part1 = Library.BFS(map,oxygenX,oxygenY,0,0);
        // Part 2 finds the number of minutes to fill the whole ship with oxygen
        long part2 = Library.BFS(map,oxygenX,oxygenY);

        // Print the answer
        Library.print(part1,part2,name);
    }
}