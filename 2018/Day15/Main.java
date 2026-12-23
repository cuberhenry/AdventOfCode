import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import com.aoc.mylibrary.ArrayState;
import com.aoc.mylibrary.Library;

public class Main {
    private static final String NAME = "Day 15: Beverage Bandits";

    // A class representing a unit (goblin or elf)
    private static class Unit {
        // The starting coordinates
        private final ArrayState start;
        // Whether this unit is an elf
        private final boolean elf;
        // The current coordinates
        private ArrayState pos;
        // Current health
        private int health = 200;
        // Current attack
        private int attack = 3;

        // Constructor with coordinates and type
        public Unit(ArrayState pos, boolean e) {
            start = pos;
            this.pos = pos;
            elf = e;
        }

        // Getter for pos
        public ArrayState getPos() {
            return pos;
        }

        // Getter for elf
        public boolean isElf() {
            return elf;
        }

        // Getter for health
        public int getHealth() {
            return health;
        }

        // Perform the move section of unit's turn
        public void move(List<Unit> activeUnits) {
            // If an enemy is already adjacent, don't move
            if (activeUnits.stream().anyMatch(
                    unit -> elf != unit.isElf() && pos.getAdjacent().contains(unit.getPos()))) {
                return;
            }
            // Get all occupied states
            Set<ArrayState> occupied = activeUnits.stream().map(Unit::getPos)
                    .collect(Collectors.toSet());
            // Get all empty locations adjacent to an enemy unit
            Set<ArrayState> targets = activeUnits.stream().filter(unit -> elf != unit.isElf())
                    .flatMap(unit -> unit.getPos().getAdjacent().stream()
                            .filter(state -> !walls.contains(state) && !occupied.contains(state)))
                    .collect(Collectors.toSet());
            // If there are no target locations or an enemy is already adjacent, don't move
            if (targets.isEmpty()) {
                return;
            }

            ArrayDeque<ArrayState> queue = new ArrayDeque<>();
            Map<ArrayState, Integer> distance = new HashMap<>();
            Map<ArrayState, ArrayState> firstStep = new HashMap<>();
            queue.add(pos);
            distance.put(pos, 0);
            firstStep.put(pos, pos);

            for (int i = 1; !queue.isEmpty(); ++i) {
                int layerSize = queue.size();
                ArrayState selectedTarget = null;
                for (int j = 0; j < layerSize; ++j) {
                    ArrayState current = queue.remove();
                    ArrayState currentFirstStep = firstStep.get(current);
                    ArrayList<ArrayState> adjacent = new ArrayList<>(current.getAdjacent());
                    adjacent.sort(ArrayState.readingOrder);

                    for (ArrayState next : adjacent) {
                        if (walls.contains(next) || occupied.contains(next)) {
                            continue;
                        }

                        Integer knownDistance = distance.get(next);
                        if (knownDistance == null) {
                            distance.put(next, i);
                            firstStep.put(next, current.equals(pos) ? next : currentFirstStep);
                            queue.add(next);
                        } else if (knownDistance == i
                                && ArrayState.readingOrder.compare(
                                        current.equals(pos) ? next : currentFirstStep,
                                        firstStep.get(next)) < 0) {
                            firstStep.put(next, current.equals(pos) ? next : currentFirstStep);
                        }
                    }

                    if (targets.contains(current)
                            && (selectedTarget == null
                                    || ArrayState.readingOrder.compare(current,
                                            selectedTarget) < 0)) {
                        selectedTarget = current;
                    }
                }

                if (selectedTarget != null) {
                    pos = firstStep.get(selectedTarget);
                    return;
                }
            }
        }

