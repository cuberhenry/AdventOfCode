import java.util.HashSet;

import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 6: Custom Customs";

    public static void main(String[] args) {
        String[][] yeses = Library.getStringMatrix(args, "\n\n", "\n");

        int part1 = 0;
        int part2 = 0;

        // Loop through every group
        for (String[] group : yeses) {
            // Part 1 finds the number of questions answered yes at all within a group
            HashSet<Character> any = new HashSet<>();
            // Part 2 finds the number of questions answered yes by an entire group
            HashSet<Character> all = new HashSet<>();
            for (char c = 'a'; c <= 'z'; ++c) {
                all.add(c);
            }

            // Loop through each form
            for (String form : group) {
                // Get a set of their yeses
                HashSet<Character> answers = new HashSet<>();
                for (char question : form.toCharArray()) {
                    answers.add(question);
                }
                // Adjust the sets
                any.addAll(answers);
                all.retainAll(answers);
            }

            // Save how many questions fit the criteria
            part1 += any.size();
            part2 += all.size();
        }

        // Print the answer
        Library.print(part1, part2, name);
    }
}