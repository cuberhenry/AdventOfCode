import java.util.HashMap;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.stream.Collectors;

import com.aoc.mylibrary.AStarNode;
import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 22: Mode Maze";

    /**
     * A state of climbing in the cave with a given position and tool equipped.
     */
    private static class ClimbingPath extends AStarNode {
        /**
         * The node's current position.
         */
        private final ArrayState pos;
        /**
         * The node's current equipped tool.
         */
        private final int tool;

        /**
         * Default constructor of initial node.
         */
        public ClimbingPath() {
            super(0);
            pos = new ArrayState(new int[] { 0, 0 });
            tool = 1;
        }

        /**
         * Constructor with params.
         * 
         * @param g    steps taken to reach this node
         * @param pos  the node's position
         * @param tool the node's equipped tool
         */
        public ClimbingPath(long g, ArrayState pos, int tool) {
            if (pos.equals(target) && tool != 1) {
                tool = 1;
                g += 7;
            }
            super(g);
            this.pos = pos;
            this.tool = tool;
        }

        @Override
        public long calculateH() {
            return pos.distance(target) + (tool == 1 ? 0L : 7L);
        }

        @Override
        public Set<AStarNode> neighbors() {
            return pos.getAdjacent().stream()
                    .filter(state -> state.getArray()[0] >= 0 && state.getArray()[1] >= 0)
                    .map(neighbor -> {
                        calculateErosion(neighbor);

                        long newG = g() + 1;
                        int newTool = tool;

                        long newTerrain = erosions.get(neighbor) % 3;
                        if (newTerrain == tool) {
                            newG += 7;
                            newTool = (int) (3 - newTerrain - erosions.get(pos) % 3);
                        }
                        return new ClimbingPath(newG, neighbor, newTool);
                    }).collect(Collectors.toSet());
        }

        @Override
        public int hashCode() {
            return Objects.hash(pos, tool);
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof ClimbingPath cp && pos.equals(cp.pos) && tool == cp.tool;
        }
    }

    /**
     * The depth of the cave, from input
     */
    private static int depth;
    /**
     * The coordinates of the man's friend
     */
    private static ArrayState target;
    /**
     * The list of all recorded erosions by coordinates
     */
    private static final HashMap<ArrayState, Long> erosions = new HashMap<>();

    public static void main(String[] args) {
        // Take in the input
        int[] input = Library.getIntArray(args);
        depth = input[0];
        int xTarget = input[1];
        int yTarget = input[2];
        target = new ArrayState(new int[] { xTarget, yTarget });

        // Part 1 finds the total amount of risk between the entrance and the target
        int part1 = 0;
        // Loop through every square between the mouth and the target
        for (int y = 0; y <= yTarget; ++y) {
            for (int x = 0; x <= xTarget; ++x) {
                ArrayState state = new ArrayState(new int[] { x, y });
                // Calculate erosion
                if (y == 0 && x == 0 || y == yTarget && x == xTarget) {
                    // Erosion is 0 at target and mouth
                    erosions.put(state, depth % 20183L);
                } else {
                    calculateErosion(state);
                }
                // Add the risk, which is the same as the type
                part1 += erosions.get(state) % 3;
            }
        }

        // Part 2 finds the least number of minutes required to reach the target
        long part2 = Library.aStar(new ClimbingPath());

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    private static void calculateErosion(ArrayState state) {
        if (erosions.containsKey(state)) {
            return;
        }
        int x = state.getArray()[0];
        int y = state.getArray()[1];
        if (y == 0) {
            // X is 0
            erosions.put(state, (x * 16807L + depth) % 20183);
        } else if (x == 0) {
            // Y is 0
            erosions.put(state, (y * 48271L + depth) % 20183);
        } else {
            ArrayState stateLeft = new ArrayState(new int[] { x - 1, y });
            calculateErosion(stateLeft);
            ArrayState stateUp = new ArrayState(new int[] { x, y - 1 });
            calculateErosion(stateUp);
            // Based on previous two erosion values
            erosions.put(state,
                    (erosions.get(stateLeft) * erosions.get(stateUp) + depth) % 20183);
        }
    }
}