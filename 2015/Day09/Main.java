import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;

import com.aoc.mylibrary.AStarNode;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 9: All in a Single Night";

    /**
     * A representation of a partial path of Santa's delivery route.
     */
    private static class SantaRoute extends AStarNode {
        /**
         * A shortest distance graph between all cities.
         */
        private static int[][] distances;
        /**
         * A list of all indeces of visited cities.
         */
        private final List<Integer> visited;

        /**
         * A constructor of one of the first nodes consisting only of the first city.
         * 
         * @param initial the city to start the route at
         */
        public SantaRoute(int initial) {
            super(0);
            visited = new ArrayList<>();
            visited.add(initial);
        }

        /**
         * A constructor of a node one city after a previous node
         * 
         * @param g       the distance to this node
         * @param visited the list of cities visited at this node
         */
        public SantaRoute(long g, List<Integer> visited) {
            super(g);
            this.visited = visited;
        }

        @Override
        public long calculateH() {
            return 1000L * (distances.length - visited.size());
        }

        @Override
        public HashSet<AStarNode> neighbors() {
            HashSet<AStarNode> neighbors = new HashSet<>();
            for (int i = 0; i < distances.length; ++i) {
                if (!visited.contains(i)) {
                    long newG = g() + distances[visited.getLast()][i];
                    ArrayList<Integer> newVisited = new ArrayList<>(visited);
                    newVisited.add(i);
                    neighbors.add(new SantaRoute(newG, newVisited));
                }
            }
            return neighbors;
        }

        @Override
        public int hashCode() {
            return visited.hashCode();
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof SantaRoute sr && visited.equals(sr.visited);
        }
    }

    public static void main(String[] args) {
        // Take in the input
        String[][] pairDistances = Library.getStringMatrix(args, " (to|=) ");
        // The names of all of the cities
        HashSet<String> citiesSet = new HashSet<>();

        // For every line of input
        for (String[] line : pairDistances) {
            // If a city isn't in the list of cities, add it
            citiesSet.add(line[0]);
            citiesSet.add(line[1]);
        }
        ArrayList<String> cities = new ArrayList<>(citiesSet);

        // The array of distances between cities
        SantaRoute.distances = Library.distMap(cities, pairDistances, true);

        // Part 1 ignores the heuristic to find the guaranteed shortest path
        PriorityQueue<AStarNode> shortest = new PriorityQueue<>(
                (a, b) -> Long.compare(a.g(), b.g()));
        // Part 2 uses the heuristic's overestimate to guarantee longest path
        PriorityQueue<AStarNode> longest = new PriorityQueue<>(Comparator.reverseOrder());

        // Add each initial state, skipping the first because routes can be bidirectional
        for (int i = 1; i < SantaRoute.distances.length; ++i) {
            shortest.add(new SantaRoute(i));
            longest.add(new SantaRoute(i));
        }

        // The answer to the problem
        long part1 = Library.aStar(shortest);
        long part2 = Library.aStar(longest);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}