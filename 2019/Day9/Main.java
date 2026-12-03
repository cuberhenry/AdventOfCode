import com.aoc.mylibrary.IntCode;
import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 9: Sensor Boost";
    public static void main(String args[]) {
        // Get the input
        String input = Library.getString(args);

        // Part 1 finds the last output with input 1
        IntCode program = new IntCode(input);
        program.addInput(1);
        long part1 = program.run().getLast();

        // Part 2 finds the last output with input 2
        program = new IntCode(input);
        program.addInput(2);
        long part2 = program.run().getLast();

        // Print the answer
        Library.print(part1,part2,name);
    }
}