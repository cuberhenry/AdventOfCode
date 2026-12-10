import com.aoc.mylibrary.GameOfLife;
import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 17: Conway Cubes";

    public static void main(String[] args) {
        // Take in the starting grid
        char[][] grid = Library.getCharMatrix(args);

        // Part 1 plays the game in 3 dimensions
        GameOfLife part1 = new GameOfLife(3);
        part1.addPersist(2);
        part1.addPersist(3);
        part1.addCreate(3);
        part1.importGrid(grid);

        // Part 2 plays the game in 2 dimensions
        GameOfLife part2 = new GameOfLife(4);
        part2.addPersist(2);
        part2.addPersist(3);
        part2.addCreate(3);
        part2.importGrid(grid);

        // Simulate 6 steps
        for (int i = 0; i < 6; ++i) {
            part1.step();
            part2.step();
        }

        // Print the answer
        Library.print(part1.size(), part2.size(), name);
    }
}