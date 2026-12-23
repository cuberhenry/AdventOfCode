package com.aoc.mylibrary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;

/**
 * A solver for a system of linear equations using Gauss-Jordan Elimination.
 */
public class GaussianElimination {
    /**
     * Represents an equation in the system of linear equations.
     */
    private static class Equation {
        /**
         * A map of variable names to their coefficients in the equation.
         */
        private final Map<String, Double> coefficients;
        /**
         * The constant term of the equation.
         */
        private double constant;

        /**
         * Constructs an equation with the given coefficients and constant term.
         * 
         * @param coefficients a map of variable names to their coefficients in the equation
         * @param constant     the constant term of the equation
         */
        public Equation(Map<String, Double> coefficients, double constant) {
            this.coefficients = coefficients;
            this.constant = constant;
        }

        @Override
        public String toString() {
            StringBuilder str = new StringBuilder();

            for (Entry<String, Double> entry : coefficients.entrySet()) {
                if (Math.abs(entry.getValue()) < EPSILON) {
                    continue;
                }
                if (entry.getValue() > 0) {
                    str.append("+ ");
                } else {
                    str.append("- ");
                }
                str.append(Math.abs(entry.getValue()));
                str.append(" * ");
                str.append(entry.getKey());
                str.append(" ");
            }
            str.append("= ");
            str.append(constant);

            return str.toString();
        }
    }

    /**
     * A small value used to determine if a number is effectively zero, to avoid issues with
     * floating-point precision.
     */
    private static final double EPSILON = 1e-10;

    /**
     * A set of all variable names present in the system of equations.
     */
    private final HashSet<String> variables = new HashSet<>();
    /**
     * A list of equations representing the system of linear equations.
     */
    private final ArrayList<Equation> rows = new ArrayList<>();
    /**
     * A flag indicating whether the system of equations has been solved.
     */
    private boolean solved = false;

    /**
     * Adds an equation to the system of equations.
     * 
     * @param coefficients a map of variables names to their coefficients in the equation
     * @param constant     the constant term of the equation
     */
    public void addEquation(Map<String, Double> coefficients, double constant) {
        // The system has no longer been solved
        solved = false;
        // Add any new variables
        variables.addAll(coefficients.keySet());
        // Copy the map to prevent changing outside this class
        Equation e = new Equation(new HashMap<>(coefficients), constant);
        rows.add(e);
    }

    /**
     * Gets the value of the specified variable in the system.
     * 
     * @param target the name of the variable
     * @return the value of the variable
     */
    public double get(String target) {
        // If the system was already solved, it doesn't need to be solved again
        if (!solved) {
            solve();
        }
        // Loop through each equation
        for (Equation row : rows) {
            // If this equation has the target variable with a coefficient of 1
            if (Math.abs(row.coefficients.getOrDefault(target, 0.0) - 1.0) <= EPSILON) {
                // Whether this is the equation representing the value of the target
                boolean isVariable = true;
                // Loop through each variable
                for (String variable : row.coefficients.keySet()) {
                    // If any other variable exists with a non-zero coefficient
                    if (!variable.equals(target)
                            && Math.abs(row.coefficients.get(variable)) > EPSILON) {
                        // This equation doesn't solve for variable
                        isVariable = false;
                        break;
                    }
                }
                // Return the result
                if (isVariable) {
                    return row.constant;
                }
            }
        }

        // This variable can't be solved for in this system
        throw new RuntimeException("Unsolvable variable");
    }

    /**
     * Uses Gauss-Jordan Elimination on the system of linear equations.
     */
    private void solve() {
        // The row currently being solved
        int pivotRow = 0;
        // Loop through each variable
        for (String variable : variables) {
            // The maximum absolute coefficient for best solving
            double max = 0;
            int maxIndex = pivotRow;
            // Loop through each row at or below pivotRow
            for (int j = pivotRow; j < rows.size(); ++j) {
                Equation row = rows.get(j);
                // Check if the coefficient for the current variable is bigger
                if (Math.abs(row.coefficients.getOrDefault(variable, 0.0)) > max) {
                    max = Math.abs(row.coefficients.get(variable));
                    maxIndex = j;
                }
            }
            // Skip unsolvable variables
            if (max <= EPSILON) {
                continue;
            }

            // Move the row up to the index pivotRow
            Equation thisRow = rows.remove(maxIndex);
            rows.add(pivotRow, thisRow);

            // Get the coefficient to normalize the equation with
            double coefficient = thisRow.coefficients.get(variable);
            // Divide the equation by coefficient
            for (String key : thisRow.coefficients.keySet()) {
                thisRow.coefficients.put(key, thisRow.coefficients.get(key) / coefficient);
            }
            thisRow.constant = thisRow.constant / coefficient;

            // Loop through every row
            for (int j = 0; j < rows.size(); ++j) {
                // Skip this row
                if (j == pivotRow) {
                    continue;
                }

                Map<String, Double> coefficients = rows.get(j).coefficients;
                double factor = coefficients.getOrDefault(variable, 0.0);
                // Skip equations where the coefficient for this variable is already 0
                if (Math.abs(factor) <= EPSILON) {
                    continue;
                }

                // Reduce the other row to remove the target variable
                for (String key : thisRow.coefficients.keySet()) {
                    coefficients.put(key, coefficients.getOrDefault(key, 0.0)
                            - factor * thisRow.coefficients.get(key));
                }
                rows.get(j).constant = rows.get(j).constant - factor * thisRow.constant;
            }

            // Move pivotRow down
            ++pivotRow;
        }

        // The system has been solved
        solved = true;
    }
}