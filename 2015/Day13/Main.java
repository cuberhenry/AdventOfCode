import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;

import com.aoc.mylibrary.AStarNode;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 13: Knights of the Dinner Table";

    private static class SeatingChart extends AStarNode {
        /**
         * A happiness graph between all pairs of attendees.
         */
        private static int[][] happiness;
        /**
         * A list of all indeces of seated attendees.
         */
        private final List<Integer> seated;

        /**
         * A constructor of one of the first nodes consisting only of the first attendee.
         * 
         * @param initial the attendee to start the chart at
         */
        public SeatingChart(int initial) {
            super(0);
            seated = new ArrayList<>();
            seated.add(initial);
        }

        /**
         * A constructor of a node one attendee after a previous node
         * 
         * @param previous the node one attendee behind this one
         * @param next     the next attendee to seat for this node
         */
        public SeatingChart(SeatingChart previous, int next) {
            super(previous.g() + happiness[previous.seated.getLast()][next]
                    + happiness[next][previous.seated.getLast()]
                    + (previous.seated.size() + 1 == happiness.length
                            ? (happiness[0][next] + happiness[next][0])
                            : 0));
            this.seated = new ArrayList<>(previous.seated);
            this.seated.add(next);
        }

        @Override
        public long calculateH() {
            return 1000L * (happiness.length - seated.size());
        }

        @Override
        public HashSet<AStarNode> neighbors() {
            HashSet<AStarNode> neighbors = new HashSet<>();
            for (int i = 0; i < happiness.length; ++i) {
                if (!seated.contains(i)) {
                    neighbors.add(new SeatingChart(this, i));
                }
            }
            return neighbors;
        }

        @Override
        public int hashCode() {
            return seated.hashCode();
        }

        @Override
        public boolean equals(Object object) {
            return object instanceof SeatingChart sc && seated.equals(sc.seated);
        }
    }

    public static void main(String[] args) {
        // Take in the input
        String[][] input = Library.getStringMatrix(args);

        // The names of all the people
        HashSet<String> peopleSet = new HashSet<>();
        // The change in happiness for each pair
        String[][] pairHappiness = new String[input.length][3];

        // For each line of input
        for (int i = 0; i < input.length; ++i) {
            String[] line = input[i];
            // Add the person if they don't exist yet
            peopleSet.add(line[0]);
            // Add the line to input
            pairHappiness[i][0] = line[0];
            pairHappiness[i][1] = line[10].substring(0, line[10].length() - 1);
            pairHappiness[i][2] = (line[2].equals("lose") ? "-" : "") + line[3];
        }
        ArrayList<String> people = new ArrayList<>(peopleSet);

        // Part 1 finds the maximum happiness after seating everyone at the table
        SeatingChart.happiness = Library.distMap(people, pairHappiness, false);
        PriorityQueue<AStarNode> queue = new PriorityQueue<>(Comparator.reverseOrder());
        queue.add(new SeatingChart(0));
        // Find the max happiness
        int part1 = (int) Library.aStar(queue);

        // Part 2 adds yourself to the table
        people.add("you");
        // Recreate the dist map
        SeatingChart.happiness = Library.distMap(people, pairHappiness, false);
        queue.clear();
        queue.add(new SeatingChart(0));
        // Find the new max happiness
        int part2 = (int) Library.aStar(queue);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}