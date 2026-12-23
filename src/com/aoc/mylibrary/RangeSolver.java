package com.aoc.mylibrary;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RangeSolver {
    // The list of all ranges
    private final ArrayList<long[]> ranges = new ArrayList<>();

    public RangeSolver() {}

    public RangeSolver(long[][] ranges) {
        for (long[] range : ranges) {
            addRange(range);
        }
    }

    public void addRange(long[] range) {
        int index = 0;
        // Continue until the new range starts below the indexed range's end
        while (index < ranges.size() && ranges.get(index)[1] + 1 < range[0]) {
            ++index;
        }

        // If it's the biggest range, add it at the end
        if (index == ranges.size()) {
            ranges.add(range);
            return;
        }

        // If the new range overlaps with the indexed range
        if (ranges.get(index)[0] <= range[1] + 1) {
            // Get the lowest value out of the two
            ranges.get(index)[0] = Math.min(ranges.get(index)[0], range[0]);
            // Get the highest value out of the two
            ranges.get(index)[1] = Math.max(ranges.get(index)[1], range[1]);
        } else {
            ranges.add(index, range);
        }

        // Check if the range above also needs to be combined
        if (index + 1 < ranges.size() && ranges.get(index + 1)[0] <= ranges.get(index)[1] + 1) {
            ranges.get(index)[1] = Math.max(ranges.get(index)[1], ranges.remove(index + 1)[1]);
        }
    }

    public List<long[]> getRanges() {
        return ranges;
    }

    public long size() {
        long total = 0;
        for (long[] range : ranges) {
            total += range[1] - range[0] + 1;
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder(Arrays.toString(ranges.getFirst()));
        for (int i = 1; i < ranges.size(); ++i) {
            builder.append("\n");
            builder.append(Arrays.toString(ranges.get(i)));
        }
        return builder.toString();
    }
}