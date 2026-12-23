import com.aoc.mylibrary.Assembunny;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 12: Leonardo's Monorail";

    public static void main(String[] args) {
        // The program to be run
        Assembunny program = Library.getAssembunny(args);

        // Part 1 finds the result of register a at the end of the program
        program.run();
        int part1 = program.getRegister('a');

        // Part 2 finds the result of register a when register c is initialized to 1
        program.reset();
        program.setRegister('c', 1);
        // Get the value in register a
        program.run();
        int part2 = program.getRegister('a');

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}