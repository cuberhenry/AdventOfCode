import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.PriorityQueue;

import com.aoc.mylibrary.AStarNode;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 22: Wizard Simulator 20XX";

    /**
     * A representation of a point in time in a wizard boss fight.
     */
    private static class SpellSelection extends AStarNode {
        /**
         * The amount of damage the boss does on its turn.
         */
        private static int bossAttack;
        /**
         * The options of spells to perform.
         */
        private static int[][] spells;
        /**
         * Whether the game is in hard mode.
         */
        private static boolean hard = false;

        /**
         * The time remaining on each of the effects.
         */
        private int[] effectTimers;
        /**
         * Your remaining mana.
         */
        private int mana;
        /**
         * Your remaining health.
         */
        private int youHP;
        /**
         * The boss's remaining health.
         */
        private int bossHP;

        /**
         * Constructor with only g, intended for when a game was won during a turn.
         * 
         * @param g the total mana cost to win
         */
        public SpellSelection(long g) {
            super(g);
        }

        /**
         * Constructor with only the boss's health, intended for initializing a game.
         * 
         * @param bossHP the boss's starting health
         */
        public SpellSelection(int bossHP) {
            super(0);
            this.mana = 500;
            this.youHP = 50;
            this.bossHP = bossHP;
            this.effectTimers = new int[3];
        }

        /**
         * Constructor with all information, intended for moving forward one turn.
         * 
         * @param g            the total mana cost so far
         * @param effectTimers the time remaining on each effect
         * @param mana         your current mana available
         * @param youHP        your current health
         * @param bossHP       the boss's current health
         */
        public SpellSelection(long g, int[] effectTimers, int mana, int youHP, int bossHP) {
            super(g);
            this.effectTimers = effectTimers;
            this.mana = mana;
            this.youHP = youHP;
            this.bossHP = bossHP;
        }

        @Override
        public long calculateH() {
            if (bossHP <= 0) {
                return 0;
            }
            // Return the amount of mana if Poison is the only spell cast
            return Math.max(bossHP - effectTimers[1] * 3, 0) / 18 * 173L;
        }

        @Override
        public HashSet<AStarNode> neighbors() {
            HashSet<AStarNode> neighbors = new HashSet<>();

            // Pre player turn
            // Lose health on hard mode
            if (hard) {
                // Lose 1 HP
                --youHP;
                // If you lose, don't check this state anymore
                if (youHP <= 0) {
                    return neighbors;
                }
            }

            // Effects Shield has no effect on player turn
            if (effectTimers[0] > 0) {
                --effectTimers[0];
            }
            // Poison
            if (effectTimers[1] > 0) {
                // Damage the boss
                bossHP -= 3;
                // If the player wins, stop this state
                if (bossHP <= 0) {
                    neighbors.add(this);
                    return neighbors;
                }
                --effectTimers[1];
            }
            // Recharge
            if (effectTimers[2] > 0) {
                mana += 101;
                --effectTimers[2];
            }

            // Loop through every spell
            for (int[] spell : spells) {
                // Can't cast if the effect is already happening
                if (spell[3] != -1 && effectTimers[spell[3]] != 0) {
                    continue;
                }
                // Can't cast if you can't afford the spell
                if (spell[0] > mana) {
                    continue;
                }

                long newG = g();
                int[] newTimers = effectTimers.clone();
                int newMana = mana;
                int newYouHP = youHP;
                int newBossHP = bossHP;

                // Add the spell cost to total mana spent
                newG += spell[0];
                // Pay for the spell
                newMana -= spell[0];
                // Damage the boss
                newBossHP -= spell[1];
                // If the player wins, stop this state
                if (newBossHP <= 0) {
                    SpellSelection winState = new SpellSelection(newG);
                    neighbors.add(winState);
                    return neighbors;
                }
                // Heal the player
                newYouHP += spell[2];
                // Start the effect
                if (spell[3] != -1) {
                    newTimers[spell[3]] = spell[4];
                }

                // Pre-Boss turn
                // The player's armor, defaulted to zero
                int armor = 0;
                // Effects
                // Shield
                if (newTimers[0] > 0) {
                    armor = 7;
                    --newTimers[0];
                }
                // Poison
                if (newTimers[1] > 0) {
                    // Damage the boss
                    newBossHP -= 3;
                    // If the player wins, stop this state
                    if (newBossHP <= 0) {
                        SpellSelection winState = new SpellSelection(newG);
                        neighbors.add(winState);
                        return neighbors;
                    }
                    --newTimers[1];
                }
                // Recharge
                if (newTimers[2] > 0) {
                    newMana += 101;
                    --newTimers[2];
                }

                // Boss attacks
                newYouHP -= Math.max(bossAttack - armor, 1);
                // If you lose, clip the state
                if (newYouHP <= 0) {
                    continue;
                }

                // Add the state to the stack of states
                neighbors.add(new SpellSelection(newG, newTimers, newMana, newYouHP, newBossHP));
            }

            return neighbors;
        }

        @Override
        public boolean isComplete() {
            return bossHP == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(effectTimers, mana, youHP, bossHP);
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof SpellSelection ss
                    && Arrays.equals(effectTimers, ss.effectTimers) && mana == ss.mana
                    && youHP == ss.youHP && bossHP == ss.bossHP;
        }
    }

    public static void main(String[] args) {
        // Take in the input
        int[] input = Library.getIntArray(args);
        // Get the boss's info
        int bossHP = input[0];
        SpellSelection.bossAttack = input[1];

        // The list of spells [cost, damage, heal, effect, (time)]
        SpellSelection.spells = new int[][] {
                { 53, 4, 0, -1 }, // Magic Missile
                { 73, 2, 2, -1 }, // Drain
                { 113, 0, 0, 0, 6 }, // Shield
                { 173, 0, 0, 1, 6 }, // Poison
                { 229, 0, 0, 2, 5 } }; // Recharge

        // Part 1 finds the minimum mana required to win
        long part1 = Library.aStar(new SpellSelection(bossHP));

        // Part 2 turns the game on hard mode, losing you one health per turn
        SpellSelection.hard = true;
        long part2 = Library.aStar(new SpellSelection(bossHP));

        // Print the answer
        Library.print(part1, part2, NAME);
    }
}