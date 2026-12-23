import java.util.Set;
import java.util.stream.Collectors;

import com.aoc.mylibrary.AStarNode;
import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 15: Chiton";

    private static class RiskyPath extends AStarNode {
        private final ArrayState pos;

        public RiskyPath() {
            super(0);
            pos = new ArrayState(0, 0);
        }

        public RiskyPath(long g, ArrayState pos) {
            super(g);
            this.pos = pos;
        }

        @Override
        public long calculateH() {
            return pos.distance(target);
        }

        @Override
        public Set<AStarNode> neighbors() {
            return pos.getAdjacent().stream()
                    .filter(a -> a.get(0) >= 0 && a.get(1) >= 0 && a.get(0) < size
                            && a.get(1) < size)
                    .map(a -> new RiskyPath(
                            g() + (scan[a.get(1) % scan.length][a.get(0) % scan.length]
                                    + a.get(0) / scan.length + a.get(1) / scan.length - 1) % 9 + 1,
                            a))
                    .collect(Collectors.toSet());
        }

        @Override
        public int hashCode() {
            return pos.hashCode();
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof RiskyPath rp && pos.equals(rp.pos);
        }
    }

    private static int[][] scan;
    private static int size;
    private static ArrayState target;

    public static void main(String[] args) {
        // Take in the scan
        scan = Library.getDigitMatrix(args);

        // Part 1 finds the least risky path from the top left to the bottom right
        size = scan.length;
        target = new ArrayState(size - 1, size - 1);
        long part1 = Library.aStar(new RiskyPath());

        // Part 2 multiplies the square size by 5
        size *= 5;
        target = new ArrayState(size - 1, size - 1);
        long part2 = Library.aStar(new RiskyPath());

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}