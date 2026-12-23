import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import com.aoc.mylibrary.AStarNode;
import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 18: Many-Worlds Interpretation";

    private static class KeySearch extends AStarNode {
        private final List<ArrayState> coordinates;
        private final int keys;

        private KeySearch(List<ArrayState> coords) {
            super(0);
            coordinates = coords;
            keys = 0;
        }

        private KeySearch(long g, List<ArrayState> coords, int keys) {
            super(g);
            coordinates = coords;
            this.keys = keys;
        }

        @Override
        public long calculateH() {
            if (keys == allKeys) {
                return 0;
            }
            long maxDistance = 0;
            for (ArrayState target : targets) {
                int[] point = target.getArray();
                if ((keys & (1 << map[point[1]][point[0]] - 'a')) == 0) {
                    int nearestRobot = Integer.MAX_VALUE;
                    for (ArrayState robot : coordinates) {
                        nearestRobot = Math.min(nearestRobot, robot.distance(target));
                    }
                    maxDistance = Math.max(maxDistance, nearestRobot);
                }
            }
            return maxDistance;
        }

        @Override
        public Set<AStarNode> neighbors() {
            Set<AStarNode> neighbors = new HashSet<>();

            for (ArrayState robot : coordinates) {
                ArrayDeque<ArrayState> queue = new ArrayDeque<>();
                HashSet<ArrayState> history = new HashSet<>();
                queue.add(robot);
                history.add(robot);

                for (int distance = 1; !queue.isEmpty(); ++distance) {
                    int layerSize = queue.size();
                    for (int i = 0; i < layerSize; ++i) {
                        ArrayState current = queue.remove();
                        int[] point = current.getArray();
                        char tile = map[point[1]][point[0]];
                        if (Character.isLowerCase(tile) && (keys & (1 << tile - 'a')) == 0) {
                            continue;
                        }

                        for (ArrayState adjacent : current.getAdjacent()) {
                            int[] nextPoint = adjacent.getArray();

                            char nextTile = map[nextPoint[1]][nextPoint[0]];
                            if (nextTile == '#' || (Character.isUpperCase(nextTile)
                                    && (keys & (1 << nextTile - 'A')) == 0)
                                    || !history.add(adjacent)) {
                                continue;
                            }
                            queue.add(adjacent);

                            if (Character.isLowerCase(nextTile)) {
                                int key = 1 << nextTile - 'a';
                                if ((keys & key) == 0) {
                                    List<ArrayState> nextCoordinates = new ArrayList<>(coordinates);
                                    nextCoordinates.remove(robot);
                                    nextCoordinates.add(adjacent);
                                    nextCoordinates.sort(null);
                                    neighbors.add(new KeySearch(g() + distance,
                                            nextCoordinates, keys | key));
                                }
                            }
                        }
                    }
                }
            }
            return neighbors;
        }

        @Override
        public int hashCode() {
            return Objects.hash(coordinates, keys);
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof KeySearch ks && coordinates.equals(ks.coordinates)
                    && keys == ks.keys;
        }
    }

    private static final List<ArrayState> targets = new ArrayList<>();
    private static char[][] map;
    private static int allKeys;

    public static void main(String[] args) {
        map = Library.getCharMatrix(args);
        ArrayState start = null;

        for (int y = 0; y < map.length; ++y) {
            for (int x = 0; x < map[y].length; ++x) {
                char tile = map[y][x];
                if (tile == '@') {
                    start = new ArrayState(new int[] { x, y });
                    map[y][x] = '.';
                } else if (Character.isLowerCase(tile)) {
                    allKeys |= 1 << tile - 'a';
                    targets.add(new ArrayState(new int[] { x, y }));
                }
            }
        }

        Library.fillDeadEnds(map);
        long part1 = Library.aStar(new KeySearch(List.of(start)));

        int[] point = start.getArray();
        map[point[1] - 1][point[0] - 1] = '.';
        map[point[1] - 1][point[0]] = '#';
        map[point[1] - 1][point[0] + 1] = '.';
        map[point[1]][point[0] - 1] = '#';
        map[point[1]][point[0]] = '#';
        map[point[1]][point[0] + 1] = '#';
        map[point[1] + 1][point[0] - 1] = '.';
        map[point[1] + 1][point[0]] = '#';
        map[point[1] + 1][point[0] + 1] = '.';
        List<ArrayState> starts = new ArrayList<>(start.getAdjacent(true));
        starts.removeAll(start.getAdjacent());

        long part2 = Library.aStar(new KeySearch(starts));
        Library.print(part1, part2, NAME);
    }
}