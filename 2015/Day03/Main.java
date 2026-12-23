import java.util.HashSet;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;
import com.aoc.mylibrary.Pose;

public class Main {
    private static final String NAME = "Day 3: Perfectly Spherical Houses in a Vacuum";

    public static void main(String[] args) {
        // Take in the input
        String input = Library.getString(args);

        // Part 1 finds the houses that just Santa visits
        HashSet<ArrayState> part1 = new HashSet<>();
        // Part 2 finds the houses that Santa and robo-Santa visit
        HashSet<ArrayState> part2 = new HashSet<>();

        // Initialize them all at 0,0
        Pose santa1Pos = new Pose();
        Pose santa2Pos = new Pose();
        Pose roboSantaPos = new Pose();
        part1.add(santa1Pos.getPosition());
        part2.add(santa2Pos.getPosition());

        // Loop through each instruction
        for (int i = 0; i < input.length(); ++i) {
            char c = input.charAt(i);

            // Move Santa for Part 1
            santa1Pos.move(c);
            part1.add(santa1Pos.getPosition());

            // Move Santa or Robo-Santa for Part 2
            if (i % 2 == 0) {
                santa2Pos.move(c);
                part2.add(santa2Pos.getPosition());
            } else {
                roboSantaPos.move(c);
                part2.add(roboSantaPos.getPosition());
            }
        }

        // Print the answer
        Library.print(part1.size(), part2.size(), NAME);
    }
}