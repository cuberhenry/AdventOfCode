import java.util.PriorityQueue;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 7: The Sum of Its Parts";

    public static void main(String[] args) {
        // Take in the input
        String[] input = Library.getStringArray(args);

        // The steps that can start being completed
        PriorityQueue<Character> ready = new PriorityQueue<>();
        // All of the steps that must be completed before each step
        String[] prevs = new String[26];
        for (int i = 0; i < 26; ++i) {
            prevs[i] = "";
        }

        // Add all the prereqs
        for (String line : input) {
            char prereq = line.charAt(5);
            char step = line.charAt(36);

            // Update prevs
            prevs[step - 'A'] += prereq;
        }

        // Steps with no prerequisites start out ready
        for (char i = 'A'; i <= 'Z'; ++i) {
            if (prevs[i - 'A'].equals("")) {
                ready.add(i);
            }
        }

        // Make a copy
        PriorityQueue<Character> copy = new PriorityQueue<>(ready);

        // The order
        StringBuilder part1 = new StringBuilder();

        // While there is a step to be completed
        while (!ready.isEmpty()) {
            // Find the first available step alphabetically
            char first = ready.remove();
            // Add it to the order, remove it from ready
            part1.append(first);

            // Loop through every step
            for (char i = 'A'; i <= 'Z'; ++i) {
                // Skip steps that are completed or ready
                if (part1.indexOf(String.valueOf(i)) != -1 || ready.contains(i)) {
                    continue;
                }
                // Whether this step is ready
                boolean good = true;
                // If all prerequisites are completed, it's ready
                for (int j = 0; j < prevs[i - 'A'].length(); ++j) {
                    if (part1.indexOf(String.valueOf(prevs[i - 'A'].charAt(j))) == -1) {
                        good = false;
                        break;
                    }
                }
                if (good) {
                    // Add it to ready
                    ready.add(i);
                }
            }
        }

        // Reset the start
        ready = copy;

        // How complete the steps are
        int[] status = new int[26];
        for (int i = 0; i < 26; ++i) {
            // All steps start as unstarted
            status[i] = -1;
        }

        // The amount of time it takes
        int part2;
        for (part2 = 1;; ++part2) {
            // The number of workers actively working
            int numWorkers = 0;
            // Decrease active step timers by one
            for (int i = 0; i < 26; ++i) {
                if (status[i] > 0) {
                    if (status[i] > 1) {
                        ++numWorkers;
                    }
                    --status[i];
                }
            }

            // Start new steps
            while (numWorkers < 5 && !ready.isEmpty()) {
                // Find the first available step alphabetically
                char first = ready.remove();
                // Start the timer
                status[first - 'A'] = 60 + first - 'A';
                ++numWorkers;
            }

            // Loop through every step
            for (char i = 'A'; i <= 'Z'; ++i) {
                // Skip steps that are completed, in progress, or ready
                if (status[i - 'A'] != -1 || ready.contains(i)) {
                    continue;
                }
                // Whether this step is ready
                boolean good = true;
                // If all prerequisites are completed, it's ready
                for (int j = 0; j < prevs[i - 'A'].length(); ++j) {
                    if (status[prevs[i - 'A'].charAt(j) - 'A'] != 0) {
                        good = false;
                        break;
                    }
                }
                if (good) {
                    // Add it to ready
                    ready.add(i);
                }
            }

            // If no one is working and no steps are ready, break
            if (numWorkers == 0 && ready.isEmpty()) {
                break;
            }
        }

        // Print the answer
        Library.print(part1.toString(), part2, NAME);
    }
}