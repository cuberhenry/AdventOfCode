import com.aoc.mylibrary.IntCode;
import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 5: Sunny with a Chance of Asteroids";
    public static void main(String args[]) {
        String input = Library.getString(args);

        // The answer to the problem
        long part1 = 0;
        long part2 = 0;

        // Part 1 finds the last output with input 1
        IntCode program = new IntCode(input);
        program.addInput(1);
        part1 = program.run().getLast();

        // Part 2 finds the last output with input 5
        program = new IntCode(input);
        program.addInput(5);
        part2 = program.run().getLast();

        // Print the answer
        Library.print(part1,part2,name);
    }
}