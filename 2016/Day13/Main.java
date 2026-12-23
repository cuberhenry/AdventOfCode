import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.stream.Collectors;

import com.aoc.mylibrary.AStarNode;
import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 13: A Maze of Twisty Little Cubicles";

    private static int number;
    private static final HashMap<ArrayState, Character> map = new HashMap<>();

    private static class Cubicle extends AStarNode {
        private static final ArrayState TARGET = new ArrayState(new int[] { 31, 39 });
        private final ArrayState state;

        public Cubicle(ArrayState state) {
            this(0, state);
        }

        public Cubicle(long g, ArrayState state) {
            super(g);
            this.state = state;
        }

        @Override
        public long calculateH() {
            return state.distance(TARGET);
        }

        @Override
        public Set<AStarNode> neighbors() {
            return state.getAdjacent().stream().map(s -> {
                if (!map.containsKey(s)) {
                    int x = s.getArray()[0];
                    int y = s.getArray()[1];
                    if (x < 0 || y < 0) {
                        map.put(s, '#');
                    } else {
                        int sum = x * x + 3 * x + 2 * x * y + y + y * y + number;
                        map.put(s, Integer.bitCount(sum) % 2 == 0 ? '.' : '#');
                    }
                }
                return s;
            }).filter(s -> map.get(s) == '.').map(s -> (AStarNode) new Cubicle(g() + 1, s))
                    .collect(Collectors.toSet());
        }

        @Override
        public int hashCode() {
            return state.hashCode();
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof Cubicle c && state.equals(c.state);
        }
    }

    public static void main(String[] args) {
        // The input
        number = Library.getInt(args);

        // Initialize a 52x52 square
        for (int y = 0; y < 52; ++y) {
            for (int x = 0; x < 52; ++x) {
                ArrayState state = new ArrayState(new int[] { x, y });
                int sum = x * x + 3 * x + 2 * x * y + y + y * y + number;
                map.put(state, Integer.bitCount(sum) % 2 == 0 ? '.' : '#');
            }
        }

        // The initial state
        ArrayState initialState = new ArrayState(new int[] { 1, 1 });

        // Part 1 finds the number of steps required to get to 31,39
        long part1 = Library.aStar(new Cubicle(initialState));
        // Part 2 finds the number of locations that can be visited within 50 steps
        int part2 = Library.getLocationCount(map, initialState, 50);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}