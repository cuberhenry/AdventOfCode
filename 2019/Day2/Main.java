import com.aoc.mylibrary.IntCode;
import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 2: 1202 Program Alarm";
    public static void main(String args[]) {
        String input = Library.getString(args);

        // The answer to the problem
        long part1 = 0;
        long part2 = 0;

        // Part 1 finds the result of the program
        {
            IntCode program = new IntCode(input);
            // Set the initial values
            program.updateProgram(1,12);
            program.updateProgram(2,2);

            program.run();
    
            // Save the answer
            part1 = program.getValue(0);
        }

        // Part 2 finds the necessary inputs to result in an output of 19690720
        for (int i=0; i<100 && part2 == 0; ++i){
            for (int j=0; j<100; ++j){
                // Create a copy of the program with the test values
                IntCode program = new IntCode(input);
                program.updateProgram(1,i);
                program.updateProgram(2,j);
                program.run();

                // Save the answer
                if (program.getValue(0) == 19690720){
                    part2 = 100 * i + j;
                    break;
                }
            }
        }

        // Print the answer
        Library.print(part1,part2,name);
    }
}