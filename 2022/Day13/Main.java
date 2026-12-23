import java.util.ArrayList;
import java.util.Objects;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 13: Distress Signal";

    private static class Packet implements Comparable<Packet> {
        private boolean isInt;
        private int value;
        private final ArrayList<Packet> sublist = new ArrayList<>();

        public Packet() {}

        public Packet(Packet child) {
            isInt = false;
            value = 0;
            sublist.add(child);
        }

        public boolean isInt() {
            return isInt;
        }

        public int size() {
            return sublist.size();
        }

        public Packet getSubPacket(int index) {
            return sublist.get(index);
        }

        public int parse(String s, int index) {
            int end = index;
            while (end < s.length() && Character.isDigit(s.charAt(end))) {
                ++end;
            }

            if (end != index) {
                isInt = true;
                value = Integer.parseInt(s.substring(index, end));
                return end;
            }
            isInt = false;
            if (s.charAt(++index) == ']') {
                return index + 1;
            }

            Packet packet = new Packet();
            index = packet.parse(s, index);
            sublist.add(packet);
            while (s.charAt(index++) == ',') {
                packet = new Packet();
                index = packet.parse(s, index);
                sublist.add(packet);
            }

            return index;
        }

        @Override
        public int compareTo(Packet other) {
            // Both integers
            if (isInt && other.isInt()) {
                return Integer.compare(value, other.value);
            }
            // One is integer
            if (isInt) {
                return new Packet(this).compareTo(other);
            }
            if (other.isInt()) {
                return compareTo(new Packet(other));
            }

            // Both lists
            for (int i = 0; i < Math.min(size(), other.size()); ++i) {
                int comp = getSubPacket(i).compareTo(other.getSubPacket(i));
                if (comp != 0) {
                    return comp;
                }
            }
            return Integer.compare(size(), other.size());
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof Packet p && isInt == p.isInt && value == p.value
                    && sublist.equals(p.sublist);
        }

        @Override
        public int hashCode() {
            return Objects.hash(isInt, value, sublist);
        }
    }

    public static void main(String[] args) {
        // Take in the input
        String[][] input = Library.getStringMatrix(args, "\n\n", "\n");

        // The packets that will be sorted
        ArrayList<Packet> packets = new ArrayList<>();
        // The index of the current pair of packets
        int index = 1;
        // The value to be returned
        int part1 = 0;

        // Loop through every pair of packets
        for (String[] pair : input) {
            // Read in two packets, ignoring whitespace
            Packet one = new Packet();
            one.parse(pair[0], 0);
            Packet two = new Packet();
            two.parse(pair[1], 0);

            // See if they're in the right order
            if (one.compareTo(two) <= 0) {
                part1 += index;
            }

            // Add the packets
            packets.add(one);
            packets.add(two);

            // Increase the pair index
            ++index;
        }

        // Add the two dividers
        Packet two = new Packet();
        two.parse("[[2]]", 0);
        packets.add(two);
        Packet six = new Packet();
        six.parse("[[6]]", 0);
        packets.add(six);

        // Sort the packets
        packets.sort(null);

        // The indices of the divider packets
        int part2 = (packets.indexOf(two) + 1) * (packets.indexOf(six) + 1);

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}