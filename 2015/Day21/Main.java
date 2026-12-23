import java.util.ArrayList;

import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 21: RPG Simulator 20XX";

    public static void main(String[] args) {
        // Take in the input
        int[] input = Library.getIntArray(args);

        // The boss' health points
        int inputHP = input[0];
        // The boss' attack
        int inputDamage = input[1];
        // The boss' armor
        int inputArmor = input[2];

        // The list of all weapon options in the format [cost, damage, armor]
        int[][] weapons = {
                { 8, 4, 0 }, // Dagger
                { 10, 5, 0 }, // Shortsword
                { 25, 6, 0 }, // Warhammer
                { 40, 7, 0 }, // Longsword
                { 74, 8, 0 } }; // Greataxe

        // The list of all armor options
        int[][] armors = {
                { 13, 0, 1 }, // Leather
                { 31, 0, 2 }, // Chainmail
                { 53, 0, 3 }, // Splintmail
                { 75, 0, 4 }, // Bandedmail
                { 102, 0, 5 }, // Platemail
                { 0, 0, 0 } }; // No armor

        // The list of all ring options
        int[][] rings = {
                { 25, 1, 0 }, // Damage +1
                { 50, 2, 0 }, // Damge +2
                { 100, 3, 0 }, // Damage +3
                { 20, 0, 1 }, // Defense +1
                { 40, 0, 2 }, // Defense +2
                { 80, 0, 3 }, // Defense +3
                // Can choose 0 or 1 rings
                { 0, 0, 0 }, // No ring
                { 0, 0, 0 } }; // No ring

        // The list of all combinations
        ArrayList<int[]> combinations = new ArrayList<>();

        // Loop through every weapon
        for (int[] weapon : weapons) {
            // Loop through every armor
            for (int[] armor : armors) {
                // Loop through every pair of rings
                for (int i = 0; i < rings.length; ++i) {
                    int[] ring1 = rings[i];
                    for (int j = i + 1; j < rings.length; ++j) {
                        int[] ring2 = rings[j];
                        // Add the combo
                        combinations.add(new int[] { weapon[0] + armor[0] + ring1[0] + ring2[0],
                                weapon[1] + armor[1] + ring1[1] + ring2[1],
                                weapon[2] + armor[2] + ring1[2] + ring2[2] });
                    }
                }
            }
        }

        // The answer to the problem, default to big or small depending
        int part1 = Integer.MAX_VALUE;
        int part2 = 0;

        // Loop through every stat
        for (int[] stats : combinations) {
            // Skip if it can't be either answer
            if (stats[0] > part1 && stats[0] < part2) {
                continue;
            }

            // Get the variables
            int youHP = 100;
            int bossHP = inputHP;
            int youDamage = stats[1] - inputArmor;
            if (youDamage < 1) {
                youDamage = 1;
            }
            int bossDamage = inputDamage - stats[2];
            if (bossDamage < 1) {
                bossDamage = 1;
            }
            // While the battle isn't done
            while (youHP > 0) {
                // You attack
                bossHP -= youDamage;
                // If the boss loses, break
                if (bossHP <= 0) {
                    break;
                }
                // The boss attacks
                youHP -= bossDamage;
            }

            // If you won and it was cheaper
            if (bossHP <= 0 && stats[0] < part1) {
                // Save the cost
                part1 = stats[0];
            }

            // If the boss won and it was more expensive
            if (youHP <= 0 && stats[0] > part2) {
                // Save the cost
                part2 = stats[0];
            }
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}