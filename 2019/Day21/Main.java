import com.aoc.mylibrary.IntCode;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 21: Springdroid Adventure";

    public static void main(String[] args) {
        String input = Library.getString(args);

        // Initialize the program
        IntCode program = new IntCode(input);

        // Part 1 uses the walk instruction, which can see 4 ahead
        // Jump if the landing block is solid and there's a hole between
        // (!A | !B | !C) & D
        program.addInput("NOT C J");
        program.addInput("NOT B T");
        program.addInput("OR T J");
        program.addInput("NOT A T");
        program.addInput("OR T J");
        program.addInput("AND D J");
        program.addInput("WALK");

        long part1 = program.run().getLast();

        program = new IntCode(input);

        // Part 2 uses the run instruction, which can see 9 ahead
        // Jump if the landing block is solid, there's a hole between,
        // and there is a block accessible from the landing block
        // (!A | !B | !C) & D & (E | H)
        program.addInput("NOT C J");
        program.addInput("NOT B T");
        program.addInput("OR T J");
        program.addInput("NOT A T");
        program.addInput("OR T J");
        program.addInput("AND D J");
        program.addInput("AND A T");
        program.addInput("OR E T");
        program.addInput("OR H T");
        program.addInput("AND T J");
        program.addInput("RUN");

        long part2 = program.run().getLast();

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}