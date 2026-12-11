import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 2: Dive!";

    public static void main(String[] args) {
        // Take in the course
        String[][] course = Library.getStringMatrix(args);
        // The three relevant values
        int position = 0;
        int depth = 0;
        int aim = 0;

        // Loop through every instruction
        for (String[] instruction : course) {
            int number = Integer.parseInt(instruction[1]);

            // Part 1 moves up, down, and forward
            // Part 2 aims up and down and moves forward
            switch (instruction[0]) {
                // Move forward
                case "forward" -> {
                    position += number;
                    depth += number * aim;
                }
                // Move/Aim down
                case "down" -> {
                    aim += number;
                }
                // Move/Aim up
                case "up" -> {
                    aim -= number;
                }
            }
        }

        // Calculate each result
        int part1 = position * aim;
        int part2 = position * depth;

        // Print the answer
        Library.print(part1, part2, name);
    }
}