import java.util.Arrays;
import java.util.HashMap;
import java.util.Map.Entry;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 4: Repose Record";

    public static void main(String[] args) {
        // Take in and sort the records in chronological order
        String[] input = Library.getStringArray(args);
        Arrays.sort(input);

        // The guards' schedules
        HashMap<Integer, int[]> schedule = new HashMap<>();
        // The guard on duty
        int guard = 0;
        // Whether the guard is asleep
        boolean asleep = false;

        // Go through the timeline and store the guards' sleep time
        for (int i = 0; i < input.length; ++i) {
            String line = input[i];
            // Get the minute
            int minute = Integer.parseInt(line.substring(15, 17));
            // Get the guard if there is one, otherwise the action
            int instruction;
            if (line.indexOf("falls asleep") != -1) {
                instruction = -1;
            } else if (line.indexOf("wakes up") != -1) {
                instruction = 0;
            } else {
                instruction = Integer.parseInt(line.substring(26, line.indexOf(" begins")));
            }

            if (instruction == 0 && asleep) {
                // The guard woke up, reduce the sleep time
                for (int j = minute; j < 60; ++j) {
                    --schedule.get(guard)[j];
                }
                asleep = false;
            } else if (instruction == -1 && !asleep) {
                // The guard fell asleep, increase the sleep time
                for (int j = minute; j < 60; ++j) {
                    ++schedule.get(guard)[j];
                }
                asleep = true;
            } else if (instruction > 0) {
                // Swap guards
                guard = instruction;
                if (!schedule.containsKey(guard)) {
                    schedule.put(guard, new int[60]);
                }
                asleep = false;
            }
        }

        // The number of minutes the guard was asleep
        int guardSleepMinutes = 0;
        int part1 = 0;
        // The minute that was asleep during the most by a guard
        int maxSleepMinute = 0;
        int part2 = 0;
        // Loop through every guard
        for (Entry<Integer, int[]> sleepTimes : schedule.entrySet()) {
            int[] sleepTime = sleepTimes.getValue();
            // Get the total number of minutes asleep
            int sum = Library.sum(sleepTime);
            // Get the index of the most sleepy minute for the guard
            int maxIndex = Library.maxIndex(sleepTime);

            // Part 1 finds the minute the most sleepy guard is most sleepy during
            if (sum > guardSleepMinutes) {
                guardSleepMinutes = sum;
                part1 = sleepTimes.getKey() * maxIndex;
            }

            // Part 2 finds the sleepiest guard-minute combo
            if (sleepTime[maxIndex] > maxSleepMinute) {
                maxSleepMinute = sleepTime[maxIndex];
                part2 = sleepTimes.getKey() * maxIndex;
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}