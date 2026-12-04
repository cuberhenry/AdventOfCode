import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.PriorityQueue;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 18: Many-Worlds Interpretation";
    public static void main(String args[]) {
        // The input map
        char[][] map = Library.getCharMatrix(args);
        // The value when all keys have been collected
        int allKeys = 0;
        ArrayState initialState = null;

        // Take in every line
        for (int i=0; i<map.length; ++i){
            for (int j=0; j<map[i].length; ++j){
                // Save initial position
                if (map[i][j] == '@'){
                    initialState = new ArrayState(new int[] {0,j,i,0});
                }else if (Character.isLowerCase(map[i][j])){
                    // Add the key
                    allKeys = (allKeys << 1) + 1;
                }
            }
        }

        // Block out dead ends
        // Loop through each inner square
        for (int i=1; i<map.length-1; ++i){
            for (int j=1; j<map[i].length; ++j){
                // If it's currently open
                if (map[i][j] == '.'){
                    // The number of adjacent walls
                    int count = 0;
                    // Look in each direction
                    for (int k=0; k<4; ++k){
                        int newI = i;
                        int newJ = j;
                        switch(k){
                            case 0 -> {++newI;}
                            case 1 -> {--newI;}
                            case 2 -> {++newJ;}
                            case 3 -> {--newJ;}
                        }
                        // It's a wall
                        if (map[newI][newJ] == '#'){
                            ++count;
                        }
                    }

                    // If it has three walls, it's a dead end; fill it in
                    if (count >= 3){
                        map[i][j] = '#';
                        // Back up to check if this made a new dead end
                        --i;
                        --j;
                    }
                }
            }
        }

        // Part 1 finds the least steps to find all keys
        int part1 = bfs(map,allKeys,initialState);

        // Part 2 splits you into 4 coordinates
        // Get the initial coordinates
        int x = initialState.getArray()[1];
        int y = initialState.getArray()[2];

        // Replace the center of the map as described in the problem
        map[y-1][x-1] = '.';
        map[y-1][x] = '#';
        map[y-1][x+1] = '.';
        map[y][x-1] = '#';
        map[y][x] = '#';
        map[y][x+1] = '#';
        map[y+1][x-1] = '.';
        map[y+1][x] = '#';
        map[y+1][x+1] = '.';

        // Add the new first state, including all robots' coordinates
        initialState = new ArrayState(new int[] {0,x-1,y-1,x+1,y-1,x-1,y+1,x+1,y+1,0});
        int part2 = bfs(map,allKeys,initialState);

        // Print the answer
        Library.print(part1,part2,name);
    }

    private static int bfs(char[][] map, int allKeys, ArrayState initialState){
        // A breadth first search, prioritizing least steps
        PriorityQueue<ArrayState> bfs = new PriorityQueue<>((a,b) -> {
            return Integer.compare(a.getArray()[0],b.getArray()[0]);
        });
        bfs.add(initialState);
        // History as to not repeat
        HashMap<ArrayState,Integer> history = new HashMap<>();
        // Add the initial state into history
        history.put(bfs.peek(),0);

        // Continue until all possibilities have been searched
        while (!bfs.isEmpty()){
            // Get the next state
            int[] array = bfs.remove().getArray();
            // The number of steps taken so far
            int steps = array[0];
            // Get the coordinates of each being
            int[][] coordinates = new int[(array.length-1)/2][2];
            for (int i=0; i<coordinates.length; ++i){
                coordinates[i][0] = array[i*2+1];
                coordinates[i][1] = array[i*2+2];
            }
            // The keys found so far in this state
            int stateKeys = array[array.length-1];

            // If all keys have been found, this is the best state
            if (stateKeys == allKeys){
                // Return the answer
                return steps;
            }

            // Loop through each being
            for (int j=0; j<coordinates.length; ++j){
                // Do a breadth first search for this being
                LinkedList<ArrayState> innerBFS = new LinkedList<>();
                HashSet<ArrayState> innerHistory = new HashSet<>();
                int innerSteps = 0;
                // Utilize a basic breadth first search
                innerBFS.add(new ArrayState(new int[] {coordinates[j][0],coordinates[j][1],stateKeys}));
                innerHistory.add(innerBFS.peek());

                // Continue until all options have been exhausted
                while (!innerBFS.isEmpty()){
                    // Create a new list to count steps
                    LinkedList<ArrayState> newInnerBFS = new LinkedList<>();
                    ++innerSteps;
                    // Continue until all options have been exhausted
                    while (!innerBFS.isEmpty()){
                        // Get the three values of this state
                        int[] innerArray = innerBFS.remove().getArray();
                        int x = innerArray[0];
                        int y = innerArray[1];
                        int keysFound = innerArray[2];

                        // Look in each direction
                        for (int i=0; i<4; ++i){
                            int newX = x;
                            int newY = y;
                            int newKeys = keysFound;
                            switch(i){
                                case 0 -> {++newX;}
                                case 1 -> {--newX;}
                                case 2 -> {--newY;}
                                case 3 -> {++newY;}
                            }

                            // Get the new character
                            char c = map[newY][newX];
                            // Wall or closed door, skip
                            if (c == '#' || Character.isUpperCase(c) && newKeys / (int)Math.pow(2,c-'A') % 2 == 0){
                                continue;
                            }

                            // Whether a new key was found this step
                            boolean newKey = false;
                            // If it's an unfound key
                            if (Character.isLowerCase(c) && newKeys / (int)Math.pow(2,c-'a') % 2 == 0){
                                newKey = true;
                                newKeys |= (int)Math.pow(2,c-'a');
                            }

                            // Copy coordinates to a new one to sort by coordinates
                            int[][] newCoordinates = new int[coordinates.length][2];
                            for (int k=0; k<coordinates.length; ++k){
                                if (k == j){
                                    newCoordinates[k][0] = newX;
                                    newCoordinates[k][1] = newY;
                                }else{
                                    newCoordinates[k][0] = coordinates[k][0];
                                    newCoordinates[k][1] = coordinates[k][1];
                                }
                            }
                            // Sort the array
                            Arrays.sort(newCoordinates,(a,b) -> {
                                int answer = Integer.compare(a[0],b[0]);
                                if (answer == 0){
                                    return Integer.compare(a[1],b[1]);
                                }
                                return answer;
                            });

                            // Create the new outer state
                            int[] newArray = new int[array.length];
                            newArray[0] = steps + innerSteps;
                            for (int k=0; k<newCoordinates.length; ++k){
                                // Save the new coordinates
                                newArray[k*2+1] = newCoordinates[k][0];
                                newArray[k*2+2] = newCoordinates[k][1];
                            }
                            newArray[array.length-1] = newKeys;
                            ArrayState newState = new ArrayState(newArray);

                            // Inner state is much simpler
                            ArrayState innerState = new ArrayState(new int[] {newX,newY,newKeys});

                            // If it's a completely new state
                            if ((!history.containsKey(newState) || history.get(newState) > steps + innerSteps) && !innerHistory.contains(innerState)){
                                // Add it
                                history.put(newState,steps + innerSteps);
                                innerHistory.add(innerState);
                                if (newKey){
                                    bfs.add(newState);
                                }
                                newInnerBFS.add(innerState);
                                // If all keys are found, there's nothing else to do here
                                if (newKeys == allKeys){
                                    newInnerBFS.clear();
                                    innerBFS.clear();
                                    break;
                                }
                            }
                        }
                    }
                    innerBFS = newInnerBFS;
                }
            }
        }

        return Integer.MAX_VALUE;
    }
}