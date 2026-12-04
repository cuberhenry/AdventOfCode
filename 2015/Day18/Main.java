import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.GameOfLife;

public class Main {
    final private static String name = "Day 18: Like a GIF For Your Yard";
    public static void main(String args[]) {
        char[][] grid = Library.getCharMatrix(args);

        // The list of on lights
        GameOfLife part1 = new GameOfLife(2);
        part1.addPersist(2);
        part1.addPersist(3);
        part1.addCreate(3);
        part1.setExpand(false);

        part1.importGrid(grid);

        GameOfLife part2 = new GameOfLife(part1);

        // Turn on the corners
        part2.add(new int[] {0,0});
        part2.add(new int[] {0,grid.length-1});
        part2.add(new int[] {grid[0].length-1,0});
        part2.add(new int[] {grid[0].length-1,grid.length-1});

        // Loop through all 100 steps
        for (int i=0; i<100; ++i){
            // Step
            part1.step();

            // Step
            part2.step();
            // Turn on the corners
            part2.add(new int[] {0,0});
            part2.add(new int[] {0,grid.length-1});
            part2.add(new int[] {grid[0].length-1,0});
            part2.add(new int[] {grid[0].length-1,grid.length-1});
        }

        // Print the answer
        Library.print(part1.size(),part2.size(),name);
    }
}