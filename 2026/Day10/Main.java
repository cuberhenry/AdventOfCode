import com.aoc.mylibrary.*;
import java.util.*;

public class Main {
    private static final String NAME = "Day 10: Icy Expanse";

    public static void main(String[] args) {
        String[] input = Library.getStringArray(args, "\n\n");

        // The answer to the problem
        long part1 = 1;
        long part2 = 1;

        for (String line : input) {
            char[][] grid = Library.toCharMatrix(line);
            int total = 0;
            for (int i = 0; i < grid.length; ++i) {
                for (int j = 0; j < grid[i].length; ++j) {
                    if (grid[i][j] == '@') {
                        ArrayState initialState = new ArrayState(j, i);
                        HashSet<ArrayState> history = new HashSet<>();
                        LinkedHashSet<ArrayState> queue = new LinkedHashSet<>();

                        history.add(initialState);
                        queue.add(initialState);

                        for (int steps = 1; !queue.isEmpty(); ++steps) {
                            LinkedHashSet<ArrayState> newQueue = new LinkedHashSet<>();
                            for (ArrayState state : queue) {
                                int x = state.getArray()[0];
                                int y = state.getArray()[1];
                                for (int k = 0; k < 4; ++k) {
                                    int newX = x;
                                    int newY = y;
                                    switch (k) {
                                        case 0 -> ++newX;
                                        case 1 -> --newX;
                                        case 2 -> ++newY;
                                        case 3 -> --newY;
                                    }
                                    if (grid[newY][newX] == 'S') {
                                        total += steps;
                                        newQueue.clear();
                                        break;
                                    }
                                    ArrayState newState = new ArrayState(newX, newY);
                                    if (!history.contains(newState) && grid[newY][newX] == '.') {
                                        history.add(newState);
                                        newQueue.add(newState);
                                    }
                                }
                            }

                            queue = newQueue;
                        }
                    }
                }
            }
            part1 *= total;
        }

        for (String line : input) {
            char[][] grid = Library.toCharMatrix(line);
            ArrayList<ArrayState> robots = new ArrayList<>();
            for (int i = 0; i < grid.length; ++i) {
                for (int j = 0; j < grid[i].length; ++j) {
                    if (grid[i][j] == '@') {
                        robots.add(new ArrayState(j, i));
                    }
                }
            }
            HashSet<ArrayState> history = new HashSet<>();
            LinkedHashSet<ArrayState> queue = new LinkedHashSet<>();

            int[] initialPos = new int[robots.size() * 2];
            for (int i = 0; i < robots.size(); ++i) {
                int[] pos = robots.get(i).getArray();
                initialPos[i * 2] = pos[0];
                initialPos[i * 2 + 1] = pos[1];
            }
            ArrayState initialState = new ArrayState(initialPos);

            history.add(initialState);
            queue.add(initialState);

            for (int steps = 1; !queue.isEmpty(); ++steps) {
                System.out.println(steps + " " + history.size() + " " + queue.size());
                LinkedHashSet<ArrayState> newQueue = new LinkedHashSet<>();
                while (!queue.isEmpty()) {
                    int[] pos = queue.removeFirst().getArray();
                    boolean solution = false;
                    for (int k = 0; k < 4; ++k) {
                        solution = true;
                        int[] newPos = new int[pos.length];
                        for (int i = 0; i < robots.size(); ++i) {
                            int x = pos[i * 2];
                            int y = pos[i * 2 + 1];
                            switch (k) {
                                case 0 -> ++x;
                                case 1 -> --x;
                                case 2 -> ++y;
                                case 3 -> --y;
                            }
                            if (grid[y][x] == '#') {
                                x = pos[i * 2];
                                y = pos[i * 2 + 1];
                            }
                            if (grid[y][x] != 'S') {
                                solution = false;
                            }
                            newPos[i * 2] = x;
                            newPos[i * 2 + 1] = y;
                        }
                        if (solution) {
                            System.out.println(steps);
                            part2 *= steps;
                            newQueue.clear();
                            break;
                        }
                        ArrayState newState = new ArrayState(newPos);
                        if (!history.contains(newState)) {
                            history.add(newState);
                            newQueue.add(newState);
                        }
                    }
                    if (solution) {
                        break;
                    }
                }
                queue = newQueue;
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}