import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import com.aoc.mylibrary.AStarNode;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 23: Amphipod";

    private static class AmphipodShuffle extends AStarNode {
        /**
         * Top to bottom of the four different rooms.
         */
        private final char[][] rooms;
        /**
         * The spots in the hallway that an amphipod can go to.
         */
        private final char[] hallway;

        public AmphipodShuffle(long g, char[][] rooms) {
            this(g, rooms, new char[] { '.', '.', '.', '.', '.', '.', '.' });
        }

        public AmphipodShuffle(long g, char[][] rooms, char[] hallway) {
            super(g);
            this.rooms = rooms;
            this.hallway = hallway;
        }

        @Override
        public long calculateH() {
            // The energy required to get every misplaced amphipod into the top of its room
            long h = 0;
            for (int i = 0; i < 4; ++i) {
                for (int j = 0; j < rooms[i].length; ++j) {
                    if (Character.isUpperCase(rooms[i][j]) && rooms[i][j] - 'A' != i) {
                        int dist = Math.abs(rooms[i][j] - 'A' - i) * 2 + 2 + j;
                        dist *= Math.powExact(10, rooms[i][j] - 'A');
                        h += dist;
                    }
                }
            }
            for (int i = 0; i < 7; ++i) {
                if (Character.isUpperCase(hallway[i])) {
                    int dist = Math.abs(i * 2 - switch (i) {
                        case 0 -> 0;
                        case 6 -> 2;
                        default -> 1;
                    } - (hallway[i] - 'A' + 1) * 2) + 1;
                    dist *= Math.powExact(10, hallway[i] - 'A');
                    h += dist;
                }
            }
            return h;
        }

        @Override
        public Set<AStarNode> neighbors() {
            Set<AStarNode> neighbors = new HashSet<>();
            // Loop through each room
            for (int i = 0; i < 4; ++i) {
                int firstEmpty = rooms[i].length - 1;
                boolean allSame = true;
                while (firstEmpty >= 0 && rooms[i][firstEmpty] != '.') {
                    --firstEmpty;
                    if (firstEmpty >= 0 && rooms[i][firstEmpty] != '.'
                            && rooms[i][firstEmpty] != rooms[i][rooms[i].length - 1]) {
                        allSame = false;
                    }
                }

                // Check if the top amphipod can move into a hallway spot
                if (firstEmpty != rooms[i].length - 1
                        && (!allSame || rooms[i][firstEmpty + 1] - 'A' != i)) {
                    // Loop through each hallway spot to the left
                    for (int j = i + 1; j >= 0; --j) {
                        // If it's blocked, can't put anything there or to the left
                        if (hallway[j] != '.') {
                            break;
                        }

                        // Get the distance between the room spot and the hallway spot
                        int dist = (i + 2 - j) * 2 + firstEmpty + 1;
                        if (j == 0) {
                            --dist;
                        }
                        int energy = dist * Math.powExact(10, rooms[i][firstEmpty + 1] - 'A');

                        // Make the new state
                        char[][] newRooms = new char[4][];
                        for (int k = 0; k < 4; ++k) {
                            newRooms[k] = Arrays.copyOf(rooms[k], rooms[k].length);
                        }
                        char[] newHallway = Arrays.copyOf(hallway, 7);
                        newHallway[j] = rooms[i][firstEmpty + 1];
                        newRooms[i][firstEmpty + 1] = '.';
                        neighbors.add(new AmphipodShuffle(g() + energy, newRooms, newHallway));
                    }

                    // Loop through each hallway spot to the right
                    for (int j = i + 2; j < 7; ++j) {
                        // If it's blocked, can't put anything there or to the right
                        if (hallway[j] != '.') {
                            break;
                        }

                        // Get the distance between the room spot and the hallway spot
                        int dist = (j - 1 - i) * 2 + firstEmpty + 1;
                        if (j == 7 - 1) {
                            --dist;
                        }
                        int energy = dist * Math.powExact(10, rooms[i][firstEmpty + 1] - 'A');

                        // Make the new state
                        char[][] newRooms = new char[4][];
                        for (int k = 0; k < 4; ++k) {
                            newRooms[k] = Arrays.copyOf(rooms[k], rooms[k].length);
                        }
                        char[] newHallway = Arrays.copyOf(hallway, 7);
                        newHallway[j] = rooms[i][firstEmpty + 1];
                        newRooms[i][firstEmpty + 1] = '.';
                        neighbors.add(new AmphipodShuffle(g() + energy, newRooms, newHallway));
                    }
                }

                // Check if an amphipod can move into the room
                if (firstEmpty != -1 && allSame && (firstEmpty == rooms[i].length - 1
                        || rooms[i][firstEmpty + 1] - 'A' == i)) {
                    // Loop through each hallway spot to the left
                    for (int j = i + 1; j >= 0; --j) {
                        // If it's empty, keep looking
                        if (hallway[j] == '.') {
                            continue;
                        }
                        // If it's blocked by the wrong amphipod, nothing can move past
                        if (hallway[j] - 'A' != i) {
                            break;
                        }

                        // Get the distance between the room spot and the hallway spot
                        int dist = (i + 2 - j) * 2 + firstEmpty;
                        if (j == 0) {
                            --dist;
                        }
                        int energy = dist * Math.powExact(10, hallway[j] - 'A');

                        // Make the new state
                        char[][] newRooms = new char[4][];
                        for (int k = 0; k < 4; ++k) {
                            newRooms[k] = Arrays.copyOf(rooms[k], rooms[k].length);
                        }
                        char[] newHallway = Arrays.copyOf(hallway, 7);
                        newRooms[i][firstEmpty] = hallway[j];
                        newHallway[j] = '.';
                        neighbors.add(new AmphipodShuffle(g() + energy, newRooms, newHallway));
                    }

                    // Loop through each hallway spot to the right
                    for (int j = i + 2; j < 7; ++j) {
                        // If it's empty, keep looking
                        if (hallway[j] == '.') {
                            continue;
                        }
                        // If it's blocked by the wrong amphipod, nothing can move past
                        if (hallway[j] - 'A' != i) {
                            break;
                        }

                        // Get the distance between the room spot and the hallway spot
                        int dist = (j - 1 - i) * 2 + firstEmpty;
                        if (j == 7 - 1) {
                            --dist;
                        }
                        int energy = dist * Math.powExact(10, hallway[j] - 'A');

                        // Make the new state
                        char[][] newRooms = new char[4][];
                        for (int k = 0; k < 4; ++k) {
                            newRooms[k] = Arrays.copyOf(rooms[k], rooms[k].length);
                        }
                        char[] newHallway = Arrays.copyOf(hallway, 7);
                        newRooms[i][firstEmpty] = hallway[j];
                        newHallway[j] = '.';
                        neighbors.add(new AmphipodShuffle(g() + energy, newRooms, newHallway));
                    }
                }
            }

            return neighbors;
        }

        @Override
        public int hashCode() {
            return Objects.hash(Arrays.deepHashCode(rooms), Arrays.hashCode(hallway));
        }

        @Override
        public boolean equals(Object other) {
            if (other instanceof AmphipodShuffle as) {
                for (int i = 0; i < 4; ++i) {
                    if (!Arrays.equals(rooms[i], as.rooms[i])) {
                        return false;
                    }
                }
                return Arrays.equals(hallway, as.hallway);
            }
            return false;
        }

        @Override
        public String toString() {
            StringBuilder builder = new StringBuilder();
            builder.append("#############\n#");
            builder.append(hallway[0]).append(hallway[1]).append('.').append(hallway[2]).append('.')
                    .append(hallway[3]).append('.').append(hallway[4]).append('.')
                    .append(hallway[5]).append(hallway[6]).append("#\n##");
            for (char[] room : rooms) {
                builder.append('#').append(room[0]);
            }
            builder.append("###\n");
            for (int i = 1; i < rooms[0].length; ++i) {
                builder.append("  #").append(rooms[0][i]).append('#').append(rooms[1][i])
                        .append('#').append(rooms[2][i]).append('#').append(rooms[3][i])
                        .append("#  \n");
            }
            builder.append("  #########\n");

            return builder.toString();
        }
    }

    public static void main(String[] args) {
        // Take in the input
        char[][] start = Library.getCharMatrix(args);

        char[][] rooms1 = new char[4][2];
        for (int i = 0; i < 4; ++i) {
            rooms1[i][0] = start[2][i * 2 + 3];
            rooms1[i][1] = start[3][i * 2 + 3];
        }
        long part1 = Library.aStar(new AmphipodShuffle(0, rooms1));

        char[][] rooms2 = {
                { rooms1[0][0], 'D', 'D', rooms1[0][1] },
                { rooms1[1][0], 'C', 'B', rooms1[1][1] },
                { rooms1[2][0], 'B', 'A', rooms1[2][1] },
                { rooms1[3][0], 'A', 'C', rooms1[3][1] }
        };
        long part2 = Library.aStar(new AmphipodShuffle(0, rooms2));

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}