import com.aoc.mylibrary.Library;

public class Main {
    final private static String name = "Day 23: Crab Cups";

    public static void main(String args[]) {
        // Take in the input
        int[] input = Library.getDigitArray(args);
        // nextCup[i] is the cup after i
        int[] nextCup = new int[10];
        // Loop through the input
        for (int i = 0; i < input.length; ++i) {
            // Add each cup's next cup
            nextCup[input[i]] = input[(i + 1) % 9];
        }

        // Setup for Part 2
        // One million cups
        int[] cups = new int[1000001];
        // Copy over the original 9 cups
        for (int i = 1; i < 10; ++i) {
            cups[i] = nextCup[i];
        }

        // Part 1 finds the order of the 9 cups after 100 suffles
        shuffle(nextCup, 100, input[0]);
        // Get the 8 cups values after 1
        String part1 = "";
        int currCup = 1;
        // Print each cup number
        for (int i = 0; i < 8; ++i) {
            currCup = nextCup[currCup];
            part1 += currCup;
        }

        // Part 2 finds the next 2 cups after 1 after ten million shuffles
        // Update the last cup to not circle back
        cups[input[input.length - 1]] = 10;
        // Set all the rest of the cups to their next cup
        for (int i = 10; i < 1000000; ++i) {
            cups[i] = i + 1;
        }
        // Update the last cup to circle back to the first
        cups[1000000] = input[0];
        // Save the new nextCups
        nextCup = cups;

        // Do 10 million shuffles
        shuffle(nextCup, 10000000, input[0]);
        // Get the product of the two cup values after 1
        long part2 = (long) nextCup[1] * nextCup[nextCup[1]];

        // Print the answer
        Library.print(part1, part2, name);
    }

    private static void shuffle(int[] nextCup, int numShuffles, int currentCup) {
        // Loop through each suffle
        for (int i = 0; i < numShuffles; ++i) {
            // The first of the three removed cups
            int firstCup = nextCup[currentCup];
            // The last of the three removed cups
            int thirdCup = nextCup[nextCup[firstCup]];
            // The dest cup is one less than the current cup
            int destCup = (currentCup - 3 + nextCup.length) % (nextCup.length - 1) + 1;
            // Keep subtracting one if the cup is one of the removed cups
            while (destCup == firstCup || destCup == nextCup[firstCup] || destCup == thirdCup) {
                destCup = (destCup - 3 + nextCup.length) % (nextCup.length - 1) + 1;
            }
            // Finish removing the three cups
            nextCup[currentCup] = nextCup[thirdCup];
            // Connect the three cups to their new spot
            nextCup[thirdCup] = nextCup[destCup];
            nextCup[destCup] = firstCup;

            // Move to the next clockwise cup
            currentCup = nextCup[currentCup];
        }
    }
}