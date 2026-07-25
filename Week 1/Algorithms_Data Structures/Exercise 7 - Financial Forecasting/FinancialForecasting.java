/**
 * Exercise 7: Financial Forecasting
 *
 * ---- UNDERSTANDING RECURSIVE ALGORITHMS ----
 *
 * Recursion:
 * Recursion is a programming technique where a method calls itself to solve a problem.
 * A recursive solution breaks a problem into smaller sub-problems of the same type until
 * it reaches a base case — the simplest version of the problem that can be solved directly.
 *
 * Key components of recursion:
 *   1. Base Case: The condition that stops the recursion to prevent infinite loops.
 *   2. Recursive Case: The part where the method calls itself with a modified argument,
 *      moving towards the base case.
 *
 * Recursion simplifies problems like:
 *   - Calculating factorials, Fibonacci sequences
 *   - Tree/graph traversals
 *   - Financial forecasting (compound growth over periods)
 *
 * ---- TIME COMPLEXITY ANALYSIS ----
 *
 * The recursive calculateFutureValue method:
 *   - Time Complexity: O(n) where n = number of periods.
 *     Each recursive call reduces the problem by 1 period, so there are exactly n calls.
 *   - Space Complexity: O(n) due to the recursion stack (n frames on the call stack).
 *
 * Optimization:
 *   1. Memoization: Cache previously computed values to avoid redundant calculations.
 *      (More useful when sub-problems overlap, e.g., Fibonacci.)
 *   2. Tail Recursion / Iterative Conversion: Convert the recursive solution to an
 *      iterative one to reduce the O(n) space to O(1). Java does not optimize tail
 *      recursion, so an explicit loop is preferred for very large n.
 *   3. Mathematical Formula: For constant growth rates, use the direct formula:
 *      FV = PV * (1 + growthRate)^n — which is O(1) time and O(1) space.
 */
public class FinancialForecasting {

    /**
     * Calculates the future value recursively.
     *
     * Formula: FV(n) = FV(n-1) * (1 + growthRate)
     * Base Case: FV(0) = presentValue
     *
     * @param presentValue The current/initial value of the investment.
     * @param growthRate   The growth rate per period (e.g., 0.05 for 5%).
     * @param periods      The number of future periods to forecast.
     * @return The predicted future value.
     */
    public static double calculateFutureValue(double presentValue, double growthRate, int periods) {
        // Base case: no more periods to compute
        if (periods == 0) {
            return presentValue;
        }

        // Recursive case: apply growth for one period and recurse for the remaining
        return calculateFutureValue(presentValue * (1 + growthRate), growthRate, periods - 1);
    }

    /**
     * Optimized iterative version to avoid stack overflow for large period counts.
     * Time Complexity: O(n), Space Complexity: O(1).
     *
     * @param presentValue The current/initial value of the investment.
     * @param growthRate   The growth rate per period.
     * @param periods      The number of future periods.
     * @return The predicted future value.
     */
    public static double calculateFutureValueIterative(double presentValue, double growthRate, int periods) {
        double futureValue = presentValue;
        for (int i = 0; i < periods; i++) {
            futureValue *= (1 + growthRate);
        }
        return futureValue;
    }

    /**
     * Direct mathematical formula: FV = PV * (1 + r)^n
     * Time Complexity: O(1) (assuming Math.pow is O(1)), Space Complexity: O(1).
     *
     * @param presentValue The current/initial value.
     * @param growthRate   The growth rate per period.
     * @param periods      The number of periods.
     * @return The predicted future value.
     */
    public static double calculateFutureValueFormula(double presentValue, double growthRate, int periods) {
        return presentValue * Math.pow(1 + growthRate, periods);
    }

    public static void main(String[] args) {
        double presentValue = 10000.00; // Initial investment: $10,000
        double growthRate = 0.08;        // 8% annual growth rate
        int periods = 10;                // Forecast for 10 years

        System.out.println("===== FINANCIAL FORECASTING =====");
        System.out.println("Present Value : $" + String.format("%.2f", presentValue));
        System.out.println("Growth Rate   : " + (growthRate * 100) + "% per year");
        System.out.println("Periods       : " + periods + " years");
        System.out.println();

        // Recursive approach
        double fvRecursive = calculateFutureValue(presentValue, growthRate, periods);
        System.out.println("Future Value (Recursive)  : $" + String.format("%.2f", fvRecursive));

        // Iterative approach (optimized)
        double fvIterative = calculateFutureValueIterative(presentValue, growthRate, periods);
        System.out.println("Future Value (Iterative)  : $" + String.format("%.2f", fvIterative));

        // Direct formula approach
        double fvFormula = calculateFutureValueFormula(presentValue, growthRate, periods);
        System.out.println("Future Value (Formula)    : $" + String.format("%.2f", fvFormula));

        // Show year-by-year forecast
        System.out.println("\n===== YEAR-BY-YEAR FORECAST =====");
        System.out.println("+------+----------------+");
        System.out.println("| Year | Future Value   |");
        System.out.println("+------+----------------+");
        for (int year = 1; year <= periods; year++) {
            double fv = calculateFutureValue(presentValue, growthRate, year);
            System.out.printf("| %4d | $%12.2f |%n", year, fv);
        }
        System.out.println("+------+----------------+");

        // Analysis
        System.out.println("\n===== ANALYSIS =====");
        System.out.println("Time Complexity:");
        System.out.println("  Recursive approach  : O(n) — n recursive calls, one per period.");
        System.out.println("  Iterative approach  : O(n) — n loop iterations, but O(1) space.");
        System.out.println("  Formula approach    : O(1) — direct computation using Math.pow().");
        System.out.println();
        System.out.println("Optimization Strategies:");
        System.out.println("  1. Convert recursion to iteration to eliminate O(n) stack space.");
        System.out.println("  2. Use the mathematical formula FV = PV * (1 + r)^n for O(1) time.");
        System.out.println("  3. Apply memoization if the same sub-problems are solved repeatedly");
        System.out.println("     (e.g., forecasting multiple scenarios with shared intermediate values).");
    }
}