        // Perform the attack section of unit's turn
        public Unit attack(List<Unit> activeUnits) {
            HashSet<ArrayState> adjacent = new HashSet<>(pos.getAdjacent());
            Unit target = activeUnits.stream()
                    .filter(unit -> elf != unit.isElf() && adjacent.contains(unit.getPos()))
                    .min(Comparator.comparingInt(Unit::getHealth)
                            .thenComparing(Unit::getPos, ArrayState.readingOrder))
                    .orElse(null);
            // If the target dies, return it
            if (target != null && target.defend(attack)) {
                return target;
            }
            // Otherwise, return nothing
            return null;
        }

        // Defend against an attack, returning true if dead
        public boolean defend(int attack) {
            health -= attack;
            return health <= 0;
        }

        // Reset the unit to its factory settings
        public void reset() {
            pos = start;
            health = 200;
        }

        // Reset the unit but with the given attack
        public void reset(int a) {
            reset();
            attack = a;
        }

        // Whether the battle should continue
        public static boolean battleContinues(List<Unit> activeUnits) {
            boolean hasElf = false;
            boolean hasGoblin = false;
            for (Unit unit : activeUnits) {
                if (unit.isElf()) {
                    hasElf = true;
                } else {
                    hasGoblin = true;
                }
            }
            return hasElf && hasGoblin;
        }
    }

    /**
     * The set of walls in the map.
     */
    private static final HashSet<ArrayState> walls = new HashSet<>();

    public static void main(String[] args) {
        char[][] grid = Library.getCharMatrix(args);
        ArrayList<Unit> initialUnits = new ArrayList<>();

        // Loop through every line
        for (int y = 0; y < grid.length; ++y) {
            // Loop through every character
            for (int x = 0; x < grid[y].length; ++x) {
                // If it's a unit
                if ("EG".contains("" + grid[y][x])) {
                    // Add the newly created unit
                    initialUnits
                            .add(new Unit(new ArrayState(new int[] { x, y }), grid[y][x] == 'E'));
                } else if (grid[y][x] == '#') {
                    // Add the wall
                    walls.add(new ArrayState(new int[] { x, y }));
                }
            }
        }

        // The answer to the problem
        int part1 = simulate(new ArrayList<>(initialUnits), false);
        int part2 = -1;

        // Loop through each attack between 3 and every unit's health
        for (int i = 4; part2 == -1; ++i) {
            // Get a temporary array containing the currently alive units
            ArrayList<Unit> thisUnits = new ArrayList<>(initialUnits);
            // Reset all units
            for (Unit unit : initialUnits) {
                // Give elves an attack boost
                if (unit.isElf()) {
                    unit.reset(i);
                } else {
                    unit.reset();
                }
            }
            // Simulate the combat
            part2 = simulate(thisUnits, true);
        }

        // Print the answer
        Library.print(part1, part2, NAME);
    }

    // Simulates combat
    private static int simulate(ArrayList<Unit> units, boolean noDeaths) {
        // Continue until the battle finishes
        for (int rounds = 0; true; ++rounds) {
            // Sort the units in reading order
            units.sort((a, b) -> ArrayState.readingOrder.compare(a.getPos(), b.getPos()));

            // Loop through each unit
            int unitIndex = 0;
            while (unitIndex < units.size()) {
                // Stop if there are no enemies to attack
                if (!Unit.battleContinues(units)) {
                    // Get the sum of all remaining units' health
                    int answer = 0;
                    for (Unit unit : units) {
                        answer += unit.getHealth();
                    }
                    // Multiply by the number of completed rounds
                    return answer * rounds;
                }

                // Get the unit
                Unit unit = units.get(unitIndex);
                // Move the unit and record whether it moved
                unit.move(units);
                // Get the result of the unit's attack
                Unit target = unit.attack(units);
                // If the target died
                if (target != null) {
                    // Part 2 requires that no elf dies
                    if (noDeaths && target.isElf()) {
                        // Return failure
                        return -1;
                    }

                    // Remove the dead unit
                    units.remove(target);
                    unitIndex = units.indexOf(unit);
                }
                ++unitIndex;
            }
        }
    }
}