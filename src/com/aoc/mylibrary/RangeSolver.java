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

    public void addRange(long start, long end) {
        addRange(new long[] { start, end });
    }

    public void addRange(long[] range) {
        // Switch the range endpoints if it's backwards
        if (range[0] > range[1]) {
            long helper = range[0];
            range[0] = range[1];
            range[1] = helper;
        }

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
        while (index + 1 < ranges.size() && ranges.get(index + 1)[0] <= ranges.get(index)[1] + 1) {
            ranges.get(index)[1] = Math.max(ranges.get(index)[1], ranges.remove(index + 1)[1]);
        }
    }

    public List<long[]> removeRange(long start, long end) {
        return removeRange(new long[] { start, end });
    }

    public List<long[]> removeRange(long[] range) {
        // Switch the range endpoints if it's backwards
        if (range[0] > range[1]) {
            long helper = range[0];
            range[0] = range[1];
            range[1] = helper;
        }

        List<long[]> removed = new ArrayList<>();
        int startIndex = 0;
        while (startIndex < ranges.size() && ranges.get(startIndex)[1] < range[0]) {
            ++startIndex;
        }

        int endIndex = ranges.size() - 1;
        while (endIndex >= 0 && ranges.get(endIndex)[0] > range[1]) {
            --endIndex;
        }
        if (endIndex == startIndex) {
            if (ranges.get(startIndex)[0] >= range[0] && ranges.get(startIndex)[1] <= range[1]) {
                removed.add(ranges.remove(startIndex));
            } else if (ranges.get(startIndex)[1] <= range[1]) {
                removed.add(new long[] { range[0], ranges.get(startIndex)[1] });
                ranges.get(startIndex)[1] = range[0] - 1;
            } else if (ranges.get(startIndex)[0] >= range[0]) {
                removed.add(new long[] { ranges.get(endIndex)[0], range[1] });
                ranges.get(endIndex)[0] = range[1] + 1;
            } else {
                removed.add(range);
                ranges.add(endIndex, new long[] { ranges.get(endIndex)[0], range[0] - 1 });
                ranges.get(endIndex + 1)[0] = range[1] + 1;
            }
        } else if (endIndex > startIndex) {
            if (ranges.get(endIndex)[1] <= range[1]) {
                removed.add(ranges.remove(endIndex));
            } else {
                removed.add(new long[] { ranges.get(endIndex)[0], range[1] });
                ranges.get(endIndex)[0] = range[1] + 1;
            }

            for (int i = endIndex - 1; i > startIndex; --i) {
                removed.add(0, ranges.remove(i));
            }

            if (ranges.get(startIndex)[0] >= range[0]) {
                removed.add(0, ranges.remove(startIndex));
            } else {
                removed.add(0, new long[] { range[0], ranges.get(startIndex)[1] });
                ranges.get(startIndex)[1] = range[0] - 1;
            }
        }

        return removed;
    }

    public List<long[]> getRanges() {
        List<long[]> copy = new ArrayList<>();
        for (long[] range : ranges) {
            copy.add(range.clone());
        }
        return copy;
    }

    public boolean contains(long num) {
        for (long[] range : ranges) {
            if (range[0] <= num && range[1] >= num) {
                return true;
            }
        }
        return false;
    }

    public long size() {
        long total = 0;
        for (long[] range : ranges) {
            total += range[1] - range[0] + 1;
        }
        return total;
    }

    public long min() {
        return ranges.getFirst()[0];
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